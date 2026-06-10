package com.example.campsitecommander

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.campsitecommander.databinding.ActivityMainBinding
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: GearViewModel by viewModels()
    private lateinit var adapter: DetailGearAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        enableEdgeToEdge()
        
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupRecyclerView()
        setupStatCards()
        observeViewModel()
        setupClickListeners()
    }

    private fun setupRecyclerView() {
        // Creative presentation: Show item details via Snackbar on click
        adapter = DetailGearAdapter()
        binding.rvGear.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = this@MainActivity.adapter
        }
    }

    private fun setupStatCards() {
        binding.cardTotal.tvStatLabel.text = getString(R.string.label_total_packed)
        binding.cardTypes.tvStatLabel.text = getString(R.string.label_gear_types)
        binding.cardCats.tvStatLabel.text = getString(R.string.label_categories)
    }

    private fun observeViewModel() {
        viewModel.totalPacked.observe(this) { total ->
            binding.cardTotal.tvStatValue.text = (total ?: 0).toString()
        }

        viewModel.totalItemsQuantity.observe(this) { totalQty ->
            binding.cardTypes.tvStatValue.text = totalQty.toString()
        }

        viewModel.categoryCount.observe(this) { count ->
            binding.cardCats.tvStatValue.text = count.toString()
        }

        viewModel.allItems.observe(this) { items ->
            adapter.submitList(items)
        }
    }

    private fun setupClickListeners() {
        // Navigation: Main to Detail
        binding.btnViewAll.setOnClickListener {
            val intent = Intent(this, DetailActivity::class.java)
            startActivity(intent)
        }

        // Navigation: Main to Add Gear
        binding.btnAddGear.setOnClickListener {
            val intent = Intent(this, AddGearActivity::class.java)
            startActivity(intent)
        }
    }
}
