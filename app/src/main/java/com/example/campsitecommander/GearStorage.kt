package com.example.campsitecommander

/**
 * Data storage class that effectively uses parallel arrays to manage gear.
 */
class GearStorage {
    // Parallel arrays to store item details
    private var itemNames = arrayOf<String>()
    private var itemCategories = arrayOf<String>()
    private var itemQuantities = arrayOf<Int>()

    /**
     * Initializes the arrays with sample data.
     */
    fun initializeData() {
        itemNames = arrayOf("Family Tent", "Sleeping Bag", "Portable Stove", "LED Lantern", "First Aid Kit", "Hiking Boots")
        itemCategories = arrayOf("Shelter", "Bedding", "Cooking", "Lighting", "Safety", "Footwear")
        itemQuantities = arrayOf(1, 4, 1, 2, 1, 2)
    }

    /**
     * Adds a new item while maintaining parallel array synchronization.
     */
    fun addItem(name: String, category: String, quantity: Int) {
        itemNames += name
        itemCategories += category
        itemQuantities += quantity
    }

    /**
     * Updates the quantity of an item at a specific index.
     */
    fun updateQuantity(index: Int, newQuantity: Int) {
        if (index in itemQuantities.indices) {
            itemQuantities[index] = newQuantity
        }
    }

    /**
     * Uses a loop to calculate the total number of items.
     * Required functionality: Use a loop to calculate the total number of items.
     */
    fun calculateTotalQuantityWithLoop(): Int {
        var total = 0
        for (i in itemQuantities.indices) {
            total += itemQuantities[i]
        }
        return total
    }

    /**
     * Returns the number of unique gear categories.
     */
    fun getCategoryCount(): Int = itemCategories.distinct().size

    /**
     * Returns the number of distinct gear types.
     */
    fun getGearTypeCount(): Int = itemNames.size

    /**
     * Converts parallel array data into a list of GearItem objects for UI binding.
     */
    fun getGearItems(): List<GearItem> {
        return itemNames.indices.map { i ->
            GearItem(
                id = i,
                name = itemNames[i],
                category = itemCategories[i],
                quantity = itemQuantities[i],
                isPacked = false
            )
        }
    }
}
