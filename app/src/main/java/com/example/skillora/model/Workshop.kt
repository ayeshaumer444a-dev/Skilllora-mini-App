package com.example.skillora.model

data class Workshop(
    val title: String,
    val instructor: String,
    val date: String,
    val seats: Int,
    val totalSeats: Int,
    val category: String,
    val image: Int
)