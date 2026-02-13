package com.example.fitpro.data.repository

import com.example.fitpro.data.mapper.toDomain
import com.example.fitpro.data.network.ApiService
import com.example.fitpro.data.network.NetworkResult
import com.example.fitpro.data.network.dto.cartDto.AddToCartRequestDto
import com.example.fitpro.data.network.dto.cartDto.UpdateCartRequestDto
import com.example.fitpro.data.network.safeApiFlow
import com.example.fitpro.domain.models.CartModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject


class CartRepositoryImpl @Inject constructor(
    private val apiService: ApiService
) : CartRepository {

    override suspend fun refreshCart(): Flow<NetworkResult<CartModel>> {

        delay(6000)

        return safeApiFlow {
            apiService.getCart()
        }.map { result ->

            when (result) {

                is NetworkResult.Success -> {
                    NetworkResult.Success(
                        responseCode = result.responseCode,
                        data = result.data.toDomain()
                    )
                }

                is NetworkResult.Error -> result

                NetworkResult.Loading -> NetworkResult.Loading
            }
        }
    }

    override suspend fun addToCart(
        productId: String,
        quantity: Int,
        unitPrice: Double,
        productName: String,
        prescriptionRequired: Boolean,
        prescriptionId: String?
    ): Flow<NetworkResult<CartModel>> {

        val request = AddToCartRequestDto(
            productId = productId,
            quantity = quantity,
            unitPrice = unitPrice.toBigDecimal(),
            productName = productName,
            prescriptionRequired = prescriptionRequired,
            prescriptionId = prescriptionId
        )

        return safeApiFlow {
            apiService.addToCart(request)
        }.map { result ->

            when (result) {

                is NetworkResult.Success -> {
                    NetworkResult.Success(
                        responseCode = result.responseCode,
                        data = result.data.toDomain()
                    )
                }

                is NetworkResult.Error -> result

                NetworkResult.Loading -> NetworkResult.Loading
            }
        }
    }

    override suspend fun removeCartItem(
        cartItemId: String
    ): Flow<NetworkResult<CartModel>> {

        return safeApiFlow {
            apiService.removeCartItem(cartItemId)
        }.map { result ->

            when (result) {

                is NetworkResult.Success -> {
                    NetworkResult.Success(
                        responseCode = result.responseCode,
                        data = result.data.toDomain()
                    )
                }

                is NetworkResult.Error -> result

                NetworkResult.Loading -> NetworkResult.Loading
            }
        }
    }

    override suspend fun updateCartItem(
        cartItemId: String,
        quantity: Int
    ): Flow<NetworkResult<CartModel>> {

        val request = UpdateCartRequestDto(quantity)

        return safeApiFlow {
            apiService.updateCartItem(cartItemId, request)
        }.map { result ->

            when (result) {

                is NetworkResult.Success -> {
                    NetworkResult.Success(
                        responseCode = result.responseCode,
                        data = result.data.toDomain()
                    )
                }

                is NetworkResult.Error -> result

                NetworkResult.Loading -> NetworkResult.Loading
            }
        }
    }

    override suspend fun clearCart(): Flow<NetworkResult<Unit>> {

        return safeApiFlow {
            apiService.clearCart()
        }.map { result ->

            when (result) {

                is NetworkResult.Success -> {
                    NetworkResult.Success(
                        responseCode = result.responseCode,
                        data = Unit
                    )
                }

                is NetworkResult.Error -> result

                NetworkResult.Loading -> NetworkResult.Loading
            }
        }
    }
}