package com.example.fitpro.data.network

import com.example.fitpro.data.network.dto.productDto.ProductDetail
import com.example.fitpro.data.network.dto.productDto.ProductList
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface CatalogApiService {

    // Search Products
    @GET("catalog/products/search")
    suspend fun searchProducts(
        @Query("query") query: String,
        @Query("page") page: Int,
        @Query("size") size: Int
    ): PageResponse<ProductList>

    // Get Product Details by ID
    @GET("catalog/products/{productId}")
    suspend fun getProductDetails(
        @Path("productId") productId: String
    ): ProductDetail
}
