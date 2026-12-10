package com.example.androidapidemo.data

import com.example.androidapidemo.model.Article
import java.io.IOException
import retrofit2.HttpException

class NewsRepository(
    private val apiService: INewsApiService
) {

    suspend fun getTopHeadlines(
        country: String,
        apiKey: String
    ): List<Article> {

        val response = apiService.getTopHeadlines(
            country = country,
            apiKey = apiKey
        )

        if (!response.isSuccessful) {
            throw HttpException(response)
        }

        return response.body()?.articles
            ?: throw IOException("Empty response from server")
    }
}