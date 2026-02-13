package com.example.fitpro.data.repository

import com.example.fitpro.data.local.DataStoreManager
import com.example.fitpro.data.network.dto.profileDto.ProfileResponseDto
import com.example.fitpro.data.network.dto.profileDto.ProfileUpdateRequest
import com.example.fitpro.data.network.ApiService
import com.example.fitpro.data.network.NetworkResult
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ProfileRepositoryImpl @Inject constructor(
    private val apiService: ApiService,
    private val dataStoreManager: DataStoreManager

): ProfileRepository {


    override suspend fun getProfile(): Flow<NetworkResult<ProfileResponseDto>> = flow{
        emit(NetworkResult.Loading)

        val cachedProfile = dataStoreManager.getCachedProfile()

        if (cachedProfile != null) {
            emit(
                NetworkResult.Success(
                    responseCode = 200,
                    data = ProfileResponseDto(
                        fullName = cachedProfile.name,
                        email = cachedProfile.email,
                        profileImageUrl = cachedProfile.imageUrl,
                        dob = "",
                        gender ="",
                        mobile = "",
                        createdAt = "",
                        updatedAt = "",
                        customerId = "",
                        emailVerified = false,
                        mobileVerified = false,
                        preferredLanguage = "",
                    )
                )
            )
            return@flow
        }

        val profileResponse = apiService.getProfile()

        if (profileResponse.isSuccessful) {

            val body = profileResponse.body()

            if (body != null) {

                dataStoreManager.saveProfileData(
                    name = body.fullName,
                    email = body.email,
                    url = body.profileImageUrl?:""
                )
                emit(
                    NetworkResult.Success(
                        responseCode = profileResponse.code(),
                        data = body
                    )
                )
            } else {
                emit(
                    NetworkResult.Error(
                        responseCode = profileResponse.code(),
                        message = "Empty response from server"
                    )
                )
            }

        } else {

            val message = when (profileResponse.code()) {
                400 -> profileResponse.message()
                409 -> profileResponse.message()
                422 -> profileResponse.message()
                else -> "Signup failed (code ${profileResponse.code()})"
            }

            emit(
                NetworkResult.Error(
                    responseCode = profileResponse.code(),
                    message = message
                )
            )
        }
    }.catch { e ->
        emit(
            NetworkResult.Error(
                responseCode = -1,
                message = e.localizedMessage ?: "Network error"
            )
        )
    }

    override suspend fun updateProfile(
        request: ProfileUpdateRequest
    ): Flow<NetworkResult<ProfileResponseDto>> = flow {
        emit(NetworkResult.Loading)

        val profileResponse = apiService.updateProfile(request)

        if (profileResponse.isSuccessful) {

            val body = profileResponse.body()

            if (body != null) {

                dataStoreManager.saveProfileData(
                    name = body.fullName,
                    email = body.email,
                    url = body.profileImageUrl?:""
                )
                emit(
                    NetworkResult.Success(
                        responseCode = profileResponse.code(),
                        data = body
                    )
                )
            } else {
                emit(
                    NetworkResult.Error(
                        responseCode = profileResponse.code(),
                        message = "Empty response from server"
                    )
                )
            }

        } else {

            val message = when (profileResponse.code()) {
                400 -> profileResponse.message()
                409 -> profileResponse.message()
                422 -> profileResponse.message()
                else -> "Signup failed (code ${profileResponse.code()})"
            }

            emit(
                NetworkResult.Error(
                    responseCode = profileResponse.code(),
                    message = message
                )
            )
        }

    }.catch { e ->
        emit(
            NetworkResult.Error(
                responseCode = -1,
                message = e.localizedMessage ?: "Network error"
            )
        )
    }
}