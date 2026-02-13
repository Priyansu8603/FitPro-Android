package com.example.fitpro.data.network

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import retrofit2.Response
import java.io.IOException

suspend inline fun <T> safeApiCall(
    crossinline apiCall: suspend () -> Response<T>
): NetworkResult<T> {

    return try {

        val response = apiCall()

        if (response.isSuccessful) {

            val body = response.body()

            if (body != null) {
                NetworkResult.Success(
                    responseCode = response.code(),
                    data = body
                )
            } else {
                NetworkResult.Error(
                    responseCode = response.code(),
                    message = "Response body is null"
                )
            }

        } else {
            NetworkResult.Error(
                responseCode = response.code(),
                message = response.message()
            )
        }

    } catch (e: IOException) {
        NetworkResult.Error(
            responseCode = null,
            message = "Network error. Please check your connection."
        )
    } catch (e: Exception) {
        NetworkResult.Error(
            responseCode = null,
            message = e.localizedMessage ?: "Something went wrong"
        )
    }
}

inline fun <T> safeApiFlow(
    crossinline apiCall: suspend () -> Response<T>
): Flow<NetworkResult<T>> = flow {

    emit(NetworkResult.Loading)

    val result = safeApiCall { apiCall() }

    emit(result)

}.flowOn(Dispatchers.IO)