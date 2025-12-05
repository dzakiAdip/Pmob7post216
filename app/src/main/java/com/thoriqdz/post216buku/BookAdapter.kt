package com.example.bookapp

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.bookapp.databinding.ItemBookBinding
import com.thoriqdz.post216buku.Book
import com.thoriqdz.post216buku.databinding.ItemBookBinding

class BookAdapter(private val books: List<Book>) :
    RecyclerView.Adapter<BookAdapter.BookViewHolder>() {

    inner class BookViewHolder(val binding: ItemBookBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookViewHolder {
        val binding = ItemBookBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return BookViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BookViewHolder, position: Int) {
        val book = books[position]

        with(holder.binding) {
            tvBookTitle.text = book.title
            tvBookAuthor.text = book.author
            tvPublishDate.text = book.publishDate
            tvRating.text = String.format("%.1f", book.rating)

            // Load image using Glide
            Glide.with(root.context)
                .load(book.coverUrl)
                .placeholder(R.drawable.ic_book_placeholder)
                .error(R.drawable.ic_book_error)
                .into(imgBookCover)

            // Click listener
            root.setOnClickListener {
                val intent = Intent(root.context, BookDetailActivity::class.java).apply {
                    putExtra("BOOK_DATA", book)
                }
                root.context.startActivity(intent)
            }
        }
    }

    override fun getItemCount(): Int = books.size
}