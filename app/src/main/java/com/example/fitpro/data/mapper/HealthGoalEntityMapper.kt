package com.example.fitpro.data.mapper

import com.example.fitpro.data.local.entities.HealthGoalEntity
import com.example.fitpro.data.network.dto.productDto.HealthGoalDto

fun HealthGoalDto.toEntity(): HealthGoalEntity =
    HealthGoalEntity(
        id = id,
        name = name,
        slug = slug,
        description = description.orEmpty(),
        iconUrl = iconUrl.orEmpty(),
        sortOrder = sortOrder ?: Int.MAX_VALUE,
        productCount = productCount ?: 0,
        syncedAt = System.currentTimeMillis()
    )

fun List<HealthGoalDto>.toEntityList(): List<HealthGoalEntity> =
    map { it.toEntity() }