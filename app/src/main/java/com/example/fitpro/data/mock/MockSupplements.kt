package com.example.fitpro.data.mock

import com.example.fitpro.data.network.dto.*
import com.example.fitpro.data.network.dto.productDto.TrustTier
import java.math.BigDecimal
import java.time.LocalDate

/**
 * Mock supplement data with 25+ products across all categories.
 * Source: instameds_consolidated_catalog_v3.xlsx
 */
object MockSupplements {

    // ==========================================================================
    // HERO PRODUCTS (Featured on home, bestsellers)
    // ==========================================================================

    val onGoldStandardWhey = Supplement(
        id = "ON-WB-001",
        sku = "ON-WB-001",
        name = "ON Gold Standard Whey",
        slug = "on-gold-standard-whey-2kg-chocolate",
        shortDescription = "World's #1 Whey Protein",
        description = "Optimum Nutrition's Gold Standard 100% Whey uses pure Whey Protein Isolates as the primary ingredient. Combined with ultra-filtered whey protein concentrate, each serving provides 24 grams of protein to support muscle building and recovery.",
        brandId = "BRD-001",
        categoryId = "CAT-001-03",
        form = ProductForm.POWDER,
        mrp = BigDecimal("7499"),
        sellingPrice = BigDecimal("5999"),
        stockQuantity = 150,
        isInStock = true,
        rating = 4.8f,
        reviewCount = 2345,
        isFeatured = true,
        isBestseller = true,
        isNew = false,
        imageUrl = "https://cdn.instameds.in/products/on-gold-standard.jpg",
        images = listOf(
            ProductImage("img-1", "https://cdn.instameds.in/products/on-gold-standard.jpg", null, ImageType.FRONT, "Gold Standard Whey front", 1),
            ProductImage("img-2", "https://cdn.instameds.in/products/on-gold-standard-back.jpg", null, ImageType.BACK, "Gold Standard Whey back", 2),
            ProductImage("img-3", "https://cdn.instameds.in/products/on-gold-standard-nutrition.jpg", null, ImageType.NUTRITION_LABEL, "Nutrition facts", 3)
        ),
        flavors = listOf(
            Flavor("flv-1", "Double Rich Chocolate", "#4A2C2A", null, true),
            Flavor("flv-2", "Vanilla Ice Cream", "#F3E5AB", null, true),
            Flavor("flv-3", "Strawberry Banana", "#FF6B6B", null, true),
            Flavor("flv-4", "Cookies & Cream", "#D4C4A8", null, false)
        ),
        sizes = listOf(
            Size("sz-1", BigDecimal("1"), SizeUnit.KG, "1 kg", BigDecimal("3299"), BigDecimal("3999"), true, false),
            Size("sz-2", BigDecimal("2"), SizeUnit.KG, "2 kg", BigDecimal("5999"), BigDecimal("7499"), true, true),
            Size("sz-3", BigDecimal("2.27"), SizeUnit.KG, "5 lb", BigDecimal("7499"), BigDecimal("8999"), true, false)
        ),
        nutritionInfo = createWheyNutrition(),
        certificates = listOf(
            Certificate("cert-1", CertificateType.FSSAI, "10012345678901", "FSSAI", LocalDate.of(2023, 1, 1), LocalDate.of(2026, 1, 1), null, null, true),
            Certificate("cert-2", CertificateType.GMP, null, null, null, null, null, null, true),
            Certificate("cert-3", CertificateType.INFORMED_SPORT, "IS-12345", "LGC", null, null, null, null, true)
        ),
        trustTier = TrustTier.ULTRA_PREMIUM,
        healthGoals = listOf("HG-001", "HG-009"),
        dietaryTags = listOf(DietaryTag.GLUTEN_FREE),
        countryOfOrigin = "USA",
        fssaiLicense = "10012345678901"
    )

    val muscleTechNitroTech = Supplement(
        id = "MT-NT-001",
        sku = "MT-NT-001",
        name = "MuscleTech NitroTech",
        slug = "muscletech-nitrotech-2kg",
        shortDescription = "Performance Series Protein",
        description = "MuscleTech NitroTech is a scientifically engineered whey protein formula featuring whey protein peptides and isolate. Each serving delivers 30g of protein with 3g of creatine for superior muscle building.",
        brandId = "BRD-005",
        categoryId = "CAT-001-03",
        form = ProductForm.POWDER,
        mrp = BigDecimal("6999"),
        sellingPrice = BigDecimal("5499"),
        stockQuantity = 80,
        isInStock = true,
        rating = 4.6f,
        reviewCount = 1856,
        isFeatured = true,
        isBestseller = true,
        imageUrl = "https://cdn.instameds.in/products/mt-nitrotech.jpg",
        flavors = listOf(
            Flavor("flv-1", "Milk Chocolate", "#6B4423", null, true),
            Flavor("flv-2", "Vanilla", "#F5F5DC", null, true),
            Flavor("flv-3", "Cookies & Cream", "#D4C4A8", null, true)
        ),
        sizes = listOf(
            Size("sz-1", BigDecimal("1.8"), SizeUnit.KG, "1.8 kg (4 lb)", BigDecimal("4499"), BigDecimal("5499"), true, false),
            Size("sz-2", BigDecimal("2"), SizeUnit.KG, "2 kg", BigDecimal("5499"), BigDecimal("6999"), true, true)
        ),
        trustTier = TrustTier.ULTRA_PREMIUM,
        healthGoals = listOf("HG-001", "HG-003"),
        dietaryTags = listOf(DietaryTag.GLUTEN_FREE),
        countryOfOrigin = "USA"
    )

