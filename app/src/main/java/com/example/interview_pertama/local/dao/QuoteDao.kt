package com.example.interview_pertama.local.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.example.interview_pertama.local.entity.Quote

@Dao
interface QuoteDao {

    @Insert
    suspend fun insert(quote: Quote): Long

    @Query("SELECT * FROM quote ORDER BY id DESC")
    fun getAllFavorites(): LiveData<List<Quote>>

    @Delete
    suspend fun delete(quote: Quote): Int

    @Query("SELECT * FROM quote WHERE quoteBody = :body AND nameAuthor = :author LIMIT 1")
    suspend fun findDuplicate(body: String, author: String): Quote?
}
