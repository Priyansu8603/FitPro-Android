package com.example.fitpro.ui.category

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.fitpro.data.mock.MockCategories.categories
import com.example.fitpro.ui.components.TopBar
import com.example.fitpro.ui.theme.Divider


// --------------------
// SCREEN
// --------------------
@Composable
fun ExploreScreen(
    modifier: Modifier = Modifier,
    onBackClick: () -> Unit,
    onCategoryClick: (CategoryUi) -> Unit,
    onBrandClick: (BrandUi) -> Unit
) {

//    val categories = remember {
//        listOf(
//            CategoryUi("1", "Proteins", "https://res.cloudinary.com/dlnz6ukow/image/upload/v1768906491/ChatGPT_Image_Jan_20_2026_04_24_18_PM_wvozoe.png"),
//            CategoryUi("2", "Vitamins", "https://res.cloudinary.com/dlnz6ukow/image/upload/v1768906491/ChatGPT_Image_Jan_20_2026_04_24_18_PM_wvozoe.png"),
//            CategoryUi("3", "Pre-Workout", "https://res.cloudinary.com/dlnz6ukow/image/upload/v1768906491/ChatGPT_Image_Jan_20_2026_04_24_18_PM_wvozoe.png"),
//            CategoryUi("4", "Fat Burners", "https://res.cloudinary.com/dlnz6ukow/image/upload/v1768906491/ChatGPT_Image_Jan_20_2026_04_24_18_PM_wvozoe.png"),
//            CategoryUi("5", "Immunity", "https://res.cloudinary.com/dlnz6ukow/image/upload/v1768906491/ChatGPT_Image_Jan_20_2026_04_24_18_PM_wvozoe.png"),
//            CategoryUi("6", "Wellness", "https://res.cloudinary.com/dlnz6ukow/image/upload/v1768906491/ChatGPT_Image_Jan_20_2026_04_24_18_PM_wvozoe.png"),
//            CategoryUi("7", "Mass Gainer", "https://res.cloudinary.com/dlnz6ukow/image/upload/v1768906491/ChatGPT_Image_Jan_20_2026_04_24_18_PM_wvozoe.png"),
//            CategoryUi("8", "Omega 3", "https://res.cloudinary.com/dlnz6ukow/image/upload/v1768906491/ChatGPT_Image_Jan_20_2026_04_24_18_PM_wvozoe.png"),
//            CategoryUi("9", "Creatine", "https://res.cloudinary.com/dlnz6ukow/image/upload/v1768906491/ChatGPT_Image_Jan_20_2026_04_24_18_PM_wvozoe.png"),
//            CategoryUi("10", "BCAA", "https://res.cloudinary.com/dlnz6ukow/image/upload/v1768906491/ChatGPT_Image_Jan_20_2026_04_24_18_PM_wvozoe.png"),
//            CategoryUi("11", "ZMA", "https://res.cloudinary.com/dlnz6ukow/image/upload/v1768906491/ChatGPT_Image_Jan_20_2026_04_24_18_PM_wvozoe.png"),
//            CategoryUi("12", "ZMA", "https://res.cloudinary.com/dlnz6ukow/image/upload/v1768906491/ChatGPT_Image_Jan_20_2026_04_24_18_PM_wvozoe.png")
//
//        )
//    }

    val brand = remember {
        listOf(
            BrandUi("1",  "https://res.cloudinary.com/dlnz6ukow/image/upload/v1768906491/ChatGPT_Image_Jan_20_2026_04_24_18_PM_wvozoe.png"),
            BrandUi("2","https://res.cloudinary.com/dlnz6ukow/image/upload/v1768906491/ChatGPT_Image_Jan_20_2026_04_24_18_PM_wvozoe.png"),
            BrandUi("3",  "https://res.cloudinary.com/dlnz6ukow/image/upload/v1768906491/ChatGPT_Image_Jan_20_2026_04_24_18_PM_wvozoe.png"),
            BrandUi("4",  "https://res.cloudinary.com/dlnz6ukow/image/upload/v1768906491/ChatGPT_Image_Jan_20_2026_04_24_18_PM_wvozoe.png"),
            BrandUi("5", "https://res.cloudinary.com/dlnz6ukow/image/upload/v1768906491/ChatGPT_Image_Jan_20_2026_04_24_18_PM_wvozoe.png"),
            BrandUi("6", "https://res.cloudinary.com/dlnz6ukow/image/upload/v1768906491/ChatGPT_Image_Jan_20_2026_04_24_18_PM_wvozoe.png"),
            BrandUi("7", "https://res.cloudinary.com/dlnz6ukow/image/upload/v1768906491/ChatGPT_Image_Jan_20_2026_04_24_18_PM_wvozoe.png"),
            BrandUi("8",  "https://res.cloudinary.com/dlnz6ukow/image/upload/v1768906491/ChatGPT_Image_Jan_20_2026_04_24_18_PM_wvozoe.png"),
            BrandUi("9", "https://res.cloudinary.com/dlnz6ukow/image/upload/v1768906491/ChatGPT_Image_Jan_20_2026_04_24_18_PM_wvozoe.png"),
            BrandUi("10", "https://res.cloudinary.com/dlnz6ukow/image/upload/v1768906491/ChatGPT_Image_Jan_20_2026_04_24_18_PM_wvozoe.png"),
            BrandUi("11", "https://res.cloudinary.com/dlnz6ukow/image/upload/v1768906491/ChatGPT_Image_Jan_20_2026_04_24_18_PM_wvozoe.png")
        )
    }


    Scaffold(
        topBar = {
            TopBar("Explore") {
                onBackClick()
            }
        }
    ) { innerPadding ->

        LazyVerticalGrid(
            columns = GridCells.Fixed(12), // Use 12 for perfect math divisibility
            modifier = modifier
                .fillMaxSize()
                .background(Color(0xFFF7F8FA))
                .padding(innerPadding),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp , bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            // -----------------------
            // BRANDS SECTION
            // -----------------------
            item(span = { GridItemSpan(12) }) {
                SectionHeader("Shop By Brands")
            }

            val brandTotal = brand.size
            val brandRemainder = brandTotal % 3 // Max 3 items per row (span 4 each)

            brand.forEachIndexed { index, brandItem ->
                // Check if we are at the very start of the last row
                if (brandRemainder != 0 && index == brandTotal - brandRemainder) {
                    if (brandRemainder == 1) {
                        // One item left: need 4 units of space on the left to center the 4-unit card
                        item(span = { GridItemSpan(4) }) { Spacer(Modifier) }
                    } else if (brandRemainder == 2) {
                        // Two items left: each is 4 units (total 8). Need 2 units on left to center
                        item(span = { GridItemSpan(2) }) { Spacer(Modifier) }
                    }
                }

                item(span = { GridItemSpan(4) }) {
                    BrandCard(
                        brandUi = brandItem,
                        onClick = { onBrandClick(brandItem) }
                    )
                }
            }

            item(span = { GridItemSpan(12) }) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 14.dp)
                ) {
                    Divider(
                        color = Divider,
                        thickness = 5.dp,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            // -----------------------
            // CATEGORY SECTION
            // -----------------------
            item(span = { GridItemSpan(12) }) {
                SectionHeader("Shop By Categories")
            }

            val catTotal = categories.size
            val catRemainder = catTotal % 2 // Max 2 items per row (span 6 each)

            categories.forEachIndexed { index, categoryItem ->
                // Check if we are at the start of the last row
                if (catRemainder != 0 && index == catTotal - catRemainder) {
                    // One item left: It is 6 units wide. To center in 12 units, we need 3 units offset.
                    item(span = { GridItemSpan(3) }) { Spacer(Modifier) }
                }

                item(span = { GridItemSpan(6) }) {
//                    CategoryCard(
//                        category = categoryItem,
//                        onClick = { onCategoryClick(categoryItem) }
//                    )
                }
            }

            // Add extra padding at the bottom so the last item doesn't touch the edge
            item(span = { GridItemSpan(12) }) {
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}

// --------------------
// CARD
// --------------------
@Composable
fun CategoryCard(
    category: CategoryUi,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(18.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {

        Column(
            modifier = Modifier.background(Color.White)
        ) {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1.1f)
            ) {

                AsyncImage(
                    model = category.imageUrl,
                    contentDescription = category.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color.Transparent,
                                    Color.Black.copy(alpha = 0.35f)
                                )
                            )
                        )
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = category.name,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.SemiBold,
                    fontFamily = FontFamily(Font(R.font.poppins_semibold))
                ),
                color = Color.Black,
                modifier = Modifier
                    .padding(horizontal = 12.dp, vertical = 6.dp)
                    .align(Alignment.CenterHorizontally)
            )

            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
fun BrandCard(
    brandUi: BrandUi,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(2.5.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(18.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {

        Column(
            modifier = Modifier.background(Color.White)
        ) {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1.1f)
            ) {

                AsyncImage(
                    model = brandUi.imageUrl,
                    contentDescription = "brand",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color.Transparent,
                                    Color.Black.copy(alpha = 0.35f)
                                )
                            )
                        )
                )
            }
        }
    }
}

@Composable
fun SectionHeader(title: String) {
    Text(
        text = title,
        fontWeight = FontWeight.Bold,
        fontSize = 18.sp,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    )
}

