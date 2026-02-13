package com.example.fitpro.ui.search

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.fitpro.data.network.dto.*
import com.example.fitpro.data.network.dto.productDto.Brand
import com.example.fitpro.data.network.dto.productDto.TrustTier
import com.example.fitpro.ui.components.*
import com.example.fitpro.ui.theme.*
import com.example.fitpro.viewmodel.ProductViewModel
import java.math.BigDecimal

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(
    onNavigateToSearch: () -> Unit = {},
    onNavigateToProductDetail: (String) -> Unit = {},
    onNavigateToNotifications: () -> Unit = {},
    viewModel: ProductViewModel? = null
) {
    var selectedNavItem by remember { mutableStateOf<BottomNavItem>(BottomNavItem.Home) }
    var searchQuery by remember { mutableStateOf("") }

    val sampleData = remember { getSampleData() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            "InstaMeds",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "Premium Supplements",
                            style = MaterialTheme.typography.labelSmall,
                            color = TextOnPrimary.copy(alpha = 0.8f)
                        )
                    }
                },
                actions = {
                    IconButton(onClick = onNavigateToNotifications) {
                        Icon(Icons.Outlined.Notifications, "Notifications")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Primary,
                    titleContentColor = TextOnPrimary,
                    actionIconContentColor = TextOnPrimary
                )
            )
        },
        bottomBar = {
            BottomNavBar(
                selectedItem = selectedNavItem,
                cartItemCount = 3,
                onItemSelected = { selectedNavItem = it }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(Background),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            // Search Bar
            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    placeholder = { Text("Search supplements, brands...") },
                    leadingIcon = { Icon(Icons.Default.Search, "Search") },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Primary,
                        unfocusedBorderColor = Border,
                        unfocusedContainerColor = Surface,
                        focusedContainerColor = Surface
                    )
                )
            }

            // Hero Banner
            item {
                HeroBanner(
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }

            // Shop by Goal Section
            item {
                Spacer(modifier = Modifier.height(24.dp))
                SectionHeader(title = "Shop by Goal", onSeeAllClick = {})
                Spacer(modifier = Modifier.height(12.dp))
                GoalsRow(goals = sampleData.healthGoals)
            }

            // Categories Section
            item {
                Spacer(modifier = Modifier.height(24.dp))
                SectionHeader(title = "Categories", onSeeAllClick = {})
                Spacer(modifier = Modifier.height(12.dp))
                CategoriesRow(categories = sampleData.categories)
            }

            // Top Brands Section
            item {
                Spacer(modifier = Modifier.height(24.dp))
                SectionHeader(title = "Top Brands", onSeeAllClick = {})
                Spacer(modifier = Modifier.height(12.dp))
                BrandsRow(brands = sampleData.brands)
            }

            // Best Sellers Section
            item {
                Spacer(modifier = Modifier.height(24.dp))
                SectionHeader(title = "Best Sellers", onSeeAllClick = {})
                Spacer(modifier = Modifier.height(12.dp))
            }

            // Product Grid (2 columns)
            items(sampleData.supplements.chunked(2)) { rowProducts ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    rowProducts.forEach { supplement ->
                        val brandName = sampleData.brands.find { it.id == supplement.brandId }?.name ?: ""
                        ProductCard(
                            product = supplement,
                            onProductClick = { onNavigateToProductDetail(supplement.id) },
                            onAddToCart = { /* Add to cart */ },
                            modifier = Modifier.weight(1f),
                            variant = ProductCardVariant.GRID,
                            brandName = brandName
                        )
                    }
                    if (rowProducts.size == 1) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
            }

            // Trust Badges Section
            item {
                Spacer(modifier = Modifier.height(16.dp))
                TrustBadgesSection()
            }
        }
    }
}

@Composable
private fun HeroBanner(modifier: Modifier = Modifier) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(160.dp),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(Primary, PrimaryLight)
                    )
                )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    modifier = Modifier.weight(0.6f)
                ) {
                    Text(
                        text = "FLAT 30% OFF",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "On Premium Proteins",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(alpha = 0.9f)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Button(
                        onClick = { },
                        colors = ButtonDefaults.buttonColors(containerColor = Accent),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text("Shop Now", fontWeight = FontWeight.Bold)
                    }
                }
                Box(
                    modifier = Modifier
                        .weight(0.4f)
                        .fillMaxHeight(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "30%",
                        style = MaterialTheme.typography.displayLarge,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White.copy(alpha = 0.3f),
                        fontSize = 72.sp
                    )
                }
            }
        }
    }
}

@Composable
private fun GoalsRow(goals: List<HealthGoal>) {
    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(goals) { goal ->
            GoalCard(goal = goal)
        }
    }
}

