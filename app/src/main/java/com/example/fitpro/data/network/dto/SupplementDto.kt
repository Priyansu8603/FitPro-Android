package com.example.fitpro.data.network.dto

import android.os.Build
import android.os.Parcelable
import androidx.annotation.RequiresApi
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.room.TypeConverter
import com.example.fitpro.data.network.dto.productDto.Brand
import com.example.fitpro.data.network.dto.productDto.TrustTier
import com.google.gson.Gson
import kotlinx.parcelize.Parcelize
import java.math.BigDecimal
import java.math.RoundingMode
import java.time.Instant
import java.time.LocalDate
import java.time.temporal.ChronoUnit

// ============================================================================
// ENUMS
// ============================================================================

enum class ProductForm {
    POWDER, CAPSULE, TABLET, GUMMY, LIQUID, SOFTGEL, BAR, EFFERVESCENT, LOZENGE, CHEWABLE
}

enum class DietaryTag {
    VEGAN, VEGETARIAN, GLUTEN_FREE, SUGAR_FREE, LACTOSE_FREE, SOY_FREE, ORGANIC, NON_GMO
}



enum class BadgeType {
    BESTSELLER, NEW_ARRIVAL, LIMITED_STOCK, DISCOUNT, VEGAN, ORGANIC
}

enum class CertificateType {
    FSSAI, GMP, ISO, COA, LAB_TEST, INFORMED_SPORT, HALAL, KOSHER, VEGAN, NSF, USP
}

enum class SizeUnit {
    KG, G, CAPSULES, TABLETS, SOFTGELS, ML, LOZENGES
}

enum class ImageType {
    FRONT, BACK, NUTRITION_LABEL, LIFESTYLE, INGREDIENT
}

// ============================================================================
// SUPPORTING DATA CLASSES
// ============================================================================

@Parcelize
data class Flavor(
    val id: String,
    val name: String,
    val colorHex: String? = null,
    val imageUrl: String? = null,
    val isAvailable: Boolean = true,
    val priceModifier: BigDecimal = BigDecimal.ZERO
) : Parcelable

@Parcelize
data class Size(
    val id: String,
    val value: BigDecimal,
    val unit: SizeUnit,
    val displayName: String,
    val price: BigDecimal,
    val mrp: BigDecimal,
    val isAvailable: Boolean = true,
    val isBestValue: Boolean = false
) : Parcelable {
    val discountPercent: BigDecimal
        get() = if (mrp > BigDecimal.ZERO && mrp > price) {
            ((mrp - price) * BigDecimal(100) / mrp).setScale(0, RoundingMode.HALF_UP)
        } else BigDecimal.ZERO
}

@Parcelize
data class ProductImage(
    val id: String,
    val url: String,
    val thumbnailUrl: String? = null,
    val imageType: ImageType = ImageType.FRONT,
    val altText: String? = null,
    val sortOrder: Int = 0
) : Parcelable

@Parcelize
data class NutrientValue(
    val name: String,
    val value: BigDecimal,
    val unit: String,
    val dailyValuePercent: Int? = null
) : Parcelable {
    fun toDisplayString(): String {
        val dvPart = dailyValuePercent?.let { " ($it% DV)" } ?: ""
        return "$name: $value$unit$dvPart"
    }
}

@Parcelize
data class NutritionInfo(
    val servingSize: String,
    val servingsPerContainer: Int = 0,
    val calories: NutrientValue? = null,
    val protein: NutrientValue? = null,
    val carbohydrates: NutrientValue? = null,
    val fat: NutrientValue? = null,
    val fiber: NutrientValue? = null,
    val sugar: NutrientValue? = null,
    val sodium: NutrientValue? = null,
    val additionalNutrients: List<NutrientValue> = emptyList()
) : Parcelable

@Parcelize
data class BatchInfo(
    val batchNumber: String,
    val manufacturingDate: LocalDate,
    val expiryDate: LocalDate,
    val supplier: String? = null
) : Parcelable {
    val shelfLifeMonths: Int
        @RequiresApi(Build.VERSION_CODES.O)
        get() = ChronoUnit.MONTHS.between(manufacturingDate, expiryDate).toInt()

    val remainingMonths: Int
        @RequiresApi(Build.VERSION_CODES.O)
        get() = ChronoUnit.MONTHS.between(LocalDate.now(), expiryDate).toInt().coerceAtLeast(0)

    val isExpiringSoon: Boolean
        @RequiresApi(Build.VERSION_CODES.O)
        get() = remainingMonths <= 3

    val isExpired: Boolean
        @RequiresApi(Build.VERSION_CODES.O)
        get() = LocalDate.now().isAfter(expiryDate)
}

