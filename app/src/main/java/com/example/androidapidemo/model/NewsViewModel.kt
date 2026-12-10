package com.example.androidapidemo.model

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.androidapidemo.data.NewsRepository
import java.io.IOException
import kotlinx.coroutines.CancellationException

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import retrofit2.HttpException

class NewsViewModel(
    private val repository: NewsRepository,
    private val apiKey: String
) : ViewModel() {

    companion object {
        private const val TAG = "NewsViewModel"
    }
    private val _newsState =
        MutableStateFlow<NewsUiState>(NewsUiState.Idle)

    val newsState: StateFlow<NewsUiState> =
        _newsState.asStateFlow()

    fun loadTopHeadlines() {

        viewModelScope.launch {

            _newsState.value = NewsUiState.Loading

            try {

                val articles = repository.getTopHeadlines(
                    country = "in",
                    apiKey = apiKey
                )

                Log.i(TAG, "loadTopHeadlines: articles: $articles")
                _newsState.value =
                    NewsUiState.Success(articles)

            } catch (e: CancellationException) {

                throw e

            } catch (e: IOException) {

                _newsState.value =
                    NewsUiState.Error("Network connection failed")

            } catch (e: HttpException) {

                _newsState.value =
                    NewsUiState.Error("HTTP Error: ${e.code()}")

            } catch (e: Exception) {

                _newsState.value =
                    NewsUiState.Error(
                        e.message ?: "Something went wrong"
                    )
            }
        }
    }
}