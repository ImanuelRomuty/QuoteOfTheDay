package com.example.interview_pertama.network

sealed class NetworkResult<out R> private constructor() {
    data class Success<out T>(val data: T) : NetworkResult<T>()
    data class Error(val code: Int? = null, val error: String? = null) : NetworkResult<Nothing>()
    object Loading : NetworkResult<Nothing>()
}