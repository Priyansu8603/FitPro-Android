package com.example.fitpro.data.mapper

import com.example.fitpro.data.local.entities.ProductDetailEntity
import com.example.fitpro.data.network.dto.productDto.ProductForm
import com.example.fitpro.data.network.dto.productDto.ProductDetail
import com.example.fitpro.data.network.dto.productDto.ProductList
import com.google.gson.Gson

fun ProductDetail.toEntity(): ProductDetailEntity {
    val gson = Gson()

    return ProductDetailEntity(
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
        categoryId = category?.id,
        brandId = brand?.id,
        manufacturerName = manufacturerName,
        manufacturerAddress = manufacturerAddress,
        marketerName = marketerName,
        countryOfOrigin = countryOfOrigin,
        fssaiLicense = fssaiLicense,
        form = form as ProductForm?,
        flavor = flavor,
        size = size,
        sizeUnit = sizeUnit,
        sizeValue = sizeValue,
        servingSize = servingSize,
        servingsPerContainer = servingsPerContainer,
        ingredients = ingredients,
        nutritionInfo = gson.toJson(nutritionInfo),
        directions = directions,
        warnings = warnings,
        dietaryTags = gson.toJson(dietaryTags),
        certifications = gson.toJson(certifications),
        healthGoals = gson.toJson(healthGoals?.map { it.id }),
        isInStock = isInStock,
        stockQuantity = stockQuantity,
        isLowStock = isLowStock,
        avgRating = avgRating,
        reviewCount = reviewCount,
        images = gson.toJson(images),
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




fun ProductList.toEntity(): ProductDetailEntity {

    return ProductDetailEntity(
        id = id,
        sku = sku,
        name = name,
        slug = slug,
        description = null,
        shortDescription = shortDescription,
        mrp = mrp?.toBigDecimalOrNull(),
        sellingPrice = sellingPrice?.toBigDecimalOrNull(),
        discountPercent = discountPercent,
        gstPercent = null,

        categoryId = null,
        brandId = null,

        manufacturerName = null,
        manufacturerAddress = null,
        marketerName = null,
        countryOfOrigin = null,
        fssaiLicense = null,

        form = null,
        flavor = null,
        size = null,
        sizeUnit = null,
        sizeValue = null,
        servingSize = null,
        servingsPerContainer = null,

        ingredients = null,
        nutritionInfo = null,
        directions = null,
        warnings = null,

        dietaryTags = null,
        certifications = null,
        healthGoals = null,

        isInStock = isInStock,
        stockQuantity = null,
        isLowStock = null,

        avgRating = avgRating?.toFloatOrNull(),
        reviewCount = reviewCount,

        images = primaryImage?.let { "[\"$it\"]" } as String,

        estimatedDeliveryDays = null,
        weightGrams = null,

        status = null,

        isFeatured = isFeatured,
        isBestseller = isBestseller,
        isNew = isNew,
        isHero = false,

        syncedAt = System.currentTimeMillis(),

        publishedAt = null,
        createdAt = null
    )
}

