package com.example.fitpro.data.mock

import com.example.fitpro.data.network.dto.*
import com.example.fitpro.data.network.dto.productDto.Brand
import kotlinx.coroutines.delay
import java.math.BigDecimal
import kotlin.collections.filter
import kotlin.collections.flatMap
import kotlin.collections.mapNotNull
import kotlin.collections.take

/**
 * Mock data provider with filtering, pagination, sorting, and search support.
 * Enable via BuildConfig.USE_MOCK_DATA
 */
object MockDataProvider {

    // ==========================================================================
    // PRODUCTS
    // ==========================================================================

    /**
     * Get paginated list of products with filters
     */
    fun getProducts(
        categorySlug: String? = null,
        brandSlug: String? = null,
        goalSlug: String? = null,
        minPrice: BigDecimal? = null,
        maxPrice: BigDecimal? = null,
        minRating: Float? = null,
        dietaryTags: List<DietaryTag>? = null,
        inStockOnly: Boolean = false,
        sortBy: ProductSortOption = ProductSortOption.RELEVANCE,
        page: Int = 0,
        size: Int = 20
    ): PaginatedResponse<Supplement> {
        var filtered = MockSupplements.allProducts

        // Filter by category
        categorySlug?.let { slug ->
            val category = MockCategories.getBySlug(slug)
            filtered = if (category != null) {
                if (category.level == 0) {
                    // Parent category - include products from subcategories
                    val subcategoryIds = MockCategories.getSubcategories(category.id).map { it.id }
                    filtered.filter { it.categoryId == category.id || it.categoryId in subcategoryIds }
                } else {
                    filtered.filter { it.categoryId == category.id }
                }
            } else {
                filtered
            }
        }

        // Filter by brand
        brandSlug?.let { slug ->
            val brand = MockBrands.getBySlug(slug)
            filtered = if (brand != null) {
                filtered.filter { it.brandId == brand.id }
            } else {
                filtered
            }
        }

        // Filter by health goal
        goalSlug?.let { slug ->
            val goal = MockHealthGoals.getBySlug(slug)
            filtered = if (goal != null) {
                filtered.filter { it.healthGoals.contains(goal.id) }
            } else {
                filtered
            }
        }

        // Filter by price range
        minPrice?.let { min -> filtered = filtered.filter { it.sellingPrice >= min } }
        maxPrice?.let { max -> filtered = filtered.filter { it.sellingPrice <= max } }

        // Filter by rating
        minRating?.let { min -> filtered = filtered.filter { (it.rating ?: 0f) >= min } }

        // Filter by dietary tags
        dietaryTags?.let { tags ->
            if (tags.isNotEmpty()) {
                filtered = filtered.filter { product ->
                    tags.all { tag -> product.dietaryTags.contains(tag) }
                }
            }
        }

        // Filter in-stock only
        if (inStockOnly) {
            filtered = filtered.filter { it.isInStock }
        }

        // Sort
        filtered = when (sortBy) {
            ProductSortOption.PRICE_LOW_HIGH -> filtered.sortedBy { it.sellingPrice }
            ProductSortOption.PRICE_HIGH_LOW -> filtered.sortedByDescending { it.sellingPrice }
            ProductSortOption.RATING -> filtered.sortedByDescending { it.rating ?: 0f }
            ProductSortOption.NEWEST -> filtered.sortedByDescending { it.createdAt }
            ProductSortOption.BESTSELLER -> filtered.sortedByDescending { it.isBestseller }
            ProductSortOption.DISCOUNT -> filtered.sortedByDescending { it.discountPercent }
            ProductSortOption.RELEVANCE -> filtered // Keep default order
        }

        // Paginate
        val totalItems = filtered.size
        val totalPages = if (totalItems == 0) 0 else (totalItems + size - 1) / size
        val start = page * size
        val end = minOf(start + size, totalItems)
        val pageItems = if (start < totalItems) filtered.subList(start, end) else emptyList()

        return PaginatedResponse(
            content = pageItems,
            page = page,
            size = size,
            totalElements = totalItems,
            totalPages = totalPages,
            isFirst = page == 0,
            isLast = page >= totalPages - 1
        )
    }

