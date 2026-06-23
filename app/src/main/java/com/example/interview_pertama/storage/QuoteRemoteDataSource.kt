package com.example.interview_pertama.storage

import com.example.interview_pertama.network.service.ApiService

class QuoteRemoteDataSource(private val apiService: ApiService) {
    suspend fun getQuote() = apiService.getQuote()
}