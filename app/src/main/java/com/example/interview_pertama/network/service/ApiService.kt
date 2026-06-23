package com.example.interview_pertama.network.service

import com.example.interview_pertama.network.response.GetQuoteResponse
import retrofit2.http.GET

interface ApiService {
    @GET("qotd")
    suspend fun getQuote(): GetQuoteResponse
}