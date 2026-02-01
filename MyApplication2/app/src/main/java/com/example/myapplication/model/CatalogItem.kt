package com.example.myapplication.model

data class CatalogItem(
    val id: Int,
    val title: String,
    val description: String,
    val price: Double,
    val isFavorite: Boolean = false
)