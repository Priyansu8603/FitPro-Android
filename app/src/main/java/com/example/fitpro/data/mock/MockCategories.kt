package com.example.fitpro.data.mock

import com.example.fitpro.data.network.dto.Category

/**
 * Mock category data with 10 parent categories and subcategories.
 * Source: instameds_consolidated_catalog_v3.xlsx
 */
object MockCategories {

    // ==========================================================================
    // PARENT CATEGORIES
    // ==========================================================================

    val proteins = Category(
        id = "CAT-001",
        name = "Proteins",
        slug = "proteins",
        description = "Complete range of protein powders for muscle building and recovery",
        imageUrl = "https://cdn.instameds.in/categories/proteins.jpg",
        iconEmoji = "💪",
        parentId = null,
        level = 0,
        sortOrder = 1,
        productCount = 65,
        isActive = true
    )

    val preWorkout = Category(
        id = "CAT-002",
        name = "Pre-Workout",
        slug = "pre-workout",
        description = "Supplements for workout performance, energy, and endurance",
        imageUrl = "https://cdn.instameds.in/categories/preworkout.jpg",
        iconEmoji = "⚡",
        parentId = null,
        level = 0,
        sortOrder = 2,
        productCount = 28,
        isActive = true
    )

    val vitamins = Category(
        id = "CAT-003",
        name = "Vitamins",
        slug = "vitamins",
        description = "Essential vitamins for daily nutrition and health",
        imageUrl = "https://cdn.instameds.in/categories/vitamins.jpg",
        iconEmoji = "🌟",
        parentId = null,
        level = 0,
        sortOrder = 3,
        productCount = 45,
        isActive = true
    )

    val fatBurners = Category(
        id = "CAT-004",
        name = "Fat Burners",
        slug = "fat-burners",
        description = "Weight management and fat burning supplements",
        imageUrl = "https://cdn.instameds.in/categories/fatburners.jpg",
        iconEmoji = "🔥",
        parentId = null,
        level = 0,
        sortOrder = 4,
        productCount = 18,
        isActive = true
    )

    val immunity = Category(
        id = "CAT-005",
        name = "Immunity",
        slug = "immunity",
        description = "Immune system support supplements",
        imageUrl = "https://cdn.instameds.in/categories/immunity.jpg",
        iconEmoji = "🛡️",
        parentId = null,
        level = 0,
        sortOrder = 5,
        productCount = 22,
        isActive = true
    )

    val wellness = Category(
        id = "CAT-006",
        name = "Wellness",
        slug = "wellness",
        description = "General health and wellness supplements",
        imageUrl = "https://cdn.instameds.in/categories/wellness.jpg",
        iconEmoji = "🌿",
        parentId = null,
        level = 0,
        sortOrder = 6,
        productCount = 30,
        isActive = true
    )

    val omegaFishOil = Category(
        id = "CAT-007",
        name = "Omega & Fish Oil",
        slug = "omega-fish-oil",
        description = "Essential fatty acids for heart and brain health",
        imageUrl = "https://cdn.instameds.in/categories/omega.jpg",
        iconEmoji = "🐟",
        parentId = null,
        level = 0,
        sortOrder = 7,
        productCount = 15,
        isActive = true
    )

    val boneJoint = Category(
        id = "CAT-008",
        name = "Bone & Joint",
        slug = "bone-joint",
        description = "Supplements for bone density and joint health",
        imageUrl = "https://cdn.instameds.in/categories/bone.jpg",
        iconEmoji = "🦴",
        parentId = null,
        level = 0,
        sortOrder = 8,
        productCount = 12,
        isActive = true
    )

    val gutHealth = Category(
        id = "CAT-009",
        name = "Gut Health",
        slug = "gut-health",
        description = "Probiotics and digestive health supplements",
        imageUrl = "https://cdn.instameds.in/categories/gut.jpg",
        iconEmoji = "🧬",
        parentId = null,
        level = 0,
        sortOrder = 9,
        productCount = 10,
        isActive = true
    )