@Parcelize
data class Certificate(
    val id: String,
    val type: CertificateType,
    val certificateNumber: String? = null,
    val issuingAuthority: String? = null,
    val issueDate: LocalDate? = null,
    val expiryDate: LocalDate? = null,
    val documentUrl: String? = null,
    val thumbnailUrl: String? = null,
    val isVerified: Boolean = false
) : Parcelable {
    val isValid: Boolean
        get() = expiryDate?.let { LocalDate.now().isBefore(it) } ?: true
}

@Parcelize
data class ProductBadge(
    val type: BadgeType,
    val text: String? = null,
    val backgroundColor: String? = null,
    val textColor: String? = null
) : Parcelable {
    companion object {
        fun bestseller() = ProductBadge(BadgeType.BESTSELLER, "Bestseller", "#FF6B35", "#FFFFFF")
        fun newArrival() = ProductBadge(BadgeType.NEW_ARRIVAL, "New", "#8B5CF6", "#FFFFFF")
        fun limitedStock() = ProductBadge(BadgeType.LIMITED_STOCK, "Low Stock", "#F59E0B", "#FFFFFF")
        fun discount(percent: Int) = ProductBadge(BadgeType.DISCOUNT, "$percent% OFF", "#EF4444", "#FFFFFF")
        fun vegan() = ProductBadge(BadgeType.VEGAN, "Vegan", "#22C55E", "#FFFFFF")
        fun organic() = ProductBadge(BadgeType.ORGANIC, "Organic", "#14B8A6", "#FFFFFF")
    }
}

// ============================================================================
// CATEGORY MODEL
// ============================================================================

@Parcelize
data class Category(
    val id: String,
    val name: String,
    val slug: String,
    val description: String? = null,
    val imageUrl: String? = null,
    val iconEmoji: String? = null,
    val parentId: String? = null,
    val level: Int = 0,
    val sortOrder: Int = 0,
    val productCount: Int = 0,
    val isActive: Boolean = true
) : Parcelable {
    val isParent: Boolean get() = parentId == null
    val hasProducts: Boolean get() = productCount > 0
}

// ============================================================================
// BRAND MODEL
// ============================================================================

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

// ============================================================================
// HEALTH GOAL MODEL
// ============================================================================

@Parcelize
data class
HealthGoal(
    val id: String,
    val name: String,
    val slug: String,
    val description: String? = null,
    val iconUrl: String? = null,
    val iconEmoji: String? = null,
    val sortOrder: Int = 0,
    val productCount: Int = 0,
    val isActive: Boolean = true
) : Parcelable

data class GoalUiModel(
    val title: String,
    val icon: ImageVector,
    val backgroundColor: Color
)


// ============================================================================
// MAIN SUPPLEMENT MODEL
// ============================================================================

