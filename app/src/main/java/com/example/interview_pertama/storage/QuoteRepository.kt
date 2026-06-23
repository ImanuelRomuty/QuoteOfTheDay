package com.example.interview_pertama.storage

import com.example.interview_pertama.network.NetworkResult
import com.example.interview_pertama.network.response.GetQuoteResponse

interface QuoteRepository {
    suspend fun fetchQuote(): NetworkResult<GetQuoteResponse>
}

class QuoteRepositoryImpl(val dataSource: QuoteRemoteDataSource) : QuoteRepository {
    override suspend fun fetchQuote(): NetworkResult<GetQuoteResponse> {
        return try {
            val response = dataSource.getQuote()
            if (response.quote != null) {
                NetworkResult.Success(response)
            } else {
                NetworkResult.Error(null, "Empty response")
            }
        } catch (e: Exception) {
            NetworkResult.Error(null, e.message ?: "Something went wrong")
        }
    }
}
