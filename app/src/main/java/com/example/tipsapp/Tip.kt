package com.example.tipsapp

data class Tip(
    val id: Int,
    val dayNumber: Int,
    val title: String,
    val shortDescription: String,
    val longDescription: String,
    val imageResId: Int,
    val additionalImageResId: Int? = null
)