    /**
     * Get product by slug
     */
    fun getProductBySlug(slug: String): Supplement? =
        MockSupplements.getBySlug(slug)

    /**
     * Get product by ID
     */
    fun getProductById(id: String): Supplement? =
        MockSupplements.getById(id)

    /**
     * Search products by query
     */
    fun searchProducts(query: String, limit: Int = 20): List<Supplement> {
        val lowerQuery = query.lowercase().trim()
        if (lowerQuery.isEmpty()) return emptyList()

        return MockSupplements.allProducts
            .filter { product ->
                product.name.lowercase().contains(lowerQuery) ||
                        product.shortDescription?.lowercase()?.contains(lowerQuery) == true ||
                        MockBrands.getById(product.brandId)?.name?.lowercase()?.contains(lowerQuery) == true ||
                        MockCategories.getById(product.categoryId)?.name?.lowercase()?.contains(lowerQuery) == true
            }
            .sortedByDescending { product ->
                // Score by relevance
                var score = 0
                if (product.name.lowercase().startsWith(lowerQuery)) score += 100
                if (product.name.lowercase().contains(lowerQuery)) score += 50
                if (product.isBestseller) score += 20
                if (product.isFeatured) score += 10
                score
            }
            .take(limit)
    }

    /**
     * Get typeahead suggestions for search
     */
    fun getTypeaheadSuggestions(query: String): TypeaheadResult {
        val lowerQuery = query.lowercase().trim()
        if (lowerQuery.isEmpty()) return TypeaheadResult(emptyList(), emptyList(), emptyList())

        return TypeaheadResult(
            products = searchProducts(query, 5),
            categories = MockCategories.parentCategories
                .filter { it.name.lowercase().contains(lowerQuery) }
                .take(3),
            brands = MockBrands.brands
                .filter { it.name.lowercase().contains(lowerQuery) }
                .take(3)
        )
    }

    /**
     * Get featured products for home page
     */
    fun getFeaturedProducts(): List<Supplement> =
        MockSupplements.featuredProducts.take(10)

    /**
     * Get bestseller products
     */
    fun getBestsellers(): List<Supplement> =
        MockSupplements.bestsellers.take(10)

    /**
     * Get new arrivals
     */
    fun getNewArrivals(): List<Supplement> =
        (MockSupplements.newArrivals + MockSupplements.allProducts.filter { it.isNew })
            .distinctBy { it.id }
            .take(8)

    /**
     * Get "also bought" recommendations
     */
    fun getAlsoBought(productId: String): List<Supplement> {
        val product = getProductById(productId) ?: return emptyList()
        return MockSupplements.allProducts
            .filter { it.id != productId && it.categoryId == product.categoryId }
            .shuffled()
            .take(6)
    }

    /**
     * Get similar products
     */
    fun getSimilarProducts(productId: String): List<Supplement> {
        val product = getProductById(productId) ?: return emptyList()
        return MockSupplements.allProducts
            .filter { it.id != productId }
            .filter { other ->
                other.categoryId == product.categoryId ||
                        other.healthGoals.any { it in product.healthGoals }
            }
            .shuffled()
            .take(6)
    }

    // ==========================================================================
    // CATEGORIES
    // ==========================================================================

    /**
     * Get all parent categories
     */
    fun getCategories(): List<Category> =
        MockCategories.parentCategories

    /**
     * Get all categories including subcategories
     */
    fun getAllCategories(): List<Category> =
        MockCategories.categories.filter { it.isActive }

    /**
     * Get category with its subcategories
     */
    fun getCategoryWithSubcategories(slug: String): CategoryWithSubcategories? {
        val (parent, subcategories) = MockCategories.getCategoryWithSubcategories(slug)
            ?: return null
        return CategoryWithSubcategories(parent, subcategories)
    }

    /**
     * Get category by slug
     */
    fun getCategoryBySlug(slug: String): Category? =
        MockCategories.getBySlug(slug)

