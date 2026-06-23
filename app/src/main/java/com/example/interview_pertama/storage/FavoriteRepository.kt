package com.example.interview_pertama.storage

import androidx.lifecycle.LiveData
import com.example.interview_pertama.local.entity.Quote

class FavoriteRepository(private val quoteDataSource: FavoriteDataSource) {

    suspend fun insertFavorite(favoriteQuote: Quote): Long =
        quoteDataSource.insertFavorite(favoriteQuote)

    fun getFavorites(): LiveData<List<Quote>> = quoteDataSource.getAllFavorites()

    suspend fun deleteFavorite(quote: Quote) = quoteDataSource.deleteFavorite(quote)

    suspend fun findDuplicate(body: String, author: String): Quote? =
        quoteDataSource.findDuplicate(body, author)
}