    val dymatizeIso100 = Supplement(
        id = "DY-ISO-001",
        sku = "DY-ISO-001",
        name = "Dymatize ISO 100",
        slug = "dymatize-iso100-2kg",
        shortDescription = "Hydrolyzed Whey Protein Isolate",
        description = "ISO100 is the ultimate protein for fast absorption and easy digestion. It's hydrolyzed for faster muscle building action and perfect for those with lactose sensitivity.",
        brandId = "BRD-006",
        categoryId = "CAT-001-02",
        form = ProductForm.POWDER,
        mrp = BigDecimal("9499"),
        sellingPrice = BigDecimal("7999"),
        stockQuantity = 45,
        isInStock = true,
        rating = 4.7f,
        reviewCount = 1234,
        isFeatured = true,
        isBestseller = false,
        imageUrl = "https://cdn.instameds.in/products/dy-iso100.jpg",
        flavors = listOf(
            Flavor("flv-1", "Gourmet Chocolate", "#3C1414", null, true),
            Flavor("flv-2", "Gourmet Vanilla", "#F3E5AB", null, true),
            Flavor("flv-3", "Birthday Cake", "#FFB6C1", null, true)
        ),
        sizes = listOf(
            Size("sz-1", BigDecimal("1.36"), SizeUnit.KG, "3 lb", BigDecimal("5999"), BigDecimal("6999"), true, false),
            Size("sz-2", BigDecimal("2.27"), SizeUnit.KG, "5 lb", BigDecimal("7999"), BigDecimal("9499"), true, true)
        ),
        trustTier = TrustTier.ULTRA_PREMIUM,
        healthGoals = listOf("HG-001", "HG-002"),
        dietaryTags = listOf(DietaryTag.GLUTEN_FREE, DietaryTag.LACTOSE_FREE),
        countryOfOrigin = "USA"
    )

    val myProteinImpactWhey = Supplement(
        id = "MP-IW-001",
        sku = "MP-IW-001",
        name = "MyProtein Impact Whey",
        slug = "myprotein-impact-whey-2.5kg",
        shortDescription = "Europe's #1 Protein",
        description = "Impact Whey Protein is created using only premium whey, delivering 21g of protein per serving. With over 50 flavor options, it's the best-selling protein in Europe.",
        brandId = "BRD-007",
        categoryId = "CAT-001-01",
        form = ProductForm.POWDER,
        mrp = BigDecimal("4999"),
        sellingPrice = BigDecimal("3499"),
        stockQuantity = 200,
        isInStock = true,
        rating = 4.5f,
        reviewCount = 3456,
        isFeatured = false,
        isBestseller = true,
        imageUrl = "https://cdn.instameds.in/products/mp-impact-whey.jpg",
        flavors = listOf(
            Flavor("flv-1", "Chocolate Smooth", "#4A2C2A", null, true),
            Flavor("flv-2", "Natural Vanilla", "#F5F5DC", null, true),
            Flavor("flv-3", "Salted Caramel", "#C68E17", null, true),
            Flavor("flv-4", "Strawberry Cream", "#FF6B6B", null, true)
        ),
        sizes = listOf(
            Size("sz-1", BigDecimal("1"), SizeUnit.KG, "1 kg", BigDecimal("1799"), BigDecimal("2299"), true, false),
            Size("sz-2", BigDecimal("2.5"), SizeUnit.KG, "2.5 kg", BigDecimal("3499"), BigDecimal("4999"), true, true),
            Size("sz-3", BigDecimal("5"), SizeUnit.KG, "5 kg", BigDecimal("5999"), BigDecimal("7999"), true, false)
        ),
        trustTier = TrustTier.PREMIUM,
        healthGoals = listOf("HG-001"),
        dietaryTags = listOf(DietaryTag.VEGETARIAN),
        countryOfOrigin = "UK"
    )

    val onSeriousMass = Supplement(
        id = "ON-MG-001",
        sku = "ON-MG-001",
        name = "ON Serious Mass",
        slug = "on-serious-mass-2.72kg",
        shortDescription = "Ultimate Weight Gainer",
        description = "Serious Mass is the ultimate in weight gain formulas. With 1,250 calories per serving and 50 grams of protein, it's perfect for hard gainers looking to pack on size.",
        brandId = "BRD-001",
        categoryId = "CAT-001-06",
        form = ProductForm.POWDER,
        mrp = BigDecimal("4999"),
        sellingPrice = BigDecimal("3999"),
        stockQuantity = 60,
        isInStock = true,
        rating = 4.4f,
        reviewCount = 2100,
        isFeatured = true,
        isBestseller = true,
        imageUrl = "https://cdn.instameds.in/products/on-serious-mass.jpg",
        flavors = listOf(
            Flavor("flv-1", "Chocolate", "#4A2C2A", null, true),
            Flavor("flv-2", "Banana", "#FFE135", null, true),
            Flavor("flv-3", "Vanilla", "#F5F5DC", null, true)
        ),
        sizes = listOf(
            Size("sz-1", BigDecimal("2.72"), SizeUnit.KG, "6 lb", BigDecimal("3999"), BigDecimal("4999"), true, true),
            Size("sz-2", BigDecimal("5.45"), SizeUnit.KG, "12 lb", BigDecimal("6999"), BigDecimal("8499"), true, false)
        ),
        trustTier = TrustTier.ULTRA_PREMIUM,
        healthGoals = listOf("HG-001"),
        dietaryTags = emptyList(),
        countryOfOrigin = "USA"
    )