@Parcelize
data class Supplement(
    val id: String,
    val sku: String,
    val name: String,
    val slug: String,
    val shortDescription: String? = null,
    val description: String? = null,
    val mrp: BigDecimal,
    val sellingPrice: BigDecimal,
    val categoryId: String,
    val brandId: String,
    val form: ProductForm,
    val flavors: List<Flavor> = emptyList(),
    val sizes: List<Size> = emptyList(),
    val selectedFlavorId: String? = null,
    val selectedSizeId: String? = null,
    val stockQuantity: Int = 0,
    val isInStock: Boolean = true,
    val lowStockThreshold: Int = 10,
    val imageUrl: String? = null,
    val images: List<ProductImage> = emptyList(),
    val dietaryTags: List<DietaryTag> = emptyList(),
    val healthGoals: List<String> = emptyList(),
    val nutritionInfo: NutritionInfo? = null,
    val servingSize: String? = null,
    val servingsPerContainer: Int? = null,
    val rating: Float? = null,
    val reviewCount: Int = 0,
    val isFeatured: Boolean = false,
    val isBestseller: Boolean = false,
    val isNew: Boolean = false,
    val badges: List<ProductBadge> = emptyList(),
    val batchInfo: BatchInfo? = null,
    val certificates: List<Certificate> = emptyList(),
    val trustTier: TrustTier? = null,
    val manufacturerName: String? = null,
    val countryOfOrigin: String? = null,
    val fssaiLicense: String? = null,
    val createdAt: Instant = Instant.now(),
    val updatedAt: Instant = Instant.now()
) : Parcelable {

    // Computed properties
    val discountPercent: BigDecimal
        get() = if (mrp > BigDecimal.ZERO && mrp > sellingPrice) {
            ((mrp - sellingPrice) * BigDecimal(100) / mrp).setScale(0, RoundingMode.HALF_UP)
        } else BigDecimal.ZERO

    val hasDiscount: Boolean get() = discountPercent > BigDecimal.ZERO

    val isLowStock: Boolean get() = isInStock && stockQuantity <= lowStockThreshold

    val isOutOfStock: Boolean get() = !isInStock || stockQuantity <= 0

    val primaryImage: String? get() = imageUrl ?: images.minByOrNull { it.sortOrder }?.url

    val selectedFlavor: Flavor? get() = selectedFlavorId?.let { id -> flavors.find { it.id == id } }

    val selectedSize: Size? get() = selectedSizeId?.let { id -> sizes.find { it.id == id } }

    val currentPrice: BigDecimal
        get() = selectedSize?.price ?: sellingPrice

    val currentMrp: BigDecimal
        get() = selectedSize?.mrp ?: mrp

    val hasFssaiCertificate: Boolean
        get() = certificates.any { it.type == CertificateType.FSSAI && it.isValid }

    val hasGmpCertificate: Boolean
        get() = certificates.any { it.type == CertificateType.GMP && it.isValid }

    val isVegan: Boolean get() = dietaryTags.contains(DietaryTag.VEGAN)

    val isVegetarian: Boolean get() = dietaryTags.contains(DietaryTag.VEGETARIAN) || isVegan

    val isGlutenFree: Boolean get() = dietaryTags.contains(DietaryTag.GLUTEN_FREE)

    val availableFlavors: List<Flavor> get() = flavors.filter { it.isAvailable }

    val availableSizes: List<Size> get() = sizes.filter { it.isAvailable }

    val allBadges: List<ProductBadge>
        get() = buildList {
            addAll(badges)
            if (isBestseller && badges.none { it.type == BadgeType.BESTSELLER }) {
                add(ProductBadge.bestseller())
            }
            if (isNew && badges.none { it.type == BadgeType.NEW_ARRIVAL }) {
                add(ProductBadge.newArrival())
            }
            if (isLowStock && badges.none { it.type == BadgeType.LIMITED_STOCK }) {
                add(ProductBadge.limitedStock())
            }
            if (hasDiscount && badges.none { it.type == BadgeType.DISCOUNT }) {
                add(ProductBadge.discount(discountPercent.toInt()))
            }
        }
}

// ============================================================================
// EXTENSION FUNCTIONS
// ============================================================================

fun Supplement.toDisplayPrice(): String {
    return "\u20B9${currentPrice.setScale(0, RoundingMode.HALF_UP)}"
}

fun Supplement.toDisplayMrp(): String {
    return "\u20B9${currentMrp.setScale(0, RoundingMode.HALF_UP)}"
}

fun Supplement.toStockStatus(): String {
    return when {
        isOutOfStock -> "Out of Stock"
        isLowStock -> "Only $stockQuantity left"
        else -> "In Stock"
    }
}

fun BatchInfo.toShelfLifeDisplay(): String {
    return when {
        isExpired -> "Expired"
        isExpiringSoon -> "Expiring soon ($remainingMonths months left)"
        else -> "$remainingMonths months shelf life"
    }
}

fun Size.toDisplayString(): String {
    return "$value ${unit.name.lowercase()}"
}

fun NutritionInfo.toSummaryString(): String {
    val parts = mutableListOf<String>()
    protein?.let { parts.add("${it.value}g protein") }
    carbohydrates?.let { parts.add("${it.value}g carbs") }
    fat?.let { parts.add("${it.value}g fat") }
    return parts.joinToString(" | ")
}

fun Certificate.toDisplayName(): String {
    return when (type) {
        CertificateType.FSSAI -> "FSSAI Certified"
        CertificateType.GMP -> "GMP Certified"
        CertificateType.ISO -> "ISO Certified"
        CertificateType.COA -> "Certificate of Analysis"
        CertificateType.LAB_TEST -> "Lab Tested"
        CertificateType.INFORMED_SPORT -> "Informed Sport"
        CertificateType.HALAL -> "Halal Certified"
        CertificateType.KOSHER -> "Kosher Certified"
        CertificateType.VEGAN -> "Vegan Certified"
        CertificateType.NSF -> "NSF Certified"
        CertificateType.USP -> "USP Verified"
    }
}

