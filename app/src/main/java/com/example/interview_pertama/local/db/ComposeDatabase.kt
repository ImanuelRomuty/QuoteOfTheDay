package com.example.interview_pertama.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.interview_pertama.local.dao.QuoteDao
import com.example.interview_pertama.local.entity.Quote

@Database(entities = [Quote::class], version = 1, exportSchema = false)
abstract class ComposeAppDatabase : RoomDatabase() {
    abstract fun quoteao(): QuoteDao
}