package com.thoriqdz.post216buku

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.bookapp.BookAdapter
import com.thoriqdz.post216buku.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
    }

    private fun setupRecyclerView() {
        val adapter = BookAdapter(BookData.books)

        binding.apply {
            recyclerViewBooks.layoutManager = LinearLayoutManager(this@MainActivity)
            recyclerViewBooks.adapter = adapter
            recyclerViewBooks.setHasFixedSize(true)
        }
    }
}