    val beautySkin = Category(
        id = "CAT-010",
        name = "Beauty & Skin",
        slug = "beauty-skin",
        description = "Beauty from within - collagen, biotin, and skin supplements",
        imageUrl = "https://cdn.instameds.in/categories/beauty.jpg",
        iconEmoji = "✨",
        parentId = null,
        level = 0,
        sortOrder = 10,
        productCount = 18,
        isActive = true
    )

    // ==========================================================================
    // SUBCATEGORIES - PROTEINS
    // ==========================================================================

    val wheyConcentrate = Category(
        id = "CAT-001-01",
        name = "Whey Concentrate",
        slug = "whey-concentrate",
        description = "Affordable whey protein with 70-80% protein content",
        imageUrl = "https://cdn.instameds.in/categories/whey-concentrate.jpg",
        iconEmoji = "💪",
        parentId = "CAT-001",
        level = 1,
        sortOrder = 1,
        productCount = 15,
        isActive = true
    )

    val wheyIsolate = Category(
        id = "CAT-001-02",
        name = "Whey Isolate",
        slug = "whey-isolate",
        description = "Premium whey with 90%+ protein, low lactose",
        imageUrl = "https://cdn.instameds.in/categories/whey-isolate.jpg",
        iconEmoji = "💪",
        parentId = "CAT-001",
        level = 1,
        sortOrder = 2,
        productCount = 18,
        isActive = true
    )

    val wheyBlend = Category(
        id = "CAT-001-03",
        name = "Whey Blend",
        slug = "whey-blend",
        description = "Best of both worlds - concentrate and isolate blend",
        imageUrl = "https://cdn.instameds.in/categories/whey-blend.jpg",
        iconEmoji = "💪",
        parentId = "CAT-001",
        level = 1,
        sortOrder = 3,
        productCount = 12,
        isActive = true
    )

    val caseinProtein = Category(
        id = "CAT-001-04",
        name = "Casein Protein",
        slug = "casein",
        description = "Slow-digesting protein ideal for overnight recovery",
        imageUrl = "https://cdn.instameds.in/categories/casein.jpg",
        iconEmoji = "🌙",
        parentId = "CAT-001",
        level = 1,
        sortOrder = 4,
        productCount = 6,
        isActive = true
    )

    val plantProtein = Category(
        id = "CAT-001-05",
        name = "Plant Protein",
        slug = "plant-protein",
        description = "Vegan protein from pea, soy, and other plant sources",
        imageUrl = "https://cdn.instameds.in/categories/plant-protein.jpg",
        iconEmoji = "🌱",
        parentId = "CAT-001",
        level = 1,
        sortOrder = 5,
        productCount = 8,
        isActive = true
    )

    val massGainers = Category(
        id = "CAT-001-06",
        name = "Mass Gainers",
        slug = "mass-gainers",
        description = "High-calorie supplements for weight gain",
        imageUrl = "https://cdn.instameds.in/categories/mass-gainer.jpg",
        iconEmoji = "📈",
        parentId = "CAT-001",
        level = 1,
        sortOrder = 6,
        productCount = 6,
        isActive = true
    )

    // ==========================================================================
    // SUBCATEGORIES - PRE-WORKOUT
    // ==========================================================================

    val creatine = Category(
        id = "CAT-002-01",
        name = "Creatine",
        slug = "creatine",
        description = "Enhance strength, power, and muscle performance",
        imageUrl = "https://cdn.instameds.in/categories/creatine.jpg",
        iconEmoji = "💥",
        parentId = "CAT-002",
        level = 1,
        sortOrder = 1,
        productCount = 10,
        isActive = true
    )

    val bcaas = Category(
        id = "CAT-002-02",
        name = "BCAAs",
        slug = "bcaas",
        description = "Branched-chain amino acids for muscle recovery",
        imageUrl = "https://cdn.instameds.in/categories/bcaa.jpg",
        iconEmoji = "🧬",
        parentId = "CAT-002",
        level = 1,
        sortOrder = 2,
        productCount = 8,
        isActive = true
    )

