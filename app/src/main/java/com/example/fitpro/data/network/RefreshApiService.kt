package com.example.fitpro.data.network

import com.example.fitpro.data.network.dto.authenticationDto.RefreshTokenRequestDto
import com.example.fitpro.data.network.dto.authenticationDto.RefreshTokenResponseDto
import retrofit2.http.Body
import retrofit2.http.POST

interface RefreshApiService {

    @POST("auth/refresh")
    suspend fun refreshToken(
        @Body request: RefreshTokenRequestDto
    ): RefreshTokenResponseDto
}
