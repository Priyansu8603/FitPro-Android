package com.example.fitpro.data.repository

import com.example.fitpro.data.local.dao.HealthGoalDao
import com.example.fitpro.data.mapper.toEntityList
import com.example.fitpro.data.network.NetworkResult
import com.example.fitpro.data.network.SupplementsApiService
import com.example.fitpro.data.network.safeApiCall
import com.example.fitpro.data.network.safeApiFlow
import com.example.fitpro.domain.mapper.toDomainList
import com.example.fitpro.domain.models.HealthGoal
import com.example.fitpro.domain.models.ProductListModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class HealthGoalRepositoryImpl @Inject constructor(
    private val supplementApi: SupplementsApiService,
    private val healthGoalDao: HealthGoalDao
) : HealthGoalRepository {

    /**
     * DB First Strategy
     */
    override suspend fun getHealthGoals(): Flow<NetworkResult<List<HealthGoal>>> = flow {

        emit(NetworkResult.Loading)

        delay(6000)


        val localData = healthGoalDao.getAll()

        if (localData.isNotEmpty()) {
            emit(
                NetworkResult.Success(
                    responseCode = 200,
                    data = localData.toDomainList()
                )
            )
            return@flow
        }

        val result = safeApiCall {
            supplementApi.listHealthGoals()
        }

        when (result) {

            is NetworkResult.Success -> {

                val dtoList = result.data

                val entities = dtoList.toEntityList()

                healthGoalDao.deleteAll()
                healthGoalDao.insertAll(entities)

                emit(
                    NetworkResult.Success(
                        responseCode = result.responseCode,
                        data = entities.toDomainList()
                    )
                )
            }

            is NetworkResult.Error -> {
                emit(result)
            }

            NetworkResult.Loading -> {
                // Will never come here, safeApiCall doesn't emit Loading
            }
        }

    }.flowOn(Dispatchers.IO)
    /**
     * Products by Health Goal ID
     */
    override suspend fun getProductByHealthGoalId(
        healthGoalId: String
    ): Flow<NetworkResult<List<ProductListModel>>> {

        return safeApiFlow {
            supplementApi.getProductsByHealthGoalId(
                goalId = healthGoalId,
                page = 0,
                size = 20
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

    /**
     * Products by Health Goal Slug
     */
    override suspend fun getProductByHealthGoalSlug(
        healthGoalSlug: String
    ): Flow<NetworkResult<List<ProductListModel>>> {

        return safeApiFlow {
            supplementApi.getProductsByHealthGoalSlug(
                slug = healthGoalSlug,
                page = 0,
                size = 20
            )
        }.map { result ->

            when (result) {

                is NetworkResult.Success -> {

                    val pageResponse = result.data
                    val products = pageResponse.content

                    NetworkResult.Success(
                        responseCode = result.responseCode,
                        data = products.toDomainList()
                    )
                }

                is NetworkResult.Error -> result

                NetworkResult.Loading -> NetworkResult.Loading
            }
        }
    }
}