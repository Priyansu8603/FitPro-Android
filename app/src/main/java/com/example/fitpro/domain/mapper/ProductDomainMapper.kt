package com.example.fitpro.domain.mapper

import com.example.fitpro.data.local.entities.ProductDetailEntity
import com.example.fitpro.domain.models.ProductDetailModel
import com.example.fitpro.domain.models.ProductListModel
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

fun ProductDetailEntity.toDomain(): ProductDetailModel {
    val gson = Gson()

    return ProductDetailModel(
        id = id,
        sku = sku,
        name = name,
        slug = slug,
        description = description,
        shortDescription = shortDescription,
        mrp = mrp,
        sellingPrice = sellingPrice,
        discountPercent = discountPercent,
        gstPercent = gstPercent,
        categoryId = categoryId,
        brandId = brandId,
        manufacturerName = manufacturerName,
        manufacturerAddress = manufacturerAddress,
        marketerName = marketerName,
        countryOfOrigin = countryOfOrigin,
        fssaiLicense = fssaiLicense,
        form = form,
        flavor = flavor,
        size = size,
        sizeUnit = sizeUnit,
        sizeValue = sizeValue,
        servingSize = servingSize,
        servingsPerContainer = servingsPerContainer,
        ingredients = ingredients,
        nutritionInfo = gson.fromJson(nutritionInfo, object : TypeToken<Map<String, Any>>() {}.type),
        directions = directions,
        warnings = warnings,
        dietaryTags = gson.fromJson(dietaryTags, Array<String>::class.java)?.toList(),
        certifications = gson.fromJson(certifications, Array<String>::class.java)?.toList(),
        healthGoalIds = gson.fromJson(healthGoals, Array<String>::class.java)?.toList(),
        isInStock = isInStock,
        stockQuantity = stockQuantity,
        isLowStock = isLowStock,
        avgRating = avgRating,
        reviewCount = reviewCount,
        images = gson.fromJson(images, Array<String>::class.java)?.toList() ?: emptyList(),
        estimatedDeliveryDays = estimatedDeliveryDays,
        weightGrams = weightGrams,
        status = status,
        isFeatured = isFeatured,
        isBestseller = isBestseller,
        isNew = isNew,
        isHero = isHero,
        publishedAt = publishedAt,
        createdAt = createdAt
    )
}




fun ProductDetailEntity.toListModel(): ProductListModel {
    return ProductListModel(
        id = id,
        sku = sku,
        name = name,
        slug = slug,
        shortDescription = shortDescription?:"Product description not available",
        mrp = mrp?.toDouble() ?: 0.0,
        sellingPrice = sellingPrice?.toDouble() ?: 0.0,
        discountPercent = discountPercent?.toDouble() ?: 0.0,
        primaryImage = images?.let {
            Gson().fromJson(it, Array<String>::class.java)?.firstOrNull()
        },
        brandName = null,
        brandSlug = null,
        categoryName = null,
        categorySlug = null,
        avgRating = avgRating?.toDouble() ?: 0.0,
        reviewCount = reviewCount ?: 0,
        isInStock = isInStock?:false,
        isFeatured = isFeatured?:false,
        isBestseller = isBestseller?:false,
        isNew = isNew?:false
    )
}

fun List<ProductDetailEntity>.toListModelList(): List<ProductListModel> =
    map { it.toListModel() }