@Composable
private fun GoalCard(goal: HealthGoal) {
    val goalColor = when (goal.slug) {
        "muscle-gain" -> GoalColors.MuscleGain
        "weight-loss" -> GoalColors.WeightLoss
        "energy" -> GoalColors.Energy
        else -> GoalColors.Wellness
    }

    Card(
        modifier = Modifier
            .width(100.dp)
            .clickable { },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Surface)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(goalColor.copy(alpha = 0.15f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = goal.iconEmoji ?: "🎯",
                    fontSize = 24.sp
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = goal.name,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.Center,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun CategoriesRow(categories: List<Category>) {
    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(categories) { category ->
            CategoryCard(category = category)
        }
    }
}

@Composable
private fun CategoryCard(category: Category) {
    Card(
        modifier = Modifier
            .width(90.dp)
            .clickable { },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Surface)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(SurfaceVariant, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = category.iconEmoji ?: "💊",
                    fontSize = 24.sp
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = category.name,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.Center,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun BrandsRow(brands: List<Brand>) {
    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(brands) { brand ->
            BrandCard(brand = brand)
        }
    }
}

@Composable
private fun BrandCard(brand: Brand) {
    Card(
        modifier = Modifier
            .width(100.dp)
            .clickable { },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Surface)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .background(SurfaceVariant, RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                if (brand.logoUrl != null) {
                    AsyncImage(
                        model = brand.logoUrl,
                        contentDescription = brand.name,
                        modifier = Modifier.size(40.dp),
                        contentScale = ContentScale.Fit
                    )
                } else {
                    Text(
                        text = brand.name.take(2).uppercase(),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Primary
                    )
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = brand.name,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            if (brand.trustTier == TrustTier.ULTRA_PREMIUM) {
                Text(
                    text = "Premium",
                    style = MaterialTheme.typography.labelSmall,
                    color = BadgeColors.Premium,
                    fontSize = 10.sp
                )
            }
        }
    }
}

@Composable
private fun TrustBadgesSection() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = TrustColors.AuthenticBg)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            TrustBadge(icon = "✓", label = "100% Authentic", color = TrustColors.Authentic)
            TrustBadge(icon = "🛡️", label = "FSSAI Certified", color = TrustColors.FSSAI)
            TrustBadge(icon = "⚡", label = "Fast Delivery", color = Accent)
        }
    }
}

@Composable
private fun TrustBadge(icon: String, label: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .background(color.copy(alpha = 0.15f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(text = icon, fontSize = 18.sp)
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Medium,
            color = TextPrimary
        )
    }
}

// Sample Data Container
private data class SampleData(
    val supplements: List<Supplement>,
    val categories: List<Category>,
    val brands: List<Brand>,
    val healthGoals: List<HealthGoal>
)

