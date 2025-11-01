package com.example.pr18_vankovpavel

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AddActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add)

        val prefsHelper = PrefsHelper(this)
        val etTitle = findViewById<EditText>(R.id.etTitle)
        val etAuthor = findViewById<EditText>(R.id.etAuthor)
        val etYear = findViewById<EditText>(R.id.etYear)

        findViewById<Button>(R.id.btnSave).setOnClickListener {
            val title = etTitle.text.toString()
            val author = etAuthor.text.toString()
            val year = etYear.text.toString()

            if (title.isEmpty() || author.isEmpty() || year.isEmpty()) {
                Toast.makeText(this, "Заполните все поля", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val books = prefsHelper.getBooks().toMutableList()
            books.add(Book(title, author, year))
            prefsHelper.saveBooks(books)

            Toast.makeText(this, "Книга сохранена!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}