    // ==========================================================================
    // BRANDS
    // ==========================================================================

    /**
     * Get featured brands for home page
     */
    fun getBrands(): List<Brand> =
        MockBrands.featuredBrands

    /**
     * Get all brands
     */
    fun getAllBrands(): List<Brand> =
        MockBrands.brands

    /**
     * Get brand by slug
     */
    fun getBrandBySlug(slug: String): Brand? =
        MockBrands.getBySlug(slug)

    /**
     * Get brand by ID
     */
    fun getBrandById(id: String): Brand? =
        MockBrands.getById(id)

    // ==========================================================================
    // HEALTH GOALS
    // ==========================================================================

    /**
     * Get all active health goals
     */
    fun getHealthGoals(): List<HealthGoal> =
        MockHealthGoals.activeGoals

    /**
     * Get health goal by slug
     */
    fun getHealthGoalBySlug(slug: String): HealthGoal? =
        MockHealthGoals.getBySlug(slug)

    /**
     * Get health goal by ID
     */
    fun getHealthGoalById(id: String): HealthGoal? =
        MockHealthGoals.getById(id)

    // ==========================================================================
    // HOME DATA
    // ==========================================================================

    /**
     * Get all home screen data in one call
     */
    fun getHomeData(): HomeData = HomeData(
        banners = listOf(
            Banner("1", "https://cdn.instameds.in/banners/hero-1.jpg", "FLAT 30% OFF", "Summer Sale on Proteins", "/sale/proteins"),
            Banner("2", "https://cdn.instameds.in/banners/hero-2.jpg", "NEW ARRIVALS", "Discover Latest Supplements", "/new"),
            Banner("3", "https://cdn.instameds.in/banners/hero-3.jpg", "PROTEIN WEEK", "Best Deals on Whey", "/proteins")
        ),
        healthGoals = getHealthGoals().take(6),
        categories = getCategories().take(6),
        featuredProducts = getFeaturedProducts(),
        bestsellers = getBestsellers(),
        newArrivals = getNewArrivals().take(8),
        topBrands = getBrands().take(6)
    )

    // ==========================================================================
    // FILTER OPTIONS
    // ==========================================================================

    /**
     * Get available filter options for a category
     */
    fun getFilterOptions(categorySlug: String? = null): FilterOptions {
        val products = if (categorySlug != null) {
            getProducts(categorySlug = categorySlug, size = 1000).content
        } else {
            MockSupplements.allProducts
        }

        val brands = products
            .mapNotNull { MockBrands.getById(it.brandId) }
            .distinctBy { it.id }
            .sortedBy { it.name }

        val priceRange = if (products.isNotEmpty()) {
            PriceRange(
                min = products.minOf { it.sellingPrice },
                max = products.maxOf { it.sellingPrice }
            )
        } else {
            PriceRange(BigDecimal.ZERO, BigDecimal("10000"))
        }

        val dietaryTags = products
            .flatMap { it.dietaryTags }
            .distinct()
            .sorted()

        val goals = products
            .flatMap { it.healthGoals }
            .distinct()
            .mapNotNull { MockHealthGoals.getById(it) }

        return FilterOptions(
            brands = brands,
            priceRange = priceRange,
            dietaryTags = dietaryTags,
            healthGoals = goals,
            ratingOptions = listOf(4f, 3f, 2f)
        )
    }

    // ==========================================================================
    // TRENDING & POPULAR
    // ==========================================================================

    /**
     * Get trending search terms
     */
    fun getTrendingSearches(): List<String> = listOf(
        "whey protein",
        "creatine",
        "multivitamin",
        "bcaa",
        "fish oil",
        "vitamin d",
        "mass gainer",
        "biotin"
    )

    /**
     * Get popular searches for autocomplete
     */
    fun getPopularSearches(): List<String> = listOf(
        "ON Gold Standard",
        "MuscleTech NitroTech",
        "Dymatize ISO 100",
        "Creatine Monohydrate",
        "Vitamin D3",
        "Fish Oil Omega 3"
    )

    // ==========================================================================
    // NETWORK DELAY SIMULATION
    // ==========================================================================

