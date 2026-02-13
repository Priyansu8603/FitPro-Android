package com.example.fitpro.data.network

import com.example.fitpro.data.network.dto.authenticationDto.LoginRequestDto
import com.example.fitpro.data.network.dto.authenticationDto.LoginResponseDto
import com.example.fitpro.data.network.dto.authenticationDto.RefreshTokenRequestDto
import com.example.fitpro.data.network.dto.authenticationDto.RefreshTokenResponseDto
import com.example.fitpro.data.network.dto.authenticationDto.RegisterRequestDto
import com.example.fitpro.data.network.dto.authenticationDto.RegisterResponseDto
import com.example.fitpro.data.network.dto.authenticationDto.VerifyOtpRequestDto
import com.example.fitpro.data.network.dto.authenticationDto.VerifyOtpResponseDto
import com.example.fitpro.data.network.dto.cartDto.AddToCartRequestDto
import com.example.fitpro.data.network.dto.cartDto.CartResponseDto
import com.example.fitpro.data.network.dto.cartDto.UpdateCartRequestDto
import com.example.fitpro.data.network.dto.profileDto.ProfileResponseDto
import com.example.fitpro.data.network.dto.profileDto.ProfileUpdateRequest
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    // Authentication
    @POST("auth/login")
    suspend fun login(
        @Body request: LoginRequestDto
    ): Response<LoginResponseDto>

    @POST("auth/register")
    suspend fun signup(
        @Body request: RegisterRequestDto
    ): Response<RegisterResponseDto>

    @POST("auth/verify-otp")
    suspend fun verifyOtp(
        @Body request: VerifyOtpRequestDto
    ): Response<VerifyOtpResponseDto>

    @POST("auth/refresh")
    suspend fun regenerateAccessToken(
        @Body request : RefreshTokenRequestDto
    ): Response<RefreshTokenResponseDto>

    @GET("profile")
    suspend fun getProfile(): Response<ProfileResponseDto>

    @PATCH("profile")
    suspend fun updateProfile(
        @Body request: ProfileUpdateRequest
    ): Response<ProfileResponseDto>


    // Cart
    @GET("api/v1/cart")
    suspend fun getCart(): Response<CartResponseDto>

    @POST("api/v1/cart/items")
    suspend fun addToCart(
        @Body request: AddToCartRequestDto
    ): Response<CartResponseDto>

    @DELETE("api/v1/cart/items/{cartItemId}")
    suspend fun removeCartItem(
        @Path("cartItemId") cartItemId: String
    ): Response<CartResponseDto>

    @PATCH("api/v1/cart/items/{cartItemId}")
    suspend fun updateCartItem(
        @Path("cartItemId") cartItemId: String,
        @Body request: UpdateCartRequestDto
    ): Response<CartResponseDto>

    @DELETE("api/v1/cart")
    suspend fun clearCart(): Response<CartResponseDto>


//    @Headers("isAuthorized: false")
//    @GET("api/auth/regenerateToken")
//    suspend fun regenerateAccessToken(@Query("token") refreshToken: String) : Response<LoginResponse>

//    // Customer Profile
//    @GET("api/customers/profile")
//    suspend fun getProfile(): Response<ApiResponse<CustomerProfile>>
//
//    @PUT("api/customers/profile")
//    suspend fun updateProfile(
//        @Body profile: CustomerProfile
//    ): Response<ApiResponse<CustomerProfile>>
//
//    // Products
//    @GET("api/catalog/search")
//    suspend fun searchProducts(
//        @Query("query") query: String
//    ): Response<ProductSearchResponse>
//
//    @GET("api/catalog/{productId}")
//    suspend fun getProductDetail(
//        @Path("productId") productId: String
//    ): Response<ApiResponse<Product>>
//
//    @GET("api/catalog/recommendations")
//    suspend fun getRecommendedProducts(): Response<ProductSearchResponse>
//

//
//    // Orders
//    @GET("api/orders")
//    suspend fun getOrders(): Response<ApiResponse<List<Order>>>
//
//    @GET("api/orders/{orderId}")
//    suspend fun getOrderDetails(
//        @Path("orderId") orderId: String
//    ): Response<OrderResponse>
//
//    @GET("api/orders/{orderId}/track")
//    suspend fun trackOrder(
//        @Path("orderId") orderId: String
//    ): Response<OrderTrackingResponse>
//
//    @POST("api/orders/checkout")
//    suspend fun checkout(
//        @Body request: CheckoutRequest
//    ): Response<OrderResponse>
//
//    @POST("api/orders/{orderId}/cancel")
//    suspend fun cancelOrder(
//        @Path("orderId") orderId: String
//    ): Response<OrderResponse>
//
//    // Prescriptions
//    @Multipart
//    @POST("api/prescriptions/upload")
//    suspend fun uploadPrescription(
//        @Part file: MultipartBody.Part
//    ): Response<PrescriptionUploadResponse>
//
//    @GET("api/prescriptions/{prescriptionId}")
//    suspend fun getPrescriptionStatus(
//        @Path("prescriptionId") prescriptionId: String
//    ): Response<ApiResponse<Prescription>>
//
//    // Notifications
//    @GET("api/customers/notifications")
//    suspend fun getNotifications(): Response<NotificationResponse>
//
//    @POST("api/customers/notifications/{notificationId}/read")
//    suspend fun markNotificationAsRead(
//        @Path("notificationId") notificationId: String
//    ): Response<ApiResponse<Notification>>
}

// Generic API response wrapper
//data class ApiResponse<T>(
//    val success: Boolean,
//    val data: T?,
//    val message: String,
//    val traceId: String
//)