fun TrustTier.toDisplayName(): String {
    return when (this) {
        TrustTier.ULTRA_PREMIUM -> "Ultra Premium"
        TrustTier.PREMIUM -> "Premium"
        TrustTier.VALUE -> "Value"
    }
}

fun ProductForm.toDisplayName(): String {
    return when (this) {
        ProductForm.POWDER -> "Powder"
        ProductForm.CAPSULE -> "Capsules"
        ProductForm.TABLET -> "Tablets"
        ProductForm.GUMMY -> "Gummies"
        ProductForm.LIQUID -> "Liquid"
        ProductForm.SOFTGEL -> "Softgels"
        ProductForm.BAR -> "Bars"
        ProductForm.EFFERVESCENT -> "Effervescent"
        ProductForm.LOZENGE -> "Lozenges"
        ProductForm.CHEWABLE -> "Chewables"
    }
}

fun DietaryTag.toDisplayName(): String {
    return when (this) {
        DietaryTag.VEGAN -> "Vegan"
        DietaryTag.VEGETARIAN -> "Vegetarian"
        DietaryTag.GLUTEN_FREE -> "Gluten Free"
        DietaryTag.SUGAR_FREE -> "Sugar Free"
        DietaryTag.LACTOSE_FREE -> "Lactose Free"
        DietaryTag.SOY_FREE -> "Soy Free"
        DietaryTag.ORGANIC -> "Organic"
        DietaryTag.NON_GMO -> "Non-GMO"
    }
}

// ============================================================================
// API RESPONSE WRAPPERS
// ============================================================================

@Parcelize
data class SupplementListResponse(
    val success: Boolean,
    val data: List<Supplement>? = null,
    val message: String = "",
    val traceId: String = ""
) : Parcelable

@Parcelize
data class SupplementDetailResponse(
    val success: Boolean,
    val data: Supplement? = null,
    val message: String = "",
    val traceId: String = ""
) : Parcelable

@Parcelize
data class CategoryListResponse(
    val success: Boolean,
    val data: List<Category>? = null,
    val message: String = "",
    val traceId: String = ""
) : Parcelable

@Parcelize
data class BrandListResponse(
    val success: Boolean,
    val data: List<Brand>? = null,
    val message: String = "",
    val traceId: String = ""
) : Parcelable

@Parcelize
data class HealthGoalListResponse(
    val success: Boolean,
    val data: List<HealthGoal>? = null,
    val message: String = "",
    val traceId: String = ""
) : Parcelable

// ============================================================================
// ROOM TYPE CONVERTERS
// ============================================================================

class SupplementTypeConverters {
    private val gson = Gson()

    // BigDecimal converters
    @TypeConverter
    fun fromBigDecimal(value: BigDecimal?): String? = value?.toString()

    @TypeConverter
    fun toBigDecimal(value: String?): BigDecimal? = value?.let { BigDecimal(it) }

    // Instant converters
    @TypeConverter
    fun fromInstant(value: Instant?): Long? = value?.toEpochMilli()

    @TypeConverter
    fun toInstant(value: Long?): Instant? = value?.let { Instant.ofEpochMilli(it) }

    // LocalDate converters
    @TypeConverter
    fun fromLocalDate(value: LocalDate?): String? = value?.toString()

    @TypeConverter
    fun toLocalDate(value: String?): LocalDate? = value?.let { LocalDate.parse(it) }

    // ProductForm converter
    @TypeConverter
    fun fromProductForm(value: ProductForm?): String? = value?.name

    @TypeConverter
    fun toProductForm(value: String?): ProductForm? = value?.let { ProductForm.valueOf(it) }

    // TrustTier converter
    @TypeConverter
    fun fromTrustTier(value: TrustTier?): String? = value?.name

    @TypeConverter
    fun toTrustTier(value: String?): TrustTier? = value?.let { TrustTier.valueOf(it) }

    // List<Flavor> converters
    @TypeConverter
    fun fromFlavorList(value: List<Flavor>?): String? = gson.toJson(value)

    @TypeConverter
    fun toFlavorList(value: String?): List<Flavor>? {
        if (value == null) return null
        val type = object : com.google.gson.reflect.TypeToken<List<Flavor>>() {}.type
        return gson.fromJson(value, type)
    }