    // ==========================================================================
    // VITAMINS & MULTIVITAMINS
    // ==========================================================================

    val nowDailyVits = Supplement(
        id = "NW-MV-001",
        sku = "NW-MV-001",
        name = "NOW Daily Vits",
        slug = "now-daily-vits-250",
        shortDescription = "Complete Daily Multivitamin",
        description = "Daily Vits is a comprehensive multivitamin/mineral formula providing essential nutrients for overall health. Vegetarian formula with easily absorbed forms of vitamins and minerals.",
        brandId = "BRD-002",
        categoryId = "CAT-003-01",
        form = ProductForm.TABLET,
        mrp = BigDecimal("1299"),
        sellingPrice = BigDecimal("999"),
        stockQuantity = 300,
        isInStock = true,
        rating = 4.5f,
        reviewCount = 890,
        isFeatured = false,
        isBestseller = true,
        imageUrl = "https://cdn.instameds.in/products/now-daily-vits.jpg",
        sizes = listOf(
            Size("sz-1", BigDecimal("100"), SizeUnit.TABLETS, "100 tablets", BigDecimal("599"), BigDecimal("799"), true, false),
            Size("sz-2", BigDecimal("250"), SizeUnit.TABLETS, "250 tablets", BigDecimal("999"), BigDecimal("1299"), true, true)
        ),
        trustTier = TrustTier.PREMIUM,
        healthGoals = listOf("HG-010", "HG-003"),
        dietaryTags = listOf(DietaryTag.VEGETARIAN),
        countryOfOrigin = "USA"
    )

    val carbamideForteMulti = Supplement(
        id = "CF-MV-001",
        sku = "CF-MV-001",
        name = "Carbamide Forte Multivitamin",
        slug = "carbamide-forte-multi-60",
        shortDescription = "Complete Daily Nutrition",
        description = "Complete multivitamin and multimineral formula for men and women. Contains all essential vitamins and minerals for daily health support at an affordable price.",
        brandId = "BRD-003",
        categoryId = "CAT-003-01",
        form = ProductForm.TABLET,
        mrp = BigDecimal("699"),
        sellingPrice = BigDecimal("499"),
        stockQuantity = 500,
        isInStock = true,
        rating = 4.2f,
        reviewCount = 2345,
        isFeatured = false,
        isBestseller = true,
        imageUrl = "https://cdn.instameds.in/products/cf-multivitamin.jpg",
        sizes = listOf(
            Size("sz-1", BigDecimal("60"), SizeUnit.TABLETS, "60 tablets", BigDecimal("499"), BigDecimal("699"), true, true),
            Size("sz-2", BigDecimal("120"), SizeUnit.TABLETS, "120 tablets", BigDecimal("799"), BigDecimal("1099"), true, false)
        ),
        trustTier = TrustTier.VALUE,
        healthGoals = listOf("HG-010"),
        dietaryTags = listOf(DietaryTag.VEGETARIAN),
        countryOfOrigin = "India"
    )

    val nowVitaminD3 = Supplement(
        id = "NW-VD-001",
        sku = "NW-VD-001",
        name = "NOW Vitamin D3 5000IU",
        slug = "now-vitamin-d3-5000iu",
        shortDescription = "High Potency Vitamin D",
        description = "Vitamin D-3 5000 IU Softgels provide this key vitamin in a highly absorbable softgel form. Vitamin D supports calcium absorption and bone health, immune function, and cellular metabolism.",
        brandId = "BRD-002",
        categoryId = "CAT-003-02",
        form = ProductForm.SOFTGEL,
        mrp = BigDecimal("999"),
        sellingPrice = BigDecimal("799"),
        stockQuantity = 250,
        isInStock = true,
        rating = 4.6f,
        reviewCount = 567,
        isFeatured = false,
        isBestseller = false,
        imageUrl = "https://cdn.instameds.in/products/now-vitamin-d3.jpg",
        sizes = listOf(
            Size("sz-1", BigDecimal("120"), SizeUnit.SOFTGELS, "120 softgels", BigDecimal("799"), BigDecimal("999"), true, true),
            Size("sz-2", BigDecimal("240"), SizeUnit.SOFTGELS, "240 softgels", BigDecimal("1399"), BigDecimal("1699"), true, false)
        ),
        trustTier = TrustTier.PREMIUM,
        healthGoals = listOf("HG-004", "HG-005"),
        dietaryTags = listOf(DietaryTag.GLUTEN_FREE),
        countryOfOrigin = "USA"
    )

