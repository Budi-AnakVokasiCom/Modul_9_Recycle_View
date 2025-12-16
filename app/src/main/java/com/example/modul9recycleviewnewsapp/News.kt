package com.example.modul9recycleviewnewsapp

data class News(
    val title: String,
    val image: Any, // Menggunakan Any untuk mendukung URL (String) dan drawable (Int)
    val viewType: Int
)
