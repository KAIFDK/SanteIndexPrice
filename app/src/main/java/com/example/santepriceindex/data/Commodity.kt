package com.example.santepriceindex.data

data class Commodity(
    val id: String = "",
    val name: String = "",
    val mandiPrice: Double = 0.0,
    val trend: String = "STABLE" // "UP", "DOWN", "STABLE"
)
