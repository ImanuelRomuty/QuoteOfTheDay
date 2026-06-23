package com.example.interview_pertama.di

import androidx.room.Room
import com.example.interview_pertama.local.db.ComposeAppDatabase
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val localModule = module {
    factory { get<ComposeAppDatabase>().quoteao() }
    single {
        Room.databaseBuilder(
            androidContext(),
            ComposeAppDatabase::class.java, "QuoteDatabase.db").fallbackToDestructiveMigration().build()
    }
}