    val preWorkoutFormulas = Category(
        id = "CAT-002-03",
        name = "Pre-Workout Formulas",
        slug = "pre-workout-formulas",
        description = "Energy, focus, and pump boosting formulas",
        imageUrl = "https://cdn.instameds.in/categories/preworkout-formula.jpg",
        iconEmoji = "⚡",
        parentId = "CAT-002",
        level = 1,
        sortOrder = 3,
        productCount = 10,
        isActive = true
    )

    // ==========================================================================
    // SUBCATEGORIES - VITAMINS
    // ==========================================================================

    val multivitamins = Category(
        id = "CAT-003-01",
        name = "Multivitamins",
        slug = "multivitamins",
        description = "Complete daily vitamin and mineral formulas",
        imageUrl = "https://cdn.instameds.in/categories/multivitamin.jpg",
        iconEmoji = "💊",
        parentId = "CAT-003",
        level = 1,
        sortOrder = 1,
        productCount = 15,
        isActive = true
    )

    val vitaminD = Category(
        id = "CAT-003-02",
        name = "Vitamin D",
        slug = "vitamin-d",
        description = "Sunshine vitamin for bone health and immunity",
        imageUrl = "https://cdn.instameds.in/categories/vitamin-d.jpg",
        iconEmoji = "☀️",
        parentId = "CAT-003",
        level = 1,
        sortOrder = 2,
        productCount = 10,
        isActive = true
    )

    val bComplex = Category(
        id = "CAT-003-03",
        name = "B-Complex",
        slug = "b-complex",
        description = "Essential B vitamins for energy and metabolism",
        imageUrl = "https://cdn.instameds.in/categories/b-complex.jpg",
        iconEmoji = "🔋",
        parentId = "CAT-003",
        level = 1,
        sortOrder = 3,
        productCount = 8,
        isActive = true
    )

    val vitaminC = Category(
        id = "CAT-003-04",
        name = "Vitamin C",
        slug = "vitamin-c",
        description = "Immunity booster and antioxidant",
        imageUrl = "https://cdn.instameds.in/categories/vitamin-c.jpg",
        iconEmoji = "🍊",
        parentId = "CAT-003",
        level = 1,
        sortOrder = 4,
        productCount = 12,
        isActive = true
    )

    // ==========================================================================
    // ALL CATEGORIES
    // ==========================================================================

    /**
     * All categories including parent and subcategories
     */
    val categories = listOf(
        // Parent categories
        proteins,
        preWorkout,
        vitamins,
        fatBurners,
        immunity,
        wellness,
        omegaFishOil,
        boneJoint,
        gutHealth,
        beautySkin,
        // Protein subcategories
        wheyConcentrate,
        wheyIsolate,
        wheyBlend,
        caseinProtein,
        plantProtein,
        massGainers,
        // Pre-workout subcategories
        creatine,
        bcaas,
        preWorkoutFormulas,
        // Vitamin subcategories
        multivitamins,
        vitaminD,
        bComplex,
        vitaminC
    )

    /**
     * Parent categories only (level 0)
     */
    val parentCategories: List<Category>
        get() = categories.filter { it.level == 0 && it.isActive }

    /**
     * Get subcategories for a parent category
     */
    fun getSubcategories(parentId: String): List<Category> =
        categories.filter { it.parentId == parentId && it.isActive }

    /**
     * Get category by ID
     */
    fun getById(id: String): Category? = categories.find { it.id == id }

    /**
     * Get category by slug
     */
    fun getBySlug(slug: String): Category? = categories.find { it.slug == slug }

    /**
     * Get category with its subcategories
     */
    fun getCategoryWithSubcategories(slug: String): Pair<Category, List<Category>>? {
        val parent = getBySlug(slug) ?: return null
        if (parent.level != 0) return null
        val subcategories = getSubcategories(parent.id)
        return parent to subcategories
    }
}