    val tata1mgVitaminC = Supplement(
        id = "TM-VC-001",
        sku = "TM-VC-001",
        name = "Tata 1mg Vitamin C 1000mg",
        slug = "tata-1mg-vitamin-c-1000",
        shortDescription = "Immunity Booster",
        description = "Vitamin C 1000mg with Zinc for enhanced immunity support. Easy-to-swallow tablets with high potency ascorbic acid for antioxidant protection.",
        brandId = "BRD-004",
        categoryId = "CAT-003-04",
        form = ProductForm.TABLET,
        mrp = BigDecimal("599"),
        sellingPrice = BigDecimal("449"),
        stockQuantity = 400,
        isInStock = true,
        rating = 4.3f,
        reviewCount = 1890,
        isFeatured = false,
        isBestseller = true,
        imageUrl = "https://cdn.instameds.in/products/tata-vitamin-c.jpg",
        sizes = listOf(
            Size("sz-1", BigDecimal("60"), SizeUnit.TABLETS, "60 tablets", BigDecimal("449"), BigDecimal("599"), true, true),
            Size("sz-2", BigDecimal("120"), SizeUnit.TABLETS, "120 tablets", BigDecimal("799"), BigDecimal("999"), true, false)
        ),
        trustTier = TrustTier.PREMIUM,
        healthGoals = listOf("HG-005", "HG-010"),
        dietaryTags = listOf(DietaryTag.VEGETARIAN),
        countryOfOrigin = "India"
    )

    // ==========================================================================
    // CREATINE & PRE-WORKOUT
    // ==========================================================================

    val onMicronizedCreatine = Supplement(
        id = "ON-CR-001",
        sku = "ON-CR-001",
        name = "ON Micronized Creatine",
        slug = "on-creatine-300g",
        shortDescription = "Pure Creatine Monohydrate",
        description = "Micronized Creatine Powder is a rapidly absorbed form of creatine for increased strength, power, and muscle building. Unflavored and mixes easily with any beverage.",
        brandId = "BRD-001",
        categoryId = "CAT-002-01",
        form = ProductForm.POWDER,
        mrp = BigDecimal("1599"),
        sellingPrice = BigDecimal("1299"),
        stockQuantity = 180,
        isInStock = true,
        rating = 4.7f,
        reviewCount = 1890,
        isFeatured = false,
        isBestseller = true,
        imageUrl = "https://cdn.instameds.in/products/on-creatine.jpg",
        sizes = listOf(
            Size("sz-1", BigDecimal("150"), SizeUnit.G, "150g", BigDecimal("799"), BigDecimal("999"), true, false),
            Size("sz-2", BigDecimal("300"), SizeUnit.G, "300g", BigDecimal("1299"), BigDecimal("1599"), true, true),
            Size("sz-3", BigDecimal("600"), SizeUnit.G, "600g", BigDecimal("2299"), BigDecimal("2799"), true, false)
        ),
        trustTier = TrustTier.ULTRA_PREMIUM,
        healthGoals = listOf("HG-001", "HG-003"),
        dietaryTags = listOf(DietaryTag.VEGETARIAN, DietaryTag.GLUTEN_FREE),
        countryOfOrigin = "USA"
    )

    val muscleTechCellTech = Supplement(
        id = "MT-CR-001",
        sku = "MT-CR-001",
        name = "MuscleTech Cell-Tech",
        slug = "muscletech-celltech-1.4kg",
        shortDescription = "Post-Workout Creatine",
        description = "Cell-Tech is a scientifically engineered post-workout creatine formula with creatine monohydrate and carbohydrates for maximum absorption and muscle building.",
        brandId = "BRD-005",
        categoryId = "CAT-002-01",
        form = ProductForm.POWDER,
        mrp = BigDecimal("3499"),
        sellingPrice = BigDecimal("2799"),
        stockQuantity = 75,
        isInStock = true,
        rating = 4.5f,
        reviewCount = 678,
        isFeatured = true,
        isBestseller = false,
        imageUrl = "https://cdn.instameds.in/products/mt-celltech.jpg",
        flavors = listOf(
            Flavor("flv-1", "Fruit Punch", "#FF4500", null, true),
            Flavor("flv-2", "Grape", "#6B3FA0", null, true),
            Flavor("flv-3", "Orange", "#FF8C00", null, true)
        ),
        sizes = listOf(
            Size("sz-1", BigDecimal("1.4"), SizeUnit.KG, "3 lb", BigDecimal("2799"), BigDecimal("3499"), true, true)
        ),
        trustTier = TrustTier.ULTRA_PREMIUM,
        healthGoals = listOf("HG-001", "HG-003"),
        dietaryTags = emptyList(),
        countryOfOrigin = "USA"
    )

    val onBcaa5000 = Supplement(
        id = "ON-BC-001",
        sku = "ON-BC-001",
        name = "ON BCAA 5000",
        slug = "on-bcaa-5000-powder",
        shortDescription = "Branched Chain Amino Acids",
        description = "BCAA 5000 Powder provides 5g of BCAAs per serving in a 2:1:1 ratio. Supports muscle recovery and helps reduce muscle breakdown during intense training.",
        brandId = "BRD-001",
        categoryId = "CAT-002-02",
        form = ProductForm.POWDER,
        mrp = BigDecimal("2299"),
        sellingPrice = BigDecimal("1899"),
        stockQuantity = 120,
        isInStock = true,
        rating = 4.4f,
        reviewCount = 456,
        isFeatured = false,
        isBestseller = false,
        imageUrl = "https://cdn.instameds.in/products/on-bcaa.jpg",
        flavors = listOf(
            Flavor("flv-1", "Unflavored", null, null, true),
            Flavor("flv-2", "Fruit Punch", "#FF4500", null, true)
        ),
        sizes = listOf(
            Size("sz-1", BigDecimal("345"), SizeUnit.G, "345g (60 servings)", BigDecimal("1899"), BigDecimal("2299"), true, true)
        ),
        trustTier = TrustTier.ULTRA_PREMIUM,
        healthGoals = listOf("HG-001", "HG-009"),
        dietaryTags = listOf(DietaryTag.VEGETARIAN),
        countryOfOrigin = "USA"
    )

