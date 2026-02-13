package com.example.fitpro.domain.mapper

import com.example.fitpro.data.local.entities.HealthGoalEntity
import com.example.fitpro.domain.models.HealthGoal

fun HealthGoalEntity.toDomain(): HealthGoal =
    HealthGoal(
        id = id,
        name = name,
        slug = slug,
        description = description,
        iconUrl = iconUrl,
        sortOrder = sortOrder,
        productCount = productCount,
    )

fun List<HealthGoalEntity>.toDomainList(): List<HealthGoal> =
    map { it.toDomain() }