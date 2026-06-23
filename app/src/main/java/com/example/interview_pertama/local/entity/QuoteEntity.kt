package com.example.interview_pertama.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlin.time.ExperimentalTime

@Entity(tableName = "quote")
data class Quote(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    @ColumnInfo(name=  "quoteBody")
    val quoteBody: String,
    @ColumnInfo(name=  "nameAuthor")
    val nameAuthor: String,
    @ColumnInfo(name=  "timeStamp")
    val timeStamp: String,
)
