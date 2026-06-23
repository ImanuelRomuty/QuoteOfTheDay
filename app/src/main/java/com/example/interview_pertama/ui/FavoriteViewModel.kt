package com.example.interview_pertama.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.interview_pertama.local.entity.Quote
import com.example.interview_pertama.storage.FavoriteRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class FavoriteViewModel(
    private val repository: FavoriteRepository
) : ViewModel() {

    enum class DemoState { LOADING, ERROR }

    private val _insertResult = MutableLiveData<Boolean?>()
    val insertResult: LiveData<Boolean?> = _insertResult

    private val _demoState = MutableLiveData<DemoState?>(null)
    val demoState: LiveData<DemoState?> = _demoState

    fun getFavorites(): LiveData<List<Quote>> = repository.getFavorites()

    fun insertFavorite(quote: Quote) {
        viewModelScope.launch(Dispatchers.IO) {
            val existing = repository.findDuplicate(quote.quoteBody, quote.nameAuthor)
            if (existing != null) {
                _insertResult.postValue(false)
            } else {
                repository.insertFavorite(quote)
                _insertResult.postValue(true)
            }
        }
    }

    fun deleteFavorite(quote: Quote) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.deleteFavorite(quote)
        }
    }

    fun demoLoading() {
        _demoState.value = DemoState.LOADING
    }

    fun demoError() {
        _demoState.value = DemoState.ERROR
    }

    fun demoNormal() {
        _demoState.value = null
    }
}
