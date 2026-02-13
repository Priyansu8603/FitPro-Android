package com.example.fitpro.domain.mapper

import com.example.fitpro.data.network.dto.productDto.ProductList
import com.example.fitpro.domain.models.ProductListModel


private fun String?.toSafeDouble(): Double =
    this?.toDoubleOrNull() ?: 0.0

fun ProductList.toDomain(): ProductListModel =
    ProductListModel(
        id = id,
        sku = sku,
        name = name,
        slug = slug,
        shortDescription = shortDescription.orEmpty(),
        mrp = mrp.toSafeDouble(),
        sellingPrice = sellingPrice.toSafeDouble(),
        discountPercent = discountPercent?.toDouble()?: 0.0,
        primaryImage = primaryImage,
        brandName = brandName,
        brandSlug = brandSlug,
        categoryName = categoryName,
        categorySlug = categorySlug,
        avgRating = avgRating.toSafeDouble(),
        reviewCount = reviewCount ?: 0,
        isInStock = isInStock ?: false,
        isFeatured = isFeatured ?: false,
        isBestseller = isBestseller ?: false,
        isNew = isNew ?: false
    )

fun List<ProductList>.toDomainList(): List<ProductListModel> =
    map { it.toDomain() }