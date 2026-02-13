package com.example.fitpro.data.mapper

import com.example.fitpro.data.local.entities.CategoryEntity
import com.example.fitpro.data.network.dto.productDto.CategoryDto

fun CategoryDto.toEntityList(
    parentIdOverride: String? = parentId
): List<CategoryEntity> {

    val current = CategoryEntity(
        id = id,
        name = name,
        slug = slug,
        description = description.orEmpty(),
        imageUrl = imageUrl.orEmpty(),
        iconUrl = iconUrl.orEmpty(),
        parentId = parentIdOverride,
        level = level,
        path = path,
        productCount = productCount,
        sortOrder = sortOrder
    )

    val childrenEntities = children
        ?.flatMap { it.toEntityList(id) }
        ?: emptyList()

    return listOf(current) + childrenEntities
}
