package com.example.fitpro.data.network


sealed class NetworkResult<out T> {

    data class Success<T>(
        val responseCode: Int,
        val data: T
    ) : NetworkResult<T>()

    data class Error(
        val responseCode: Int?,
        val message: String?,
        val data: Nothing? = null
    ) : NetworkResult<Nothing>()

    data object Loading : NetworkResult<Nothing>()
}