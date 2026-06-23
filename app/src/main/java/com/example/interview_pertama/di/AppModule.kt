package com.example.interview_pertama.di

import com.example.interview_pertama.storage.FavoriteDataSource
import com.example.interview_pertama.storage.FavoriteRepository
import com.example.interview_pertama.storage.QuoteRemoteDataSource
import com.example.interview_pertama.storage.QuoteRepository
import com.example.interview_pertama.storage.QuoteRepositoryImpl
import com.example.interview_pertama.ui.FavoriteViewModel
import com.example.interview_pertama.ui.HomeViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val viewModelModule = module {
    viewModel { HomeViewModel(get()) }
    viewModel { FavoriteViewModel(get()) }
}

val repositoryModule = module {
    single<QuoteRepository> { QuoteRepositoryImpl(get()) }
    single { FavoriteRepository(get()) }
}

val remoteDataSourceModule = module {
    single { QuoteRemoteDataSource(get()) }
    single { FavoriteDataSource(get()) }
}
