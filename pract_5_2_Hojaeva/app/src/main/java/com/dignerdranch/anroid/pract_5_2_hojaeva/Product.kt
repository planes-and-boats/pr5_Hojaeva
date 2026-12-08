package com.dignerdranch.anroid.pract_5_2_hojaeva

data class Product(
    val id: Int,
    val title: String,
    val code: String,      // Артикул
    val description: String, // Описание
    val price: Double,
    val weight: String
)