package com.thoriqdz.post216buku

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.bumptech.glide.Glide
import com.example.bookapp.databinding.ActivityBookDetailBinding

class BookDetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityBookDetailBinding

    interface ActivityBookDetailBinding {

    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBookDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Book Details"

        displayBookDetails()
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }

    private fun displayBookDetails() {
        val book = intent.getParcelableExtra<Book>("BOOK_DATA")

        book?.let {
            with(binding) {
                // Load book cover
                Glide.with(this@BookDetailActivity)
                    .load(it.coverUrl)
                    .placeholder(R.drawable.ic_book_placeholder)
                    .into(imgBookDetailCover)

                // Set text values
                tvBookDetailTitle.text = it.title
                tvBookDetailAuthor.text = "by ${it.author}"
                tvPublishDateDetail.text = "Published: ${it.publishDate}"
                tvPagesDetail.text = "Pages: ${it.pages}"
                tvPublisherDetail.text = "Publisher: ${it.publisher}"
                tvIsbnDetail.text = "ISBN: ${it.isbn}"
                tvGenreDetail.text = "Genre: ${it.genre}"
                tvRatingDetail.text = String.format("%.1f", it.rating)
                tvDescriptionDetail.text = it.description
            }
        }
    }
}