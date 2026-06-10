package com.example.campsitecommander

import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.campsitecommander.databinding.ActivityDetailBinding
import com.google.android.material.snackbar.Snackbar

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding
    private val viewModel: GearViewModel by viewModels()
    private lateinit var adapter: DetailGearAdapter
    private var listVisible = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupRecyclerView()
        observeViewModel()

        binding.btnToggleList.setOnClickListener {
            toggleList()
        }
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = ""
        binding.toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
    }

    private fun setupRecyclerView() {
        adapter = DetailGearAdapter { item ->
            val message = "Packed: ${if (item.isPacked) "Yes" else "No"}"
            Snackbar.make(binding.root, message, Snackbar.LENGTH_SHORT).show()
        }
        binding.rvDetailGear.layoutManager = LinearLayoutManager(this)
        binding.rvDetailGear.adapter = adapter
        binding.rvDetailGear.visibility = View.GONE
    }

    private fun observeViewModel() {
        // Observe total packed items count
        viewModel.totalPacked.observe(this) { total ->
            binding.tvDetailTotal.text = (total ?: 0).toString()
        }

        // Observe total items quantity from parallel arrays
        viewModel.totalItemsQuantity.observe(this) { totalQty ->
            binding.tvDetailTypes.text = totalQty.toString()
        }

        // Observe all items for the list
        viewModel.allItems.observe(this) { items ->
            adapter.submitList(items)
        }
    }

    private fun toggleList() {
        listVisible = !listVisible
        binding.rvDetailGear.visibility = if (listVisible) View.VISIBLE else View.GONE
        
        binding.btnToggleList.text = if (listVisible) {
            getString(R.string.btn_hide_list)
        } else {
            getString(R.string.btn_show_list)
        }
        
        val icon = if (listVisible) R.drawable.ic_list_check else R.drawable.ic_list
        binding.btnToggleList.setIconResource(icon)
    }
}
