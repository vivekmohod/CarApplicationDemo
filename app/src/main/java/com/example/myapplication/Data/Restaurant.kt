package com.example.myapplication.Data

data class Restaurant(
    val name:String,
    val rating: Int,
    val address: String,
    val totalNoOfRooms:Int,
    val roomCategory: String, //Deluxe or Standard
    val amenities: List<String> //swimming pool
    val bedConfiguration: List<String> // king, queen, twin
    val accessibilityFeatures: List<String>
)