    // ==========================================================================
    // FAT BURNERS
    // ==========================================================================

    val muscleTechHydroxycut = Supplement(
        id = "MT-HX-001",
        sku = "MT-HX-001",
        name = "MuscleTech Hydroxycut",
        slug = "muscletech-hydroxycut-elite",
        shortDescription = "America's #1 Fat Burner",
        description = "Hydroxycut Elite features a scientifically researched key weight loss driver plus a clean sensory experience. Designed for extreme energy and weight loss support.",
        brandId = "BRD-005",
        categoryId = "CAT-004",
        form = ProductForm.CAPSULE,
        mrp = BigDecimal("2999"),
        sellingPrice = BigDecimal("2399"),
        stockQuantity = 90,
        isInStock = true,
        rating = 4.1f,
        reviewCount = 345,
        isFeatured = true,
        isBestseller = false,
        imageUrl = "https://cdn.instameds.in/products/mt-hydroxycut.jpg",
        sizes = listOf(
            Size("sz-1", BigDecimal("100"), SizeUnit.CAPSULES, "100 capsules", BigDecimal("2399"), BigDecimal("2999"), true, true)
        ),
        trustTier = TrustTier.ULTRA_PREMIUM,
        healthGoals = listOf("HG-002", "HG-003"),
        dietaryTags = emptyList(),
        countryOfOrigin = "USA"
    )

    val carbamideForteFatBurner = Supplement(
        id = "CF-FB-001",
        sku = "CF-FB-001",
        name = "Carbamide Forte Fat Burner",
        slug = "carbamide-forte-fat-burner",
        shortDescription = "Natural Fat Burner",
        description = "Natural fat burning formula with green tea extract, garcinia cambogia, and caffeine. Supports metabolism and helps with weight management naturally.",
        brandId = "BRD-003",
        categoryId = "CAT-004",
        form = ProductForm.CAPSULE,
        mrp = BigDecimal("899"),
        sellingPrice = BigDecimal("649"),
        stockQuantity = 400,
        isInStock = true,
        rating = 4.0f,
        reviewCount = 890,
        isFeatured = false,
        isBestseller = true,
        imageUrl = "https://cdn.instameds.in/products/cf-fatburner.jpg",
        sizes = listOf(
            Size("sz-1", BigDecimal("60"), SizeUnit.CAPSULES, "60 capsules", BigDecimal("649"), BigDecimal("899"), true, true),
            Size("sz-2", BigDecimal("120"), SizeUnit.CAPSULES, "120 capsules", BigDecimal("999"), BigDecimal("1399"), true, false)
        ),
        trustTier = TrustTier.VALUE,
        healthGoals = listOf("HG-002"),
        dietaryTags = listOf(DietaryTag.VEGETARIAN),
        countryOfOrigin = "India"
    )

    // ==========================================================================
    // OMEGA & FISH OIL
    // ==========================================================================

    val nowUltraOmega3 = Supplement(
        id = "NW-FO-001",
        sku = "NW-FO-001",
        name = "NOW Ultra Omega-3",
        slug = "now-ultra-omega3-180",
        shortDescription = "High EPA/DHA Fish Oil",
        description = "Ultra Omega-3 is a concentrated fish oil providing 750mg of EPA and DHA per softgel. Molecularly distilled for purity and freshness.",
        brandId = "BRD-002",
        categoryId = "CAT-007",
        form = ProductForm.SOFTGEL,
        mrp = BigDecimal("1999"),
        sellingPrice = BigDecimal("1599"),
        stockQuantity = 200,
        isInStock = true,
        rating = 4.6f,
        reviewCount = 678,
        isFeatured = false,
        isBestseller = true,
        imageUrl = "https://cdn.instameds.in/products/now-omega3.jpg",
        sizes = listOf(
            Size("sz-1", BigDecimal("90"), SizeUnit.SOFTGELS, "90 softgels", BigDecimal("999"), BigDecimal("1199"), true, false),
            Size("sz-2", BigDecimal("180"), SizeUnit.SOFTGELS, "180 softgels", BigDecimal("1599"), BigDecimal("1999"), true, true)
        ),
        trustTier = TrustTier.PREMIUM,
        healthGoals = listOf("HG-006", "HG-010"),
        dietaryTags = listOf(DietaryTag.GLUTEN_FREE),
        countryOfOrigin = "USA"
    )