    // List<Size> converters
    @TypeConverter
    fun fromSizeList(value: List<Size>?): String? = gson.toJson(value)

    @TypeConverter
    fun toSizeList(value: String?): List<Size>? {
        if (value == null) return null
        val type = object : com.google.gson.reflect.TypeToken<List<Size>>() {}.type
        return gson.fromJson(value, type)
    }

    // List<ProductImage> converters
    @TypeConverter
    fun fromProductImageList(value: List<ProductImage>?): String? = gson.toJson(value)

    @TypeConverter
    fun toProductImageList(value: String?): List<ProductImage>? {
        if (value == null) return null
        val type = object : com.google.gson.reflect.TypeToken<List<ProductImage>>() {}.type
        return gson.fromJson(value, type)
    }

    // List<DietaryTag> converters
    @TypeConverter
    fun fromDietaryTagList(value: List<DietaryTag>?): String? = gson.toJson(value?.map { it.name })

    @TypeConverter
    fun toDietaryTagList(value: String?): List<DietaryTag>? {
        if (value == null) return null
        val type = object : com.google.gson.reflect.TypeToken<List<String>>() {}.type
        val names: List<String> = gson.fromJson(value, type)
        return names.map { DietaryTag.valueOf(it) }
    }

    // List<String> converters (for healthGoals)
    @TypeConverter
    fun fromStringList(value: List<String>?): String? = gson.toJson(value)

    @TypeConverter
    fun toStringList(value: String?): List<String>? {
        if (value == null) return null
        val type = object : com.google.gson.reflect.TypeToken<List<String>>() {}.type
        return gson.fromJson(value, type)
    }

    // NutritionInfo converter
    @TypeConverter
    fun fromNutritionInfo(value: NutritionInfo?): String? = gson.toJson(value)

    @TypeConverter
    fun toNutritionInfo(value: String?): NutritionInfo? {
        if (value == null) return null
        return gson.fromJson(value, NutritionInfo::class.java)
    }

    // List<ProductBadge> converters
    @TypeConverter
    fun fromProductBadgeList(value: List<ProductBadge>?): String? = gson.toJson(value)

    @TypeConverter
    fun toProductBadgeList(value: String?): List<ProductBadge>? {
        if (value == null) return null
        val type = object : com.google.gson.reflect.TypeToken<List<ProductBadge>>() {}.type
        return gson.fromJson(value, type)
    }

    // BatchInfo converter
    @TypeConverter
    fun fromBatchInfo(value: BatchInfo?): String? = gson.toJson(value)

    @TypeConverter
    fun toBatchInfo(value: String?): BatchInfo? {
        if (value == null) return null
        return gson.fromJson(value, BatchInfo::class.java)
    }

    // List<Certificate> converters
    @TypeConverter
    fun fromCertificateList(value: List<Certificate>?): String? = gson.toJson(value)

    @TypeConverter
    fun toCertificateList(value: String?): List<Certificate>? {
        if (value == null) return null
        val type = object : com.google.gson.reflect.TypeToken<List<Certificate>>() {}.type
        return gson.fromJson(value, type)
    }

    // SizeUnit converter
    @TypeConverter
    fun fromSizeUnit(value: SizeUnit?): String? = value?.name

    @TypeConverter
    fun toSizeUnit(value: String?): SizeUnit? = value?.let { SizeUnit.valueOf(it) }

    // ImageType converter
    @TypeConverter
    fun fromImageType(value: ImageType?): String? = value?.name

    @TypeConverter
    fun toImageType(value: String?): ImageType? = value?.let { ImageType.valueOf(it) }

    // CertificateType converter
    @TypeConverter
    fun fromCertificateType(value: CertificateType?): String? = value?.name

    @TypeConverter
    fun toCertificateType(value: String?): CertificateType? = value?.let { CertificateType.valueOf(it) }

    // BadgeType converter
    @TypeConverter
    fun fromBadgeType(value: BadgeType?): String? = value?.name

    @TypeConverter
    fun toBadgeType(value: String?): BadgeType? = value?.let { BadgeType.valueOf(it) }

    // List<NutrientValue> converters
    @TypeConverter
    fun fromNutrientValueList(value: List<NutrientValue>?): String? = gson.toJson(value)

    @TypeConverter
    fun toNutrientValueList(value: String?): List<NutrientValue>? {
        if (value == null) return null
        val type = object : com.google.gson.reflect.TypeToken<List<NutrientValue>>() {}.type
        return gson.fromJson(value, type)
    }
}
