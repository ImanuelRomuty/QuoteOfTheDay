package com.example.interview_pertama.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.interview_pertama.network.NetworkResult
import com.example.interview_pertama.network.response.GetQuoteResponse
import com.example.interview_pertama.storage.QuoteRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class HomeViewModel(
    private val repository: QuoteRepository
) : ViewModel() {

    private val _quote = MutableLiveData<NetworkResult<GetQuoteResponse>>()
    val quote: LiveData<NetworkResult<GetQuoteResponse>> = _quote

    init {
        loadQuote()
    }

    fun loadQuote() {
        viewModelScope.launch(Dispatchers.IO) {
            _quote.postValue(NetworkResult.Loading)
            val result = repository.fetchQuote()
            _quote.postValue(result)
        }
    }

    fun demoLoading() {
        _quote.value = NetworkResult.Loading
    }

    fun demoError() {
        _quote.value = NetworkResult.Error(error = "Something went wrong")
    }

    fun demoNormal() {
        loadQuote()
    }
}