    /**
     * Simulate network delay
     */
    suspend fun <T> withDelay(delayMs: Long = 300, block: () -> T): T {
        delay(delayMs)
        return block()
    }

    /**
     * Simulate random network delay
     */
    suspend fun <T> withRandomDelay(minMs: Long = 200, maxMs: Long = 800, block: () -> T): T {
        val delayTime = (minMs..maxMs).random()
        delay(delayTime)
        return block()
    }

    /**
     * Simulate network call that might fail
     */
    suspend fun <T> withNetworkSimulation(
        failureRate: Float = 0f,
        delayMs: Long = 300,
        block: () -> T
    ): Result<T> {
        delay(delayMs)
        return if (Math.random() < failureRate) {
            Result.failure(Exception("Simulated network error"))
        } else {
            Result.success(block())
        }
    }
}

// ==========================================================================
// SUPPORTING CLASSES
// ==========================================================================

/**
 * Paginated response wrapper
 */
data class PaginatedResponse<T>(
    val content: List<T>,
    val page: Int,
    val size: Int,
    val totalElements: Int,
    val totalPages: Int,
    val isFirst: Boolean,
    val isLast: Boolean
) {
    val hasNext: Boolean get() = !isLast
    val hasPrevious: Boolean get() = !isFirst
    val isEmpty: Boolean get() = content.isEmpty()
}

/**
 * Typeahead search result
 */
data class TypeaheadResult(
    val products: List<Supplement>,
    val categories: List<Category>,
    val brands: List<Brand>
) {
    val isEmpty: Boolean get() = products.isEmpty() && categories.isEmpty() && brands.isEmpty()
}

/**
 * Category with its subcategories
 */
data class CategoryWithSubcategories(
    val category: Category,
    val subcategories: List<Category>
) {
    val hasSubcategories: Boolean get() = subcategories.isNotEmpty()
}

/**
 * Home screen data bundle
 */
data class HomeData(
    val banners: List<Banner>,
    val healthGoals: List<HealthGoal>,
    val categories: List<Category>,
    val featuredProducts: List<Supplement>,
    val bestsellers: List<Supplement>,
    val newArrivals: List<Supplement>,
    val topBrands: List<Brand>
)

/**
 * Home banner
 */
data class Banner(
    val id: String,
    val imageUrl: String,
    val title: String,
    val subtitle: String? = null,
    val deepLink: String
)

/**
 * Product sort options
 */
enum class ProductSortOption {
    RELEVANCE,
    PRICE_LOW_HIGH,
    PRICE_HIGH_LOW,
    RATING,
    NEWEST,
    BESTSELLER,
    DISCOUNT
}

/**
 * Filter options for product listing
 */
data class FilterOptions(
    val brands: List<Brand>,
    val priceRange: PriceRange,
    val dietaryTags: List<DietaryTag>,
    val healthGoals: List<HealthGoal>,
    val ratingOptions: List<Float>
)

/**
 * Price range for filtering
 */
data class PriceRange(
    val min: BigDecimal,
    val max: BigDecimal
)

/**
 * Active filters state
 */
data class ActiveFilters(
    val categorySlug: String? = null,
    val brandSlug: String? = null,
    val goalSlug: String? = null,
    val minPrice: BigDecimal? = null,
    val maxPrice: BigDecimal? = null,
    val minRating: Float? = null,
    val dietaryTags: List<DietaryTag> = emptyList(),
    val inStockOnly: Boolean = false,
    val sortBy: ProductSortOption = ProductSortOption.RELEVANCE
) {
    val hasFilters: Boolean
        get() = categorySlug != null ||
                brandSlug != null ||
                goalSlug != null ||
                minPrice != null ||
                maxPrice != null ||
                minRating != null ||
                dietaryTags.isNotEmpty() ||
                inStockOnly

    val filterCount: Int
        get() = listOfNotNull(
            categorySlug,
            brandSlug,
            goalSlug,
            minPrice,
            maxPrice,
            minRating
        ).size + dietaryTags.size + if (inStockOnly) 1 else 0
}
