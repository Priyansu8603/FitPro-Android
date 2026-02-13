package com.example.fitpro.data.network

import com.example.fitpro.data.network.dto.productDto.Brand
import com.example.fitpro.data.network.dto.productDto.CategoryDto
import com.example.fitpro.data.network.dto.productDto.HealthGoalDto
import com.example.fitpro.data.network.dto.productDto.ProductImages
import com.example.fitpro.data.network.dto.productDto.ProductDetail
import com.example.fitpro.data.network.dto.productDto.ProductList
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface SupplementsApiService {

    //  List Products
    @GET("api/v1/supplements")
    suspend fun listSupplements(
        @Query("page") page: Int,
        @Query("size") size: Int
    ): Response<PageResponse<ProductList>>

    //  Get Product by Slug
    @GET("api/v1/supplements/{slug}")
    suspend fun getProductBySlug(
        @Path("slug") slug: String
    ): Response<ProductDetail>

    // Featured Products
    @GET("api/v1/supplements/featured")
    suspend fun getFeaturedProducts(
        @Query("limit") limit: Int
    ): Response<List<ProductList>>

    // Bestsellers
    @GET("api/v1/supplements/bestsellers")
    suspend fun getBestsellers(
        @Query("limit") limit: Int
    ): Response<List<ProductList>>

    // New Arrivals
    @GET("api/v1/supplements/new-arrivals")
    suspend fun getNewArrivals(
        @Query("limit") limit: Int
    ): Response<List<ProductList>>

    // Related Products
    @GET("api/v1/supplements/{slug}/related")
    suspend fun getRelatedProducts(
        @Path("slug") slug: String,
        @Query("limit") limit: Int
    ): Response<List<ProductList>>

    //  Product Images
    @GET("api/v1/supplements/{id}/images")
    suspend fun getProductImages(
        @Path("id") productId: String
    ): Response<List<ProductImages>>

    @GET("api/v1/supplements/recommended")
    suspend fun getRecommended(): Response<List<ProductList>>


    /**************************** Search Supplements ****************************/


    //  Typeahead Search
    @GET("api/v1/supplements/search/typeahead")
    suspend fun typeaheadSearch(
        @Query("q") query: String,
        @Query("limit") limit: Int
    ): List<String>



    //  Full-text Search
    @GET("api/v1/supplements/search")
    suspend fun fullTextSearch(
        @Query("q") query: String,
        @Query("page") page: Int,
        @Query("size") size: Int,
        @Query("sort") sort: String
    ): Response<List<ProductList>>


//
//    // Search with Filters
//    @GET("api/v1/supplements/search")
//    suspend fun searchWithFilters(
//        @Query("q") query: String,
//        @Query("minPrice") minPrice: Int?,
//        @Query("maxPrice") maxPrice: Int?,
//        @Query("inStockOnly") inStockOnly: Boolean?,
//        @Query("sort") sort: String?,
//        @Query("page") page: Int,
//        @Query("size") size: Int
//    ): SearchResponse

    // Also Bought Products
    @GET("api/v1/supplements/{id}/also-bought")
    suspend fun getAlsoBoughtProducts(
        @Path("id") productId: String,
        @Query("limit") limit: Int
    ): List<ProductList>


    /*************************** Supplements By Health Goals ***************************/


    //  List Health Goals
    @GET("api/v1/supplements/health-goals")
    suspend fun listHealthGoals(): Response<List<HealthGoalDto>>
    // 📦 Products by Health Goal ID
    @GET("api/v1/supplements/health-goals/{id}/products")
    suspend fun getProductsByHealthGoalId(
        @Path("id") goalId: String,
        @Query("page") page: Int,
        @Query("size") size: Int
    ): Response<PageResponse<ProductList>>

    // Products by Health Goal Slug
    @GET("api/v1/supplements/health-goals/slug/{slug}/products")
    suspend fun getProductsByHealthGoalSlug(
        @Path("slug") slug: String,
        @Query("page") page: Int,
        @Query("size") size: Int
    ): Response<PageResponse<ProductList>>


    /*************************** Supplements By Brands ***************************/


    // List Brands
    @GET("api/v1/supplements/brands")
    suspend fun listBrands(): Response<List<Brand>>

    //  Get Brand by Slug
    @GET("api/v1/supplements/brands/{slug}")
    suspend fun getBrandBySlug(
        @Path("slug") slug: String
    ): Response<Brand>

    // Products by Brand
    @GET("api/v1/supplements/brands/{slug}/products")
    suspend fun getProductsByBrand(
        @Path("slug") slug: String,
        @Query("page") page: Int,
        @Query("size") size: Int
    ): Response<PageResponse<ProductList>>


    /*************************** Supplements By Categories ***************************/


    //  List Categories
    @GET("api/v1/supplements/categories")
    suspend fun listCategories(): Response<List<CategoryDto>>

    // Get Category by Slug
    @GET("api/v1/supplements/categories/{slug}")
    suspend fun getCategoryBySlug(
        @Path("slug") slug: String
    ): Response<CategoryDto>

    //  Products by Category
    @GET("api/v1/supplements/categories/{slug}/products")
    suspend fun getProductsByCategory(
        @Path("slug") slug: String,
        @Query("page") page: Int,
        @Query("size") size: Int
    ): Response<PageResponse<ProductList>>

}
