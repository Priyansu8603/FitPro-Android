package com.example.fitpro.ui.catalog

import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.example.fitpro.domain.models.ProductDetailModel
import com.example.fitpro.ui.components.TopBar
import com.example.fitpro.ui.theme.Primary
import com.example.fitpro.viewmodel.ProductDetailViewModel
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductDetailScreen(
    productDetailViewModel : ProductDetailViewModel = hiltViewModel(),
    modifier: Modifier = Modifier,
    productId: String,
    onNavigateBack: () -> Unit = {},
    onNavigateToCart: () -> Unit = {},
) {
    var showCartBar by remember { mutableStateOf(false) }
    val state by productDetailViewModel.state.collectAsState()
    val context = LocalContext.current

    LaunchedEffect(productId) {
        productDetailViewModel.loadProduct(productId)
    }
    LaunchedEffect(Unit) {
        productDetailViewModel.event.collect { event ->
            when (event) {

                is ProductDetailUiEvent.ShowMessage -> {
                    Toast.makeText(context, event.message, Toast.LENGTH_SHORT).show()
                }

                ProductDetailUiEvent.AddedToCart -> {
                    showCartBar = true
                    delay(6000)
                    showCartBar = false
                }

                ProductDetailUiEvent.NavigateToCart -> {
                    onNavigateToCart()
                }
            }
        }
    }


    Box(modifier = Modifier.fillMaxSize()) {
        Scaffold(
            topBar = {
                TopBar("Product Details") { onNavigateBack() }
            }
        ) { paddingValues ->

            when {
                state.isLoading -> {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                }

                state.error != null -> {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(state.error ?: "Error")
                    }
                }

                state.product != null -> {
                    ProductDetailContent(
                        product = state.product?:error("Product not found"),
                        onAddToCart = {
                            productDetailViewModel.addToCart()
                        },
                        modifier = Modifier.padding(paddingValues)
                    )
                }
            }
        }
        AnimatedVisibility(
            visible = showCartBar,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 60.dp),
            enter = slideInVertically(
                initialOffsetY = { it },
                animationSpec = tween(400)
            ) + fadeIn(),
            exit = slideOutVertically(
                targetOffsetY = { it },
                animationSpec = tween(400)
            ) + fadeOut()
        ) {

            ViewCartFloatingBar(
                onClick = {
                    showCartBar = false
                    onNavigateToCart()
                }
            )
        }
    }
}


@Composable
fun ViewCartFloatingBar(
    onClick: () -> Unit
) {

    Surface(
        shape = RoundedCornerShape(50),
        color = Primary,
        shadowElevation = 20.dp,
        modifier = Modifier
            .padding(horizontal = 24.dp, vertical = 8.dp)
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Icon(
                imageVector = Icons.Default.ShoppingCart,
                contentDescription = null,
                tint = Color.White
            )

            Spacer(Modifier.width(12.dp))

            Column {

                Text(
                    text = "View cart",
                    color = Color.White,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Spacer(Modifier.width(16.dp))

            Icon(
                imageVector = Icons.Default.ArrowForward,
                contentDescription = null,
                tint = Color.White
            )
        }
    }
}

@Composable
private fun ProductDetailContent(
    product: ProductDetailModel,
    onAddToCart: () -> Unit,
    modifier: Modifier = Modifier
) {

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        Spacer(Modifier.height(12.dp))

        ProductImagePager(
            images = product.images
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            // Product Name
            Text(
                text = product.name,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Manufacturer
            Text(
                text = "by ${product.manufacturerName}",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Price Section
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "₹${product.sellingPrice}",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )

                Spacer(modifier = Modifier.width(12.dp))

                product.mrp?.let { mrp ->
                    Text(
                        text = "MRP ₹$mrp",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.Gray,
                        textDecoration = androidx.compose.ui.text.style.TextDecoration.LineThrough
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                // Discount Badge
                product.discountPercent?.toDouble()?.let { discount ->
                    if (discount > 0) {
                        Surface(
                            color = Color(0xFF4CAF50),
                            shape = RoundedCornerShape(4.dp)
                        ) {
                            Text(
                                text = "${discount.toInt()}% OFF",
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                color = Color.White,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

//            // Prescription & Schedule X Badges
//            Row(
//                modifier = Modifier.fillMaxWidth(),
//                horizontalArrangement = Arrangement.Start
//            ) {
//                if (product.warnings?.isNotEmpty() == true) {
//                    Surface(
//                        color = Color(0xFFFFA726),
//                        shape = RoundedCornerShape(8.dp),
//                        modifier = Modifier.padding(end = 8.dp)
//                    ) {
//                        Text(
//                            text = "⚕ Prescription Required",
//                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
//                            color = Color.White,
//                            style = MaterialTheme.typography.labelMedium,
//                            fontWeight = FontWeight.Bold
//                        )
//                    }
//                }
//
//                if (product.scheduleX) {
//                    Surface(
//                        color = Color(0xFFE53935),
//                        shape = RoundedCornerShape(8.dp)
//                    ) {
//                        Text(
//                            text = "🚨 Schedule X - Pickup Only",
//                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
//                            color = Color.White,
//                            style = MaterialTheme.typography.labelMedium,
//                            fontWeight = FontWeight.Bold
//                        )
//                    }
//                }
//            }

            Spacer(modifier = Modifier.height(24.dp))

            // Description Section
            product.description?.let { description ->
                Text(
                    text = "Description",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.DarkGray
                )

                Spacer(modifier = Modifier.height(24.dp))
            }

            // Product Details Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "Product Details",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    ProductDetailRow("Manufacturer", product.manufacturerName?:"Unknown")
                    ProductDetailRow("Stock Status", if (product.isInStock == true) "In Stock" else "Out of Stock")
                    ProductDetailRow("Marketer Name", product.marketerName?:"")
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Add to Cart Button
            Button(
                onClick = onAddToCart,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                enabled = product.isInStock?:false,
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Text(
                    text = if (product?.isInStock==true) "Add to Cart" else "Out of Stock",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily(Font(R.font.poppins_semibold))
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun ProductDetailRow(
    label: String,
    value: String,
    valueColor: Color = Color.DarkGray
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = Color.Gray
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Medium,
            color = valueColor
        )
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun ProductImagePager(
    images: List<String>,
    modifier: Modifier = Modifier
) {
    val pagerState = rememberPagerState { images.size }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(300.dp)
    ) {
        HorizontalPager (
            state = pagerState,
            modifier = Modifier.fillMaxSize()
        ) { page ->
            AsyncImage(
                model = images[page],
                contentDescription = "Product Image",
                modifier = Modifier
                    .fillMaxSize()
                    .padding(10.dp),
                contentScale = ContentScale.Fit
            )
        }
21
        // 🔵 Dots Indicator
        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 12.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            repeat(images.size) { index ->
                val isSelected = pagerState.currentPage == index
                Box(
                    modifier = Modifier
                        .padding(4.dp)
                        .size(if (isSelected) 8.dp else 6.dp)
                        .background(
                            color = if (isSelected)
                                MaterialTheme.colorScheme.primary
                            else
                                Color.LightGray,
                            shape = RoundedCornerShape(50)
                        )
                )
            }
        }
    }
}

