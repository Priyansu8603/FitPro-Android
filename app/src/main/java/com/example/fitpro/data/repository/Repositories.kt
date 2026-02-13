package com.example.fitpro.data.repository

import com.example.fitpro.data.mock.Banner
import com.example.fitpro.data.network.dto.*
import com.example.fitpro.data.network.dto.profileDto.ProfileResponseDto
import com.example.fitpro.data.network.dto.authenticationDto.LoginRequestDto
import com.example.fitpro.data.network.dto.authenticationDto.LoginResponseDto
import com.example.fitpro.data.network.dto.authenticationDto.RegisterRequestDto
import com.example.fitpro.data.network.dto.authenticationDto.RegisterResponseDto
import com.example.fitpro.data.network.dto.authenticationDto.VerifyOtpRequestDto
import com.example.fitpro.data.network.dto.authenticationDto.VerifyOtpResponseDto
import com.example.fitpro.data.network.dto.profileDto.ProfileUpdateRequest
import com.example.fitpro.data.network.NetworkResult
import com.example.fitpro.domain.models.CartModel
import com.example.fitpro.domain.models.Category
import com.example.fitpro.domain.models.HealthGoal
import com.example.fitpro.domain.models.ProductDetailModel
import com.example.fitpro.domain.models.ProductListModel
import com.example.fitpro.utils.Resource
import kotlinx.coroutines.flow.Flow

interface AuthRepository {

    suspend fun login(
        request : LoginRequestDto
    ): Flow<NetworkResult<LoginResponseDto>>

    suspend fun signup(
        request : RegisterRequestDto
    ): Flow<NetworkResult<RegisterResponseDto>>

    suspend fun verifyOtp(
        request : VerifyOtpRequestDto
    ): Flow<NetworkResult<VerifyOtpResponseDto>>

    suspend fun logout()
    fun isLoggedIn(): Flow<Boolean>

    suspend fun onBoardingCompleted(
    ): Flow<Boolean>

    suspend fun setOnBoardingCompleted(
        completed: Boolean
    )

}

interface ProfileRepository{
    suspend fun getProfile() : Flow<NetworkResult<ProfileResponseDto>>

    suspend fun updateProfile(request : ProfileUpdateRequest) : Flow<NetworkResult<ProfileResponseDto>>
}

interface HealthGoalRepository{

    suspend fun getHealthGoals():Flow<NetworkResult<List<HealthGoal>>>

    suspend fun getProductByHealthGoalId(healthGoalId:String):Flow<NetworkResult<List<ProductListModel>>>

    suspend fun getProductByHealthGoalSlug(healthGoalSlug:String):Flow<NetworkResult<List<ProductListModel>>>

}

interface BannerRepository {

    suspend fun getBanners(): Flow<NetworkResult<List<Banner>>>

}
interface CategoryRepository{

    suspend fun getAllCategories() : Flow<NetworkResult<List<Category>>>

    suspend fun getCategoriesBySlug(categorySlug:String) : Flow<NetworkResult<List<Category>>>

    suspend fun getProductsByCategory(categorySlug: String, page: Int, size: Int) : Flow<NetworkResult<List<ProductListModel>>>

}

interface ProductRepository {

    suspend fun getBestSellerProducts():Flow<NetworkResult<List<ProductListModel>>>

    suspend fun getFeaturedProducts():Flow<NetworkResult<List<ProductListModel>>>

    suspend fun getProducts():Flow<NetworkResult<List<ProductListModel>>>

    suspend fun getProductDetailById(productId:String) : Flow<NetworkResult<ProductDetailModel>>
    suspend fun searchProducts(query: String): Flow<NetworkResult<List<ProductListModel>>>

    suspend fun getRecommendedProducts(): Flow<NetworkResult<List<ProductListModel>>>
}

interface CartRepository {

    suspend fun refreshCart() : Flow<NetworkResult<CartModel>>

    suspend fun addToCart(
        productId: String,
        quantity: Int,
        unitPrice: Double,
        productName: String,
        prescriptionRequired: Boolean,
        prescriptionId: String? = null
    ): Flow<NetworkResult<CartModel>>

    suspend fun removeCartItem(cartItemId: String) : Flow<NetworkResult<CartModel>>

    suspend fun updateCartItem(
        cartItemId: String,
        quantity: Int
    ): Flow<NetworkResult<CartModel>>

    suspend fun clearCart():Flow<NetworkResult<Unit>>

}

interface OrderRepository {
    suspend fun getOrders(): Flow<Resource<List<Order>>>
    suspend fun getOrderDetails(orderId: String): Flow<Resource<Order>>
    suspend fun trackOrder(orderId: String): Flow<Resource<List<OrderEvent>>>
    suspend fun checkout(request: CheckoutRequest): Flow<Resource<Order>>
    suspend fun cancelOrder(orderId: String): Flow<Resource<Order>>
}

interface PrescriptionRepository {
    suspend fun uploadPrescription(file: okhttp3.MultipartBody.Part): Flow<Resource<Prescription>>
    suspend fun getPrescriptionStatus(prescriptionId: String): Flow<Resource<Prescription>>
}

interface NotificationRepository {
    suspend fun getNotifications(): Flow<Resource<List<Notification>>>
    suspend fun markAsRead(notificationId: String): Flow<Resource<Notification>>
}

