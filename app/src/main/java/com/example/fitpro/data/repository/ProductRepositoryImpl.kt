package com.example.fitpro.data.repository

import com.example.fitpro.data.local.dao.ProductDao
import com.example.fitpro.data.mapper.toEntity
import com.example.fitpro.data.network.NetworkResult
import com.example.fitpro.data.network.SupplementsApiService
import com.example.fitpro.data.network.safeApiCall
import com.example.fitpro.domain.mapper.toDomain
import com.example.fitpro.domain.mapper.toListModel
import com.example.fitpro.domain.models.ProductDetailModel
import com.example.fitpro.domain.models.ProductListModel
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ProductRepositoryImpl @Inject constructor(
    private val supplementApi : SupplementsApiService,
    private val productDao : ProductDao
): ProductRepository {

    private val dispatcher: CoroutineDispatcher = Dispatchers.IO

    private fun isStale(lastSync: Long): Boolean {
        val ONE_HOUR = 60 * 60 * 1000
        return System.currentTimeMillis() - lastSync > ONE_HOUR
    }

    override suspend fun getBestSellerProducts(): Flow<NetworkResult<List<ProductListModel>>> = flow {

        emit(NetworkResult.Loading)

        delay(6000)


        val cached = productDao.getBestSeller()

        if (cached.isNotEmpty() && !isStale(cached.first().syncedAt)) {

            emit(
                NetworkResult.Success(
                    responseCode = 200,
                    data = cached.map { it.toListModel() }
                )
            )
            return@flow
        }

        when (val result = safeApiCall {
            supplementApi.getBestsellers(limit = 20)
        }) {

            is NetworkResult.Success -> {

                val entities = result.data.map { dto ->
                    dto.toEntity().copy(
                        isBestseller = true,
                        syncedAt = System.currentTimeMillis()
                    )
                }

                productDao.insertAll(entities)

                emit(
                    NetworkResult.Success(
                        responseCode = result.responseCode,
                        data = entities.map { it.toListModel() }
                    )
                )
            }

            is NetworkResult.Error -> emit(result)
            NetworkResult.Loading -> {}
        }

    }.flowOn(Dispatchers.IO)

    override suspend fun getFeaturedProducts(): Flow<NetworkResult<List<ProductListModel>>> = flow {

        emit(NetworkResult.Loading)
        delay(6000)


        val cached = productDao.getFeatured()

        if (cached.isNotEmpty() && !isStale(cached.first().syncedAt)) {

            emit(
                NetworkResult.Success(
                    responseCode = 200,
                    data = cached.map { it.toListModel() }
                )
            )
            return@flow
        }

        when (val result = safeApiCall {
            supplementApi.getFeaturedProducts(limit = 20)
        }) {

            is NetworkResult.Success -> {

                val entities = result.data.map { dto ->
                    dto.toEntity().copy(
                        isFeatured = true,
                        syncedAt = System.currentTimeMillis()
                    )
                }

                productDao.insertAll(entities)

                emit(
                    NetworkResult.Success(
                        responseCode = result.responseCode,
                        data = entities.map { it.toListModel() }
                    )
                )
            }

            is NetworkResult.Error -> emit(result)
            NetworkResult.Loading -> {}
        }

    }.flowOn(Dispatchers.IO)


    override suspend fun getProducts(): Flow<NetworkResult<List<ProductListModel>>> = flow {

        emit(NetworkResult.Loading)

        val cached = productDao.getAll()

        if (cached.isNotEmpty() && !isStale(cached.first().syncedAt)) {

            emit(
                NetworkResult.Success(
                    responseCode = 200,
                    data = cached.map { it.toListModel() }
                )
            )
            return@flow
        }

        when (val result = safeApiCall {
            supplementApi.listSupplements(page = 0, size = 20)
        }) {

            is NetworkResult.Success -> {

                val entities = result.data.content.map { dto ->
                    dto.toEntity().copy(
                        syncedAt = System.currentTimeMillis()
                    )
                }

                productDao.clearAll()
                productDao.insertAll(entities)

                emit(
                    NetworkResult.Success(
                        responseCode = result.responseCode,
                        data = entities.map { it.toListModel() }
                    )
                )
            }

            is NetworkResult.Error -> emit(result)
            NetworkResult.Loading -> {}
        }

    }.flowOn(Dispatchers.IO)

    override suspend fun getProductDetailById(productId: String):
            Flow<NetworkResult<ProductDetailModel>> = flow {

        emit(NetworkResult.Loading)

        val cached = productDao.getById(productId)

        if (cached != null && !isStale(cached.syncedAt)) {
            emit(NetworkResult.Success(200, cached.toDomain()))
            return@flow
        }

        when (val result = safeApiCall {
            supplementApi.getProductBySlug(productId)
        }) {

            is NetworkResult.Success -> {

                val entity = result.data.toEntity().copy(
                    syncedAt = System.currentTimeMillis()
                )

                productDao.insert(entity)
                emit(NetworkResult.Success(result.responseCode, entity.toDomain()))
            }

            is NetworkResult.Error -> emit(result)
            NetworkResult.Loading -> {}
        }

    }.flowOn(Dispatchers.IO)

    override suspend fun searchProducts(query: String):
            Flow<NetworkResult<List<ProductListModel>>> = flow {

        emit(NetworkResult.Loading)

        val cached = productDao.search(query)

        if (cached.isNotEmpty() && !isStale(cached.first().syncedAt)) {
            emit(NetworkResult.Success(200, cached.map { it.toListModel() }))
            return@flow
        }

        when (val result = safeApiCall {
            supplementApi.fullTextSearch(
                query = query,
                page = 0,
                size = 20,
                sort = "name,asc"
            )
        }) {

            is NetworkResult.Success -> {

                val entities = result.data.map { dto ->
                    dto.toEntity().copy(
                        syncedAt = System.currentTimeMillis()
                    )
                }

                productDao.insertAll(entities)

                emit(
                    NetworkResult.Success(
                        result.responseCode,
                        entities.map { it.toListModel() }
                    )
                )
            }

            is NetworkResult.Error -> emit(result)
            NetworkResult.Loading -> {}
        }

    }.flowOn(Dispatchers.IO)

    override suspend fun getRecommendedProducts():
            Flow<NetworkResult<List<ProductListModel>>> = flow {

        emit(NetworkResult.Loading)

        val cached = productDao.getRecommended()

        if (cached.isNotEmpty() && !isStale(cached.first().syncedAt)) {
            emit(
                NetworkResult.Success(
                    responseCode = 200,
                    data = cached.map { it.toListModel() }
                )
            )
            return@flow
        }

        when (val result = safeApiCall {
            supplementApi.getRecommended()
        }) {

            is NetworkResult.Success -> {

                val entities = result.data.map {
                    it.toEntity().copy(
                        isHero = true,
                        syncedAt = System.currentTimeMillis()
                    )
                }

                productDao.insertAll(entities)

                emit(
                    NetworkResult.Success(
                        responseCode = result.responseCode,
                        data = entities.map { it.toListModel() }
                    )
                )
            }

            is NetworkResult.Error -> emit(result)
            NetworkResult.Loading -> {}
        }

    }.flowOn(Dispatchers.IO)
}