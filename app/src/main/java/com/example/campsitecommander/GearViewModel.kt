package com.example.campsitecommander

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class GearViewModel : ViewModel() {
    // Instance of our parallel array storage
    private val storage = GearStorage()

    private val _totalPacked = MutableLiveData<Int>(0)
    val totalPacked: LiveData<Int> = _totalPacked

    private val _allItems = MutableLiveData<List<GearItem>>(emptyList())
    val allItems: LiveData<List<GearItem>> = _allItems

    private val _categoryCount = MutableLiveData<Int>(0)
    val categoryCount: LiveData<Int> = _categoryCount

    private val _totalItemsQuantity = MutableLiveData<Int>(0)
    val totalItemsQuantity: LiveData<Int> = _totalItemsQuantity

    init {
        storage.initializeData()
        updateLiveData()
    }

    private fun updateLiveData() {
        // Extract data for the UI
        val itemsList = storage.getGearItems()
        
        // Update LiveData observers
        _allItems.value = itemsList
        _categoryCount.value = storage.getCategoryCount()
        
        // Required functionality: Use a loop to calculate the total number of items.
        // This is called inside GearStorage
        _totalItemsQuantity.value = storage.calculateTotalQuantityWithLoop()
        
        // Calculate packed items
        _totalPacked.value = itemsList.count { it.isPacked }
    }

    /**
     * Adds a new item to the storage and updates UI.
     */
    fun addGearItem(name: String, category: String, quantity: Int) {
        storage.addItem(name, category, quantity)
        updateLiveData()
    }
}
