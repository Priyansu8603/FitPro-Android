package com.example.fitpro.domain.mapper

import com.example.fitpro.data.local.entities.CategoryEntity
import com.example.fitpro.domain.models.Category

fun List<CategoryEntity>.toDomainTree(): List<Category> {
    val groupedByParent = groupBy { it.parentId }

    fun build(parentId: String?): List<Category> {
        return groupedByParent[parentId]
            ?.sortedWith(compareBy<CategoryEntity> { it.sortOrder }.thenBy { it.name })
            ?.map { entity ->
                Category(
                    id = entity.id,
                    name = entity.name,
                    slug = entity.slug,
                    description = entity.description,
                    imageUrl = entity.imageUrl,
                    iconUrl = entity.iconUrl,
                    parentId = entity.parentId,
                    level = entity.level,
                    path = entity.path,
                    productCount = entity.productCount,
                    sortOrder = entity.sortOrder,
                    children = build(entity.id)
                )
            }
            ?: emptyList()
    }

    return build(null)
}
