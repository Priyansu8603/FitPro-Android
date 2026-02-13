package com.example.fitpro.data.repository

import com.example.fitpro.data.local.dao.CategoryDao
import com.example.fitpro.data.mapper.toEntityList
import com.example.fitpro.domain.mapper.toDomainTree
import com.example.fitpro.data.network.NetworkResult
import com.example.fitpro.data.network.SupplementsApiService
import com.example.fitpro.data.network.safeApiCall
import com.example.fitpro.data.network.safeApiFlow
import com.example.fitpro.domain.mapper.toDomainList
import com.example.fitpro.domain.models.Category
import com.example.fitpro.domain.models.ProductListModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class CategoryRepositoryImpl @Inject constructor(
    private val supplementApi: SupplementsApiService,
    private val categoryDao: CategoryDao
) : CategoryRepository {

    // =================================================
    // Get all categories (DB-first)
    // =================================================
    override suspend fun getAllCategories(): Flow<NetworkResult<List<Category>>> = flow {

        emit(NetworkResult.Loading)

        // ---------- DB FIRST ----------
        val cached = categoryDao.getAll()
        if (cached.isNotEmpty()) {
            emit(
                NetworkResult.Success(
                    responseCode = 200,
                    data = cached.toDomainTree()
                )
            )
            return@flow
        }

        // ---------- NETWORK ----------
        when (val result = safeApiCall { supplementApi.listCategories() }) {

            is NetworkResult.Success -> {

                val dtoList = result.data

                if (dtoList.isEmpty()) {
                    emit(
                        NetworkResult.Error(
                            responseCode = result.responseCode,
                            message = "Empty categories response"
                        )
                    )
                    return@flow
                }

                val entities = dtoList.flatMap { it.toEntityList() }

                categoryDao.deleteAll()
                categoryDao.insertAll(entities)

                emit(
                    NetworkResult.Success(
                        responseCode = result.responseCode,
                        data = entities.toDomainTree()
                    )
                )
            }

            is NetworkResult.Error -> emit(result)

            NetworkResult.Loading -> {}
        }

    }.flowOn(Dispatchers.IO)


    // =================================================
    // Get category subtree by slug (DB-only)
    // =================================================
    override suspend fun getCategoriesBySlug(
        categorySlug: String
    ): Flow<NetworkResult<List<Category>>> = flow {

        emit(NetworkResult.Loading)

        val all = categoryDao.getAll()

        if (all.isEmpty()) {
            emit(
                NetworkResult.Error(
                    responseCode = 404,
                    message = "Categories not cached"
                )
            )
            return@flow
        }

        val root = all.firstOrNull { it.slug == categorySlug }
            ?: run {
                emit(
                    NetworkResult.Error(
                        responseCode = 404,
                        message = "Category not found"
                    )
                )
                return@flow
            }

        val subtree = all.filter {
            it.id == root.id || it.parentId == root.id
        }

        emit(
            NetworkResult.Success(
                responseCode = 200,
                data = subtree.toDomainTree()
            )
        )

    }.flowOn(Dispatchers.IO)


    // Products by category (paginated, network-only)

    override suspend fun getProductsByCategory(
        categorySlug: String,
        page: Int,
        size: Int
    ): Flow<NetworkResult<List<ProductListModel>>> {

        return safeApiFlow {
            supplementApi.getProductsByCategory(
                slug = categorySlug,
                page = page,
                size = size
            )
        }.map { result ->

            when (result) {

                is NetworkResult.Success -> {
                    NetworkResult.Success(
                        responseCode = result.responseCode,
                        data = result.data.content.toDomainList()
                    )
                }

                is NetworkResult.Error -> result

                NetworkResult.Loading -> NetworkResult.Loading
            }
        }
    }
}
