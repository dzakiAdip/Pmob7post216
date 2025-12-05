package com.thoriqdz.post216buku
data class Book(
    val id: Int,
    val title: String,
    val author: String,
    val publishDate: String,
    val description: String,
    val pages: Int,
    val publisher: String,
    val isbn: String,
    val coverUrl: String,
    val rating: Float,
    val genre: String
)