    val carbamideForteFishOil = Supplement(
        id = "CF-FO-001",
        sku = "CF-FO-001",
        name = "Carbamide Forte Fish Oil",
        slug = "carbamide-forte-fish-oil",
        shortDescription = "Triple Strength Omega-3",
        description = "Triple strength fish oil with 1000mg Omega-3 per softgel. High EPA and DHA content for heart and brain health.",
        brandId = "BRD-003",
        categoryId = "CAT-007",
        form = ProductForm.SOFTGEL,
        mrp = BigDecimal("699"),
        sellingPrice = BigDecimal("499"),
        stockQuantity = 350,
        isInStock = true,
        rating = 4.3f,
        reviewCount = 1234,
        isFeatured = false,
        isBestseller = true,
        imageUrl = "https://cdn.instameds.in/products/cf-fishoil.jpg",
        sizes = listOf(
            Size("sz-1", BigDecimal("60"), SizeUnit.SOFTGELS, "60 softgels", BigDecimal("499"), BigDecimal("699"), true, true),
            Size("sz-2", BigDecimal("120"), SizeUnit.SOFTGELS, "120 softgels", BigDecimal("799"), BigDecimal("1099"), true, false)
        ),
        trustTier = TrustTier.VALUE,
        healthGoals = listOf("HG-006"),
        dietaryTags = emptyList(),
        countryOfOrigin = "India"
    )

    // ==========================================================================
    // BONE & JOINT
    // ==========================================================================

    val solgarMagnesiumCitrate = Supplement(
        id = "SG-MG-001",
        sku = "SG-MG-001",
        name = "Solgar Magnesium Citrate",
        slug = "solgar-magnesium-citrate",
        shortDescription = "Premium Magnesium",
        description = "Solgar Magnesium Citrate provides a highly absorbable form of magnesium for muscle, nerve, and bone support. Promotes energy metabolism and calcium absorption.",
        brandId = "BRD-009",
        categoryId = "CAT-008",
        form = ProductForm.TABLET,
        mrp = BigDecimal("1799"),
        sellingPrice = BigDecimal("1499"),
        stockQuantity = 150,
        isInStock = true,
        rating = 0f,
        reviewCount = 0,
        isFeatured = false,
        isBestseller = false,
        isNew = true,
        badges = listOf(ProductBadge(BadgeType.NEW_ARRIVAL, "NEW")),
        imageUrl = "https://cdn.instameds.in/products/solgar-magnesium.jpg",
        sizes = listOf(
            Size("sz-1", BigDecimal("60"), SizeUnit.TABLETS, "60 tablets", BigDecimal("999"), BigDecimal("1199"), true, false),
            Size("sz-2", BigDecimal("120"), SizeUnit.TABLETS, "120 tablets", BigDecimal("1499"), BigDecimal("1799"), true, true)
        ),
        trustTier = TrustTier.ULTRA_PREMIUM,
        healthGoals = listOf("HG-004", "HG-009"),
        dietaryTags = listOf(DietaryTag.VEGETARIAN, DietaryTag.GLUTEN_FREE),
        countryOfOrigin = "USA"
    )

    val nowCalciumMagnesium = Supplement(
        id = "NW-CM-001",
        sku = "NW-CM-001",
        name = "NOW Calcium & Magnesium",
        slug = "now-calcium-magnesium",
        shortDescription = "Bone Support Formula",
        description = "Calcium & Magnesium with Vitamin D-3 and Zinc for comprehensive bone support. Contains the right ratio of calcium to magnesium for optimal absorption.",
        brandId = "BRD-002",
        categoryId = "CAT-008",
        form = ProductForm.TABLET,
        mrp = BigDecimal("1299"),
        sellingPrice = BigDecimal("999"),
        stockQuantity = 180,
        isInStock = true,
        rating = 4.5f,
        reviewCount = 345,
        isFeatured = false,
        isBestseller = false,
        imageUrl = "https://cdn.instameds.in/products/now-calcium-mag.jpg",
        sizes = listOf(
            Size("sz-1", BigDecimal("120"), SizeUnit.TABLETS, "120 tablets", BigDecimal("999"), BigDecimal("1299"), true, true),
            Size("sz-2", BigDecimal("240"), SizeUnit.TABLETS, "240 tablets", BigDecimal("1699"), BigDecimal("2099"), true, false)
        ),
        trustTier = TrustTier.PREMIUM,
        healthGoals = listOf("HG-004"),
        dietaryTags = listOf(DietaryTag.VEGETARIAN),
        countryOfOrigin = "USA"
    )

    // ==========================================================================
    // BEAUTY & SKIN
    // ==========================================================================

    val swisseBiotin = Supplement(
        id = "SW-BT-001",
        sku = "SW-BT-001",
        name = "Swisse Beauty Biotin",
        slug = "swisse-beauty-biotin",
        shortDescription = "Hair, Skin & Nails",
        description = "Swisse Beauty Biotin provides 10000mcg of biotin per tablet to support healthy hair, skin, and nails. Premium Australian formula for beauty from within.",
        brandId = "BRD-008",
        categoryId = "CAT-010",
        form = ProductForm.TABLET,
        mrp = BigDecimal("1499"),
        sellingPrice = BigDecimal("1199"),
        stockQuantity = 0,
        isInStock = false,
        rating = 4.5f,
        reviewCount = 345,
        isFeatured = false,
        isBestseller = false,
        imageUrl = "https://cdn.instameds.in/products/swisse-biotin.jpg",
        sizes = listOf(
            Size("sz-1", BigDecimal("60"), SizeUnit.TABLETS, "60 tablets", BigDecimal("1199"), BigDecimal("1499"), false, true)
        ),
        trustTier = TrustTier.PREMIUM,
        healthGoals = listOf("HG-008"),
        dietaryTags = listOf(DietaryTag.VEGETARIAN),
        countryOfOrigin = "Australia"
    )

