package com.example.fitpro.data.mock

import com.example.fitpro.data.network.dto.productDto.Brand
import com.example.fitpro.data.network.dto.productDto.TrustTier

/**
 * Mock brand data based on actual catalog (9 brands).
 * Source: instameds_consolidated_catalog_v3.xlsx
 */
object MockBrands {

    val optimumNutrition = Brand(
        id = "BRD-001",
        name = "Optimum Nutrition",
        slug = "optimum-nutrition",
        logoUrl = "https://cdn.instameds.in/brands/on-logo.png",
        bannerUrl = "https://cdn.instameds.in/brands/on-banner.jpg",
        description = "World's #1 selling whey protein brand. Gold standard in sports nutrition since 1986.",
        website = "https://www.optimumnutrition.com",
        trustTier = TrustTier.ULTRA_PREMIUM,
        whyWeCarry = "Industry benchmark for quality and taste",
        idealFor = "Serious fitness enthusiasts and gym-goers",
        qualityTradeoffs = "Premium pricing justified by Informed Sport certification",
        isVerified = true,
        isFeatured = true,
        productCount = 28,
        countryOfOrigin = "USA"
    )

    val nowFoods = Brand(
        id = "BRD-002",
        name = "NOW Foods",
        slug = "now-foods",
        logoUrl = "https://cdn.instameds.in/brands/now-logo.png",
        bannerUrl = "https://cdn.instameds.in/brands/now-banner.jpg",
        description = "Family-owned since 1968. Natural products, clean labels, affordable wellness.",
        website = "https://www.nowfoods.com",
        trustTier = TrustTier.PREMIUM,
        whyWeCarry = "Best-in-class vitamins and supplements",
        idealFor = "Health-conscious, vegans, wellness seekers",
        qualityTradeoffs = "Less focus on sports nutrition, more on general wellness",
        isVerified = true,
        isFeatured = true,
        productCount = 35,
        countryOfOrigin = "USA"
    )

    val carbamideForte = Brand(
        id = "BRD-003",
        name = "Carbamide Forte",
        slug = "carbamide-forte",
        logoUrl = "https://cdn.instameds.in/brands/cf-logo.png",
        bannerUrl = "https://cdn.instameds.in/brands/cf-banner.jpg",
        description = "India's fastest growing supplement brand. Premium quality at affordable prices.",
        website = "https://www.carbamideforte.com",
        trustTier = TrustTier.VALUE,
        whyWeCarry = "Best value Indian brand with solid quality",
        idealFor = "Price-sensitive, first-time supplement users",
        qualityTradeoffs = "Less brand recognition than international brands",
        isVerified = true,
        isFeatured = true,
        productCount = 42,
        countryOfOrigin = "India"
    )

    val tata1mg = Brand(
        id = "BRD-004",
        name = "Tata 1mg",
        slug = "tata-1mg",
        logoUrl = "https://cdn.instameds.in/brands/tata-logo.png",
        bannerUrl = "https://cdn.instameds.in/brands/tata-banner.jpg",
        description = "Backed by Tata Group. Trusted healthcare, quality assured supplements.",
        website = "https://www.1mg.com",
        trustTier = TrustTier.PREMIUM,
        whyWeCarry = "Tata trust factor, mass market appeal",
        idealFor = "Mass market, trust seekers, health beginners",
        qualityTradeoffs = "Focus on mass market rather than premium formulations",
        isVerified = true,
        isFeatured = true,
        productCount = 38,
        countryOfOrigin = "India"
    )

    val muscleTech = Brand(
        id = "BRD-005",
        name = "MuscleTech",
        slug = "muscletech",
        logoUrl = "https://cdn.instameds.in/brands/mt-logo.png",
        bannerUrl = "https://cdn.instameds.in/brands/mt-banner.jpg",
        description = "America's #1 Selling Bodybuilding Supplement Brand. Science-backed formulas.",
        website = "https://www.muscletech.com",
        trustTier = TrustTier.ULTRA_PREMIUM,
        whyWeCarry = "Science-driven formulas, clinical studies",
        idealFor = "Hardcore bodybuilders, performance athletes",
        qualityTradeoffs = "Premium pricing, may contain artificial ingredients",
        isVerified = true,
        isFeatured = true,
        productCount = 24,
        countryOfOrigin = "USA"
    )