private fun getSampleData(): SampleData {
    val brands = listOf(
        Brand(
            id = "1",
            name = "Optimum Nutrition",
            slug = "optimum-nutrition",
            trustTier = TrustTier.ULTRA_PREMIUM,
            productCount = 45
        ),
        Brand(
            id = "2",
            name = "MuscleBlaze",
            slug = "muscleblaze",
            trustTier = TrustTier.PREMIUM,
            productCount = 85
        ),
        Brand(
            id = "3",
            name = "Myprotein",
            slug = "myprotein",
            trustTier = TrustTier.PREMIUM,
            productCount = 200
        ),
        Brand(
            id = "4",
            name = "Dymatize",
            slug = "dymatize",
            trustTier = TrustTier.ULTRA_PREMIUM,
            productCount = 35
        ),
        Brand(
            id = "5",
            name = "MuscleTech",
            slug = "muscletech",
            trustTier = TrustTier.PREMIUM,
            productCount = 55
        ),
        Brand(
            id = "6",
            name = "BSN",
            slug = "bsn",
            trustTier = TrustTier.PREMIUM,
            productCount = 40
        )
    )

    val categories = listOf(
        Category(id = "1", name = "Protein", slug = "protein", iconEmoji = "💪", productCount = 120),
        Category(id = "2", name = "Pre-Workout", slug = "pre-workout", iconEmoji = "⚡", productCount = 38),
        Category(id = "3", name = "Vitamins", slug = "vitamins", iconEmoji = "💊", productCount = 85),
        Category(id = "4", name = "Gainers", slug = "gainers", iconEmoji = "🏋️", productCount = 25),
        Category(id = "5", name = "BCAAs", slug = "bcaas", iconEmoji = "🧬", productCount = 45),
        Category(id = "6", name = "Fish Oil", slug = "fish-oil", iconEmoji = "🐟", productCount = 30)
    )

    val healthGoals = listOf(
        HealthGoal(id = "1", name = "Muscle Gain", slug = "muscle-gain", iconEmoji = "💪", productCount = 150),
        HealthGoal(id = "2", name = "Weight Loss", slug = "weight-loss", iconEmoji = "🔥", productCount = 85),
        HealthGoal(id = "3", name = "Energy", slug = "energy", iconEmoji = "⚡", productCount = 60),
        HealthGoal(id = "4", name = "Wellness", slug = "wellness", iconEmoji = "🧘", productCount = 120),
        HealthGoal(id = "5", name = "Joint Health", slug = "joint-health", iconEmoji = "🦴", productCount = 40),
        HealthGoal(id = "6", name = "Sleep", slug = "sleep", iconEmoji = "😴", productCount = 25)
    )

    val supplements = listOf(
        Supplement(
            id = "1",
            sku = "ON-GS-001",
            name = "Gold Standard 100% Whey",
            slug = "gold-standard-whey",
            mrp = BigDecimal("7499"),
            sellingPrice = BigDecimal("5999"),
            categoryId = "1",
            brandId = "1",
            form = ProductForm.POWDER,
            dietaryTags = listOf(DietaryTag.GLUTEN_FREE),
            flavors = listOf(
                Flavor(id = "1", name = "Double Rich Chocolate"),
                Flavor(id = "2", name = "Vanilla Ice Cream")
            ),
            sizes = listOf(
                Size(id = "1", value = BigDecimal("2"), unit = SizeUnit.KG, displayName = "2 kg", price = BigDecimal("5999"), mrp = BigDecimal("7499"))
            ),
            stockQuantity = 50,
            isInStock = true,
            rating = 4.8f,
            reviewCount = 12500,
            healthGoals = listOf("1"),
            isBestseller = true
        ),
        Supplement(
            id = "2",
            sku = "MB-BW-001",
            name = "Biozyme Performance Whey",
            slug = "biozyme-whey",
            mrp = BigDecimal("3999"),
            sellingPrice = BigDecimal("2999"),
            categoryId = "1",
            brandId = "2",
            form = ProductForm.POWDER,
            dietaryTags = listOf(DietaryTag.VEGETARIAN),
            flavors = listOf(Flavor(id = "1", name = "Rich Chocolate")),
            sizes = listOf(
                Size(id = "1", value = BigDecimal("1"), unit = SizeUnit.KG, displayName = "1 kg", price = BigDecimal("2999"), mrp = BigDecimal("3999"))
            ),
            stockQuantity = 100,
            isInStock = true,
            rating = 4.5f,
            reviewCount = 8700,
            healthGoals = listOf("1")
        ),
        Supplement(
            id = "3",
            sku = "MP-IW-001",
            name = "Impact Whey Protein",
            slug = "impact-whey",
            mrp = BigDecimal("3299"),
            sellingPrice = BigDecimal("2499"),
            categoryId = "1",
            brandId = "3",
            form = ProductForm.POWDER,
            dietaryTags = listOf(DietaryTag.VEGETARIAN, DietaryTag.GLUTEN_FREE),
            flavors = listOf(
                Flavor(id = "1", name = "Chocolate Brownie"),
                Flavor(id = "2", name = "Salted Caramel")
            ),
            sizes = listOf(
                Size(id = "1", value = BigDecimal("1"), unit = SizeUnit.KG, displayName = "1 kg", price = BigDecimal("2499"), mrp = BigDecimal("3299"))
            ),
            stockQuantity = 75,
            isInStock = true,
            rating = 4.6f,
            reviewCount = 5600,
            healthGoals = listOf("1", "2")
        ),
        Supplement(
            id = "4",
            sku = "DY-ISO-001",
            name = "ISO100 Hydrolyzed",
            slug = "iso100-hydrolyzed",
            mrp = BigDecimal("7999"),
            sellingPrice = BigDecimal("6499"),
            categoryId = "1",
            brandId = "4",
            form = ProductForm.POWDER,
            dietaryTags = listOf(DietaryTag.GLUTEN_FREE, DietaryTag.SUGAR_FREE),
            flavors = listOf(Flavor(id = "1", name = "Gourmet Chocolate")),
            sizes = listOf(
                Size(id = "1", value = BigDecimal("1.36"), unit = SizeUnit.KG, displayName = "1.36 kg (3 lb)", price = BigDecimal("6499"), mrp = BigDecimal("7999"))
            ),
            stockQuantity = 30,
            isInStock = true,
            rating = 4.9f,
            reviewCount = 3200,
            healthGoals = listOf("1"),
            trustTier = TrustTier.ULTRA_PREMIUM
        )
    )

    return SampleData(supplements, categories, brands, healthGoals)
}
