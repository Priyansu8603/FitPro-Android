//package com.example.fitpro.test.repository
//
//import com.example.fitpro.data.models.AuthData
//import com.example.fitpro.data.models.CustomerProfile
//import com.example.fitpro.data.repository.AuthRepository
//import com.example.fitpro.utils.Resource
//import kotlinx.coroutines.flow.Flow
//import kotlinx.coroutines.flow.flow
//
//class FakeAuthRepository : AuthRepository {
//    var shouldReturnError = false
//    var errorMessage = "Test error"
//    var loginResponse: AuthData? = null
//    var isUserLoggedIn = false
//
//    override suspend fun login(
//        email: String?,
//        password: String?,
//        mobile: String?,
//        otp: String?
//    ): Flow<Resource<AuthData>> = flow {
//        emit(Resource.Loading())
//        if (shouldReturnError) {
//            emit(Resource.Error(errorMessage))
//        } else {
//            val authData = loginResponse ?: AuthData(
//                token = "fake_token",
//                refreshToken = "fake_refresh",
//                customer = CustomerProfile(
//                    id = "cust_001",
//                    name = "Test User",
//                    email = email ?: "test@example.com",
//                    mobile = mobile ?: "+919876543210",
//                    emailVerified = true,
//                    mobileVerified = true,
//                    addresses = emptyList(),
//                    createdAt = "2024-01-01T00:00:00Z",
//                    updatedAt = "2024-11-05T00:00:00Z"
//                )
//            )
//            emit(Resource.Success(authData))
//        }
//    }
//
//    override suspend fun signup(name: String, email: String, mobile: String, password: String): Flow<Resource<AuthData>> = flow {
//        emit(Resource.Loading())
//        if (shouldReturnError) {
//            emit(Resource.Error(errorMessage))
//        } else {
//            val authData = AuthData(
//                token = "fake_token",
//                refreshToken = "fake_refresh",
//                customer = CustomerProfile(
//                    id = "cust_new",
//                    name = name,
//                    email = email,
//                    mobile = mobile,
//                    emailVerified = false,
//                    mobileVerified = false,
//                    addresses = emptyList(),
//                    createdAt = "2024-11-05T00:00:00Z",
//                    updatedAt = "2024-11-05T00:00:00Z"
//                )
//            )
//            emit(Resource.Success(authData))
//        }
//    }
//
//    override suspend fun verifyOtp(mobile: String, otp: String): Flow<Resource<AuthData>> = flow {
//        emit(Resource.Loading())
//        if (shouldReturnError || otp != "123456") {
//            emit(Resource.Error(if (otp != "123456") "Invalid OTP" else errorMessage))
//        } else {
//            val authData = AuthData(
//                token = "fake_token",
//                refreshToken = "fake_refresh",
//                customer = CustomerProfile(
//                    id = "cust_001",
//                    name = "Test User",
//                    email = "test@example.com",
//                    mobile = mobile,
//                    emailVerified = true,
//                    mobileVerified = true,
//                    addresses = emptyList(),
//                    createdAt = "2024-01-01T00:00:00Z",
//                    updatedAt = "2024-11-05T00:00:00Z"
//                )
//            )
//            emit(Resource.Success(authData))
//        }
//    }
//
//    override suspend fun logout() {
//        isUserLoggedIn = false
//    }
//
//    override fun isLoggedIn(): Flow<Boolean> = flow {
//        emit(isUserLoggedIn)
//    }
//}
//
