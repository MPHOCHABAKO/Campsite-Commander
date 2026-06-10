package com.example.campsitecommander

data class GearItem(
    val id: Int,
    val name: String,
    val category: String,
    val quantity: Int,
    val isPacked: Boolean = false
)
