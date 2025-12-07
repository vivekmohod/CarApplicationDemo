package com.example.myapplication.Data

data class ChargingStations(
    val charingType: String // level1, level2, level3 charging
    val powerLevel: String,
    val connectors: String,
    val accessibility: String,
    val price: Double
)