    val dymatize = Brand(
        id = "BRD-006",
        name = "Dymatize",
        slug = "dymatize",
        logoUrl = "https://cdn.instameds.in/brands/dy-logo.png",
        bannerUrl = "https://cdn.instameds.in/brands/dy-banner.jpg",
        description = "Home of ISO100 - World's #1 Hydrolyzed Whey Protein Isolate.",
        website = "https://www.dymatize.com",
        trustTier = TrustTier.ULTRA_PREMIUM,
        whyWeCarry = "Premium isolate specialist",
        idealFor = "Cutting phase athletes, lactose intolerant",
        qualityTradeoffs = "Limited product range, focuses mainly on protein",
        isVerified = true,
        isFeatured = true,
        productCount = 18,
        countryOfOrigin = "USA"
    )

    val myProtein = Brand(
        id = "BRD-007",
        name = "MyProtein",
        slug = "myprotein",
        logoUrl = "https://cdn.instameds.in/brands/mp-logo.png",
        bannerUrl = "https://cdn.instameds.in/brands/mp-banner.jpg",
        description = "Europe's #1 Sports Nutrition Brand. 100+ flavors, best value international protein.",
        website = "https://www.myprotein.co.in",
        trustTier = TrustTier.PREMIUM,
        whyWeCarry = "Best value international quality",
        idealFor = "Value-seekers wanting international quality",
        qualityTradeoffs = "Shipping times can vary, flavor consistency",
        isVerified = true,
        isFeatured = true,
        productCount = 22,
        countryOfOrigin = "UK"
    )

    val swisse = Brand(
        id = "BRD-008",
        name = "Swisse",
        slug = "swisse",
        logoUrl = "https://cdn.instameds.in/brands/sw-logo.png",
        bannerUrl = "https://cdn.instameds.in/brands/sw-banner.jpg",
        description = "Australia's #1 Vitamin Brand. Premium beauty from within supplements since 1969.",
        website = "https://www.swisse.com",
        trustTier = TrustTier.PREMIUM,
        whyWeCarry = "Premium beauty and wellness",
        idealFor = "Beauty-conscious, premium wellness seekers",
        qualityTradeoffs = "Higher price point for wellness category",
        isVerified = true,
        isFeatured = false,
        productCount = 15,
        countryOfOrigin = "Australia"
    )

    val solgar = Brand(
        id = "BRD-009",
        name = "Solgar",
        slug = "solgar",
        logoUrl = "https://cdn.instameds.in/brands/sg-logo.png",
        bannerUrl = "https://cdn.instameds.in/brands/sg-banner.jpg",
        description = "The Gold Standard in vitamins since 1947. Science-based, premium quality.",
        website = "https://www.solgar.com",
        trustTier = TrustTier.ULTRA_PREMIUM,
        whyWeCarry = "Science-backed premium vitamins",
        idealFor = "Quality-conscious vitamin buyers, 35+",
        qualityTradeoffs = "Premium pricing, limited sports nutrition",
        isVerified = true,
        isFeatured = false,
        productCount = 20,
        countryOfOrigin = "USA"
    )

    /**
     * All brands list
     */
    val brands = listOf(
        optimumNutrition,
        nowFoods,
        carbamideForte,
        tata1mg,
        muscleTech,
        dymatize,
        myProtein,
        swisse,
        solgar
    )

    /**
     * Featured brands for home screen
     */
    val featuredBrands: List<Brand>
        get() = brands.filter { it.isFeatured }

    /**
     * Ultra premium brands
     */
    val ultraPremiumBrands: List<Brand>
        get() = brands.filter { it.trustTier == TrustTier.ULTRA_PREMIUM }

    /**
     * Get brand by ID
     */
    fun getById(id: String): Brand? = brands.find { it.id == id }

    /**
     * Get brand by slug
     */
    fun getBySlug(slug: String): Brand? = brands.find { it.slug == slug }
}