    val carbamideForteBiotin = Supplement(
        id = "CF-BT-001",
        sku = "CF-BT-001",
        name = "Carbamide Forte Biotin 10000mcg",
        slug = "carbamide-forte-biotin-10000",
        shortDescription = "Hair Growth Support",
        description = "High potency Biotin 10000mcg for healthy hair, skin, and nails. With added zinc and selenium for enhanced absorption and results.",
        brandId = "BRD-003",
        categoryId = "CAT-010",
        form = ProductForm.TABLET,
        mrp = BigDecimal("599"),
        sellingPrice = BigDecimal("449"),
        stockQuantity = 450,
        isInStock = true,
        rating = 4.2f,
        reviewCount = 2100,
        isFeatured = false,
        isBestseller = true,
        imageUrl = "https://cdn.instameds.in/products/cf-biotin.jpg",
        sizes = listOf(
            Size("sz-1", BigDecimal("60"), SizeUnit.TABLETS, "60 tablets", BigDecimal("449"), BigDecimal("599"), true, true),
            Size("sz-2", BigDecimal("120"), SizeUnit.TABLETS, "120 tablets", BigDecimal("749"), BigDecimal("999"), true, false)
        ),
        trustTier = TrustTier.VALUE,
        healthGoals = listOf("HG-008"),
        dietaryTags = listOf(DietaryTag.VEGETARIAN),
        countryOfOrigin = "India"
    )

    // ==========================================================================
    // LOW STOCK / LIMITED STOCK
    // ==========================================================================

    val dymatizeIso100Gourmet = Supplement(
        id = "DY-ISO-002",
        sku = "DY-ISO-002",
        name = "Dymatize ISO 100 Gourmet",
        slug = "dymatize-iso100-gourmet-chocolate",
        shortDescription = "Premium Gourmet Flavor",
        description = "ISO100 Gourmet Chocolate edition with premium cocoa and smooth taste. The ultimate indulgence in protein with only 1g of sugar.",
        brandId = "BRD-006",
        categoryId = "CAT-001-02",
        form = ProductForm.POWDER,
        mrp = BigDecimal("9999"),
        sellingPrice = BigDecimal("8499"),
        stockQuantity = 3,
        isInStock = true,
        lowStockThreshold = 10,
        rating = 4.8f,
        reviewCount = 234,
        isFeatured = false,
        isBestseller = false,
        badges = listOf(ProductBadge(BadgeType.LIMITED_STOCK, "Only 3 left!")),
        imageUrl = "https://cdn.instameds.in/products/dy-iso100-gourmet.jpg",
        flavors = listOf(
            Flavor("flv-1", "Gourmet Chocolate", "#3C1414", null, true)
        ),
        sizes = listOf(
            Size("sz-1", BigDecimal("2.27"), SizeUnit.KG, "5 lb", BigDecimal("8499"), BigDecimal("9999"), true, true)
        ),
        trustTier = TrustTier.ULTRA_PREMIUM,
        healthGoals = listOf("HG-001"),
        dietaryTags = listOf(DietaryTag.GLUTEN_FREE, DietaryTag.LACTOSE_FREE),
        countryOfOrigin = "USA"
    )

    // ==========================================================================
    // GUT HEALTH
    // ==========================================================================

    val nowProbiotics = Supplement(
        id = "NW-PB-001",
        sku = "NW-PB-001",
        name = "NOW Probiotic-10",
        slug = "now-probiotic-10",
        shortDescription = "10 Probiotic Strains",
        description = "Probiotic-10 provides 25 billion CFU with 10 probiotic strains for comprehensive digestive support. Supports healthy gut flora and immune function.",
        brandId = "BRD-002",
        categoryId = "CAT-009",
        form = ProductForm.CAPSULE,
        mrp = BigDecimal("1799"),
        sellingPrice = BigDecimal("1499"),
        stockQuantity = 140,
        isInStock = true,
        rating = 4.5f,
        reviewCount = 432,
        isFeatured = false,
        isBestseller = false,
        imageUrl = "https://cdn.instameds.in/products/now-probiotic.jpg",
        sizes = listOf(
            Size("sz-1", BigDecimal("50"), SizeUnit.CAPSULES, "50 capsules", BigDecimal("999"), BigDecimal("1199"), true, false),
            Size("sz-2", BigDecimal("100"), SizeUnit.CAPSULES, "100 capsules", BigDecimal("1499"), BigDecimal("1799"), true, true)
        ),
        trustTier = TrustTier.PREMIUM,
        healthGoals = listOf("HG-007", "HG-005"),
        dietaryTags = listOf(DietaryTag.VEGETARIAN, DietaryTag.GLUTEN_FREE),
        countryOfOrigin = "USA"
    )

    // ==========================================================================
    // IMMUNITY
    // ==========================================================================

