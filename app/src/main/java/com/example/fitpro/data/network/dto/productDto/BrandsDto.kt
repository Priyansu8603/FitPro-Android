package com.example.fitpro.data.network.dto.productDto

import android.os.Parcelable
import kotlinx.parcelize.Parcelize


@Parcelize
data class Brand(
    val id: String,
    val name: String,
    val slug: String,
    val logoUrl: String? = null,
    val bannerUrl: String? = null,
    val description: String? = null,
    val website: String? = null,
    val trustTier: TrustTier? = TrustTier.PREMIUM,
    val whyWeCarry: String? = null,
    val idealFor: String? = null,
    val qualityTradeoffs: String? = null,
    val isVerified: Boolean = false,
    val isFeatured: Boolean = false,
    val productCount: Int = 0,
    val countryOfOrigin: String? = null
) : Parcelable {
    val isUltraPremium: Boolean get() = trustTier == TrustTier.ULTRA_PREMIUM
    val isPremium: Boolean get() = trustTier == TrustTier.PREMIUM || trustTier == TrustTier.ULTRA_PREMIUM
}

enum class TrustTier {
    ULTRA_PREMIUM, PREMIUM, VALUE
}