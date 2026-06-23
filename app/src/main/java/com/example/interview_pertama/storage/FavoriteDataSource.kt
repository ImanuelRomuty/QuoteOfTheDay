package com.example.interview_pertama.storage

import androidx.lifecycle.LiveData
import com.example.interview_pertama.local.dao.QuoteDao
import com.example.interview_pertama.local.entity.Quote

class FavoriteDataSource(private val favoriteDao: QuoteDao) {

    suspend fun insertFavorite(quote: Quote): Long = favoriteDao.insert(quote)

    fun getAllFavorites(): LiveData<List<Quote>> = favoriteDao.getAllFavorites()

    suspend fun deleteFavorite(quote: Quote) = favoriteDao.delete(quote)

    suspend fun findDuplicate(body: String, author: String): Quote? =
        favoriteDao.findDuplicate(body, author)
}