    val nowZinc = Supplement(
        id = "NW-ZN-001",
        sku = "NW-ZN-001",
        name = "NOW Zinc 50mg",
        slug = "now-zinc-50mg",
        shortDescription = "Immune Support",
        description = "Zinc 50mg provides essential zinc for immune system support, protein synthesis, and wound healing. Vegetarian formula for daily zinc supplementation.",
        brandId = "BRD-002",
        categoryId = "CAT-005",
        form = ProductForm.TABLET,
        mrp = BigDecimal("799"),
        sellingPrice = BigDecimal("649"),
        stockQuantity = 280,
        isInStock = true,
        rating = 4.4f,
        reviewCount = 567,
        isFeatured = false,
        isBestseller = false,
        imageUrl = "https://cdn.instameds.in/products/now-zinc.jpg",
        sizes = listOf(
            Size("sz-1", BigDecimal("100"), SizeUnit.TABLETS, "100 tablets", BigDecimal("649"), BigDecimal("799"), true, true),
            Size("sz-2", BigDecimal("250"), SizeUnit.TABLETS, "250 tablets", BigDecimal("1199"), BigDecimal("1499"), true, false)
        ),
        trustTier = TrustTier.PREMIUM,
        healthGoals = listOf("HG-005", "HG-010"),
        dietaryTags = listOf(DietaryTag.VEGETARIAN, DietaryTag.GLUTEN_FREE),
        countryOfOrigin = "USA"
    )

    // ==========================================================================
    // HELPER FUNCTIONS
    // ==========================================================================

    private fun createWheyNutrition() = NutritionInfo(
        servingSize = "30.4g (1 scoop)",
        servingsPerContainer = 66,
        calories = NutrientValue("Calories", BigDecimal("120"), "kcal", null),
        protein = NutrientValue("Protein", BigDecimal("24"), "g", 48),
        carbohydrates = NutrientValue("Carbohydrates", BigDecimal("3"), "g", 1),
        fat = NutrientValue("Fat", BigDecimal("1.5"), "g", 2),
        fiber = NutrientValue("Fiber", BigDecimal("0"), "g", 0),
        sugar = NutrientValue("Sugar", BigDecimal("1"), "g", null),
        sodium = NutrientValue("Sodium", BigDecimal("50"), "mg", 2),
        additionalNutrients = listOf(
            NutrientValue("Cholesterol", BigDecimal("35"), "mg", 12),
            NutrientValue("Calcium", BigDecimal("130"), "mg", 10),
            NutrientValue("Iron", BigDecimal("0.5"), "mg", 3)
        )
    )

    // ==========================================================================
    // PRODUCT COLLECTIONS
    // ==========================================================================

    /**
     * Hero products for home page featured section
     */
    val heroProducts = listOf(
        onGoldStandardWhey,
        muscleTechNitroTech,
        dymatizeIso100,
        myProteinImpactWhey,
        onSeriousMass
    )

    /**
     * Vitamin products
     */
    val vitaminProducts = listOf(
        nowDailyVits,
        carbamideForteMulti,
        nowVitaminD3,
        tata1mgVitaminC
    )

    /**
     * Performance products (creatine, BCAAs, pre-workout)
     */
    val performanceProducts = listOf(
        onMicronizedCreatine,
        muscleTechCellTech,
        onBcaa5000
    )

    /**
     * Fat burner products
     */
    val fatBurnerProducts = listOf(
        muscleTechHydroxycut,
        carbamideForteFatBurner
    )

    /**
     * Omega & Fish Oil products
     */
    val omegaProducts = listOf(
        nowUltraOmega3,
        carbamideForteFishOil
    )

    /**
     * Bone & Joint products
     */
    val boneJointProducts = listOf(
        solgarMagnesiumCitrate,
        nowCalciumMagnesium
    )

    /**
     * Beauty & Skin products
     */
    val beautyProducts = listOf(
        swisseBiotin,
        carbamideForteBiotin
    )

    /**
     * Limited stock products
     */
    val limitedStockProducts = listOf(
        dymatizeIso100Gourmet
    )

    /**
     * New arrivals
     */
    val newArrivals = listOf(
        solgarMagnesiumCitrate
    )

    /**
     * Out of stock products
     */
    val outOfStockProducts = listOf(
        swisseBiotin
    )

    /**
     * Gut health products
     */
    val gutHealthProducts = listOf(
        nowProbiotics
    )

    /**
     * Immunity products
     */
    val immunityProducts = listOf(
        nowZinc,
        tata1mgVitaminC
    )

    /**
     * All products combined
     */
    val allProducts: List<Supplement> by lazy {
        (heroProducts + vitaminProducts + performanceProducts +
                fatBurnerProducts + omegaProducts + boneJointProducts +
                beautyProducts + limitedStockProducts + gutHealthProducts +
                immunityProducts).distinctBy { it.id }
    }

    /**
     * Featured products for home page
     */
    val featuredProducts: List<Supplement>
        get() = allProducts.filter { it.isFeatured }

    /**
     * Bestseller products
     */
    val bestsellers: List<Supplement>
        get() = allProducts.filter { it.isBestseller }

    /**
     * Get product by ID
     */
    fun getById(id: String): Supplement? = allProducts.find { it.id == id }

    /**
     * Get product by slug
     */
    fun getBySlug(slug: String): Supplement? = allProducts.find { it.slug == slug }

    /**
     * Get products by brand
     */
    fun getByBrand(brandId: String): List<Supplement> =
        allProducts.filter { it.brandId == brandId }

    /**
     * Get products by category
     */
    fun getByCategory(categoryId: String): List<Supplement> =
        allProducts.filter { it.categoryId == categoryId }

    /**
     * Get products by health goal
     */
    fun getByHealthGoal(goalId: String): List<Supplement> =
        allProducts.filter { it.healthGoals.contains(goalId) }
}
