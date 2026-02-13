package com.example.fitpro.data.repository

import com.example.fitpro.data.local.DataStoreManager
import com.example.fitpro.data.network.ApiService
import com.example.fitpro.data.network.NetworkResult
import com.example.fitpro.data.network.dto.authenticationDto.LoginRequestDto
import com.example.fitpro.data.network.dto.authenticationDto.LoginResponseDto
import com.example.fitpro.data.network.dto.authenticationDto.RegisterRequestDto
import com.example.fitpro.data.network.dto.authenticationDto.RegisterResponseDto
import com.example.fitpro.data.network.dto.authenticationDto.VerifyOtpRequestDto
import com.example.fitpro.data.network.dto.authenticationDto.VerifyOtpResponseDto
import com.example.fitpro.data.network.safeApiCall
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepositoryImpl @Inject constructor(
    private val apiService: ApiService,
    private val dataStoreManager: DataStoreManager
) : AuthRepository {

    override suspend fun login(
        request: LoginRequestDto
    ): Flow<NetworkResult<LoginResponseDto>> = flow {

        emit(NetworkResult.Loading)

        when (val result = safeApiCall {
            apiService.login(request)
        }) {
            is NetworkResult.Success -> {
                dataStoreManager.saveLoginInfo(result.data)
                emit(result)
            }

            is NetworkResult.Error -> emit(result)

            NetworkResult.Loading -> Unit
        }

    }.flowOn(Dispatchers.IO)



    override suspend fun signup(
        request: RegisterRequestDto
    ): Flow<NetworkResult<RegisterResponseDto>> = flow {

        emit(NetworkResult.Loading)

        when (val result = safeApiCall {
            apiService.signup(request)
        }) {
            is NetworkResult.Success -> emit(result)
            is NetworkResult.Error -> emit(result)
            NetworkResult.Loading -> Unit
        }

    }.flowOn(Dispatchers.IO)


    override suspend fun verifyOtp(
        request: VerifyOtpRequestDto
    ): Flow<NetworkResult<VerifyOtpResponseDto>> = flow {

        emit(NetworkResult.Loading)

        when (val result = safeApiCall {
            apiService.verifyOtp(request)
        }) {
            is NetworkResult.Success -> emit(result)
            is NetworkResult.Error -> emit(result)
            NetworkResult.Loading -> Unit
        }

    }.flowOn(Dispatchers.IO)

    override suspend fun logout() {
        dataStoreManager.clearSession()
    }

    override fun isLoggedIn(): Flow<Boolean> =
        dataStoreManager
            .accessTokenFlow()
            .map { it.isNotEmpty() }



    override suspend fun onBoardingCompleted(): Flow<Boolean> =
        dataStoreManager
            .onBoardingCompletedFlow()


    override suspend fun setOnBoardingCompleted(completed: Boolean) {
        dataStoreManager.saveOnBoardingCompleted(completed)
    }

}
