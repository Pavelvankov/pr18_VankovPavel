package com.example.pr18_vankovpavel

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ViewActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_view)

        val prefsHelper = PrefsHelper(this)
        val tvBooks = findViewById<TextView>(R.id.tvBooks)

        val books = prefsHelper.getBooks()
        if (books.isEmpty()) {
            tvBooks.text = "Библиотека пуста"
        } else {
            val booksText = StringBuilder()
            books.forEachIndexed { index, book ->
                booksText.append("${index + 1}. ${book.title}\n")
                booksText.append("   Автор: ${book.author}\n")
                booksText.append("   Год: ${book.year}\n\n")
            }
            tvBooks.text = booksText.toString()
        }

        findViewById<Button>(R.id.btnBack).setOnClickListener {
            finish()
        }
    }
}