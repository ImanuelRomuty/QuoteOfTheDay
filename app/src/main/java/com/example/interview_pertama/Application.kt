package com.example.interview_pertama

import android.app.Application
import com.example.interview_pertama.di.localModule
import com.example.interview_pertama.di.networkModule
import com.example.interview_pertama.di.remoteDataSourceModule
import com.example.interview_pertama.di.repositoryModule
import com.example.interview_pertama.di.viewModelModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext.startKoin

class App: Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@App)
            modules(
                networkModule,
                viewModelModule,
                repositoryModule,
                remoteDataSourceModule,
                localModule
            )
        }
    }
}