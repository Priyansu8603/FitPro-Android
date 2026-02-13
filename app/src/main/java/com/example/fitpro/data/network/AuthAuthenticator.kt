package com.example.fitpro.data.network

import com.example.fitpro.data.local.DataStoreManager
import com.example.fitpro.data.network.dto.authenticationDto.RefreshTokenRequestDto
import kotlinx.coroutines.runBlocking
import okhttp3.Authenticator
import okhttp3.Request
import okhttp3.Response
import okhttp3.Route
import javax.inject.Inject

class AuthAuthenticator @Inject constructor(
    private val refreshApiService: RefreshApiService,
    private val dataStoreManager: DataStoreManager
) : Authenticator {

    override fun authenticate(route: Route?, response: Response): Request? {

        // Prevent infinite loop
        if (responseCount(response) >= 2) {
            runBlocking { dataStoreManager.clearSession() }
            return null
        }

        val refreshToken = runBlocking {
            dataStoreManager.getRefreshToken()
        }

        val newAccessToken = try {
            runBlocking {
                refreshApiService
                    .refreshToken(RefreshTokenRequestDto(refreshToken))
                    .accessToken
            }
        } catch (e: Exception) {
            null
        } ?: return null

        runBlocking {
            dataStoreManager.saveAccessToken(newAccessToken)
        }

        return response.request.newBuilder()
            .header("Authorization", "Bearer $newAccessToken")
            .build()
    }

    private fun responseCount(response: Response): Int {
        var count = 1
        var prior = response.priorResponse
        while (prior != null) {
            count++
            prior = prior.priorResponse
        }
        return count
    }
}

