package com.example.api_app.ui

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.api_app.data.db.GifDatabase

class GifViewModelFactory(
    private val context: Context,
    private val query: String
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return GifViewModel(GifDatabase.get(context), query) as T
    }
}