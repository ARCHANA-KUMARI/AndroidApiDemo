package com.example.androidapidemo.model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.androidapidemo.data.NewsRepository

class NewsViewModelFactory(
    private val repository: NewsRepository,
    private val apiKey: String
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        if (modelClass.isAssignableFrom(NewsViewModel::class.java)) {

            @Suppress("UNCHECKED_CAST")
            return NewsViewModel(repository, apiKey) as T
        }

        throw IllegalArgumentException("Unknown ViewModel class")
    }
}