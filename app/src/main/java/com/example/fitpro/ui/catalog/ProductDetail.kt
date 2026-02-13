package com.example.fitpro.ui.catalog

data class ProductDetail(
    val id: String,
    val name: String,
    val manufacturer: String,
    val description: String?,
    val price: Double,
    val mrp: Double?,
    val discount: Double?,
    val requiresPrescription: Boolean,
    val scheduleX: Boolean,
    val category: String,
    val imageUrl: List<String>,
    val inStock: Boolean,
    val quantity: Int
)

