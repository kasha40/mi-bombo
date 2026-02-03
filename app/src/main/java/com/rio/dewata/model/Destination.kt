package com.rio.dewata.model

data class Destination(
    val id: Int,
    val name: String,
    val description: String,
    val latitude: Double,
    val longitude: Double,
    val imageResId: Int? = null
)