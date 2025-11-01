package com.example.pr18_vankovpavel

import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class PrefsHelper(context: Context) {

    private val prefs: SharedPreferences = context.getSharedPreferences("library", Context.MODE_PRIVATE)
    private val gson = Gson()

    fun saveBooks(books: List<Book>) {
        val json = gson.toJson(books)
        prefs.edit().putString("books", json).apply()
    }

    fun getBooks(): List<Book> {
        val json = prefs.getString("books", null)
        return if (json != null) {
            val type = object : TypeToken<List<Book>>() {}.type
            gson.fromJson(json, type) ?: emptyList()
        } else {
            emptyList()
        }
    }
}