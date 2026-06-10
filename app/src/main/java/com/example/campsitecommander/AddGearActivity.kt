package com.example.campsitecommander

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.campsitecommander.databinding.ActivityAddGearBinding
import com.google.android.material.snackbar.Snackbar

class AddGearActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddGearBinding
    private val viewModel: GearViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddGearBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupListeners()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
    }

    private fun setupListeners() {
        binding.btnSave.setOnClickListener {
            if (validateInput()) {
                val name = binding.etItemName.text.toString().trim()
                val category = binding.etCategory.text.toString().trim()
                val quantity = binding.etQuantity.text.toString().toInt()

                viewModel.addGearItem(name, category, quantity)
                
                // Constructive feedback after successful action
                Snackbar.make(binding.root, getString(R.string.msg_gear_added), Snackbar.LENGTH_SHORT)
                    .addCallback(object : Snackbar.Callback() {
                        override fun onDismissed(transientBottomBar: Snackbar?, event: Int) {
                            finish() // Smooth transition back to main screen
                        }
                    }).show()
            }
        }
    }

    /**
     * Error handling for input validation.
     * Provides constructive feedback via TextInputLayout error states.
     */
    private fun validateInput(): Boolean {
        var isValid = true

        val name = binding.etItemName.text.toString().trim()
        if (name.isEmpty()) {
            binding.tilItemName.error = getString(R.string.error_empty_name)
            isValid = false
        } else {
            binding.tilItemName.error = null
        }

        val category = binding.etCategory.text.toString().trim()
        if (category.isEmpty()) {
            binding.tilCategory.error = getString(R.string.error_empty_category)
            isValid = false
        } else {
            binding.tilCategory.error = null
        }

        val quantityStr = binding.etQuantity.text.toString().trim()
        val quantity = quantityStr.toIntOrNull()
        if (quantity == null || quantity <= 0) {
            binding.tilQuantity.error = getString(R.string.error_invalid_quantity)
            isValid = false
        } else {
            binding.tilQuantity.error = null
        }

        return isValid
    }
}
