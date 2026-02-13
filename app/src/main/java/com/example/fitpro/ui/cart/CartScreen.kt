package com.example.fitpro.ui.cart

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.fitpro.domain.models.CartItemModel
import com.example.fitpro.domain.models.CartModel
import com.example.fitpro.ui.components.TopBar
import com.example.fitpro.ui.theme.*
import com.example.fitpro.viewmodel.CartViewModel

@Composable
fun CartScreen(
    onCheckoutClick: () -> Unit,
    viewModel: CartViewModel = hiltViewModel(),
    onBackClick: () -> Unit
    ) {

    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        viewModel.event.collect { event ->
            when (event) {
                is CartEvent.ShowMessage ->
                    Toast.makeText(context, event.message, Toast.LENGTH_SHORT).show()

                CartEvent.CartCleared ->
                    Toast.makeText(context, "Cart cleared", Toast.LENGTH_SHORT).show()

                is CartEvent.NavigateToCheckout ->
                    onCheckoutClick()
            }
        }
    }

    Scaffold(
        topBar = {
            TopBar(
                title = "Cart",
                onBackClick = onBackClick
            )
        },
        bottomBar = {

            when {
                state.isLoading -> {
                    CartBottomBarShimmer()
                }

                state.cart != null -> {
                    CartBottomBar(
                        totalAmount = state.cart!!.subtotal,
                        onPayNowClick = onCheckoutClick
                    )
                }
            }
        }
    ) { paddingValues ->

        when {

            state.isLoading -> {
                CartScreenShimmer(modifier = Modifier.padding(paddingValues))
            }

            state.cart == null || state.cart?.items?.isEmpty() == true -> {
                EmptyCartView(
                    modifier = Modifier.padding(paddingValues)
                )
            }

            else -> {

                val cart = state.cart!!

                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                        .padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 16.dp)
                ) {
                    items(cart.items, key = { it.id }) { item ->
                        CartItemCard(
                            item = item,
                            onQuantityChange = { qty ->
                                viewModel.updateQuantity(item.id, qty)
                            },
                            onRemove = {
                                viewModel.removeItem(item.id)
                            }
                        )
                    }

                    item {
                        ViewCouponSection {
                            // Navigate to coupons
                        }
                    }

                    item {
                        BillingDetailsCard(cart)
                    }

                    item {
                        SavingsBanner(277.00)
                    }
                    item {
                        PurchaseProtectionSection()
                    }
                }
            }
        }
    }
}

@Composable
fun CartItemCard(
    item: CartItemModel,
    onQuantityChange: (Int) -> Unit,
    onRemove: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp)
    ) {

        Row(
            verticalAlignment = Alignment.Top
        ) {

            AsyncImage(
                model = "https://res.cloudinary.com/dlnz6ukow/image/upload/v1768906491/ChatGPT_Image_Jan_20_2026_04_24_18_PM_wvozoe.png",
                contentDescription = item.productName,
                modifier = Modifier
                    .size(90.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(SurfaceVariant),
                contentScale = ContentScale.Fit
            )

            Spacer(Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Row(
                    verticalAlignment = Alignment.Top
                ) {

                    Text(
                        text = item.productName,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.weight(1f),
                        maxLines = 2
                    )

                    IconButton(
                        onClick = onRemove
                    ) {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = null,
                            tint = Color.Red
                        )
                    }
                }

                Spacer(Modifier.height(6.dp))

                Text(
                    text = "₹${item.lineTotal}",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )

                Spacer(Modifier.height(8.dp))

                // 🔥 Quantity Selector Updated
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .background(SurfaceVariant, RoundedCornerShape(8.dp))
                        .padding(horizontal = 6.dp, vertical = 4.dp)
                ) {

                    IconButton(
                        onClick = {
                            if (item.quantity == 1) {
                                onRemove()
                            } else {
                                onQuantityChange(item.quantity - 1)
                            }
                        },
                        modifier = Modifier.size(30.dp)
                    ) {
                        Icon(
                            imageVector = if (item.quantity == 1)
                                Icons.Default.Delete
                            else
                                Icons.Default.Remove,
                            contentDescription = null,
                            tint = Primary
                        )
                    }

                    Box(
                        modifier = Modifier.width(36.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = item.quantity.toString(),
                            fontWeight = FontWeight.Medium
                        )
                    }

                    IconButton(
                        onClick = { onQuantityChange(item.quantity + 1) },
                        modifier = Modifier.size(30.dp)
                    ) {
                        Icon(
                            Icons.Default.Add,
                            contentDescription = null,
                            tint = Primary
                        )
                    }
                }
            }
        }

        Spacer(Modifier.height(12.dp))
        Divider()
    }
}

@Composable
fun ViewCouponSection(onClick: () -> Unit) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        tonalElevation = 1.dp,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp)
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "View Coupons",
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.weight(1f)
            )
            Icon(Icons.Default.ArrowForward, contentDescription = null)
        }
    }
}

@Composable
fun BillingDetailsCard(cart: CartModel) {

    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFE0E0E0))
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = "Bill Details",
                fontWeight = FontWeight.SemiBold
            )

            Spacer(Modifier.height(12.dp))

            BillRow("MRP Total", cart.subtotal)

            BillRow(
                label = "Discount on MRP",
                amount = -223.0,
                isGreen = true
            )

            // 🔥 Shipping Section Special Layout
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Text("Shipping & Handling")

                Row(verticalAlignment = Alignment.CenterVertically) {

                    Text(
                        text = "₹49",
                        fontSize = 12.sp,
                        textDecoration = TextDecoration.LineThrough,
                        color = Color.Gray
                    )

                    Spacer(Modifier.width(6.dp))

                    Text(
                        text = "FREE",
                        color = Color(0xFF2E7D32),
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            Spacer(Modifier.height(8.dp))
            DottedDivider()
            Spacer(Modifier.height(8.dp))

            BillRow(
                label = "Total",
                amount = cart.subtotal - 223.0,
                isBold = true
            )

            BillRow(
                label = "Prepaid Discount",
                amount = -5.0,
                isGreen = true
            )

            Spacer(Modifier.height(8.dp))
            DottedDivider()
            Spacer(Modifier.height(8.dp))

            BillRow(
                label = "Grand Total",
                amount = cart.subtotal - 223.0 - 5.0,
                isBold = true
            )
        }
    }
}

@Composable
fun DottedDivider() {
    Canvas(
        modifier = Modifier
            .fillMaxWidth()
            .height(1.dp)
    ) {
        val dashWidth = 10f
        val dashGap = 8f
        var startX = 0f
        while (startX < size.width) {
            drawLine(
                color = Color.LightGray,
                start = Offset(startX, 0f),
                end = Offset(startX + dashWidth, 0f),
                strokeWidth = 2f
            )
            startX += dashWidth + dashGap
        }
    }
}

@Composable
fun BillRow(
    label: String,
    amount: Double,
    isBold: Boolean = false,
    isGreen: Boolean = false
) {

    val textColor =
        if (isGreen) Color(0xFF2E7D32)
        else LocalContentColor.current

    Row(
        Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {

        Text(
            text = label,
            fontWeight = if (isBold) FontWeight.Bold else FontWeight.Normal
        )

        Text(
            text = if (amount < 0)
                "-₹${kotlin.math.abs(amount)}"
            else
                "₹$amount",
            color = textColor,
            fontWeight = if (isBold) FontWeight.Bold else FontWeight.Normal
        )
    }
}

@Composable
fun SavingsBanner(amount: Double) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE6F4EA))
    ) {
        Text(
            text = "🎉Yay! You saved ₹$amount on this order",
            modifier = Modifier.padding(all = 16.dp),
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
fun CartBottomBar(
    totalAmount: Double,
    onPayNowClick: () -> Unit
) {
    Surface(shadowElevation = 8.dp) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Column {
                Text("Total")
                Text(
                    text = "₹$totalAmount",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
            }

            Button(onClick = onPayNowClick) {
                Text("Pay Now")
            }
        }
    }
}

@Composable
fun QuantitySelector(
    quantity: Int,
    onQuantityChange: (Int) -> Unit
) {
    Row(
        modifier = Modifier
            .background(SurfaceVariant, RoundedCornerShape(8.dp))
            .padding(horizontal = 6.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        IconButton(
            onClick = { if (quantity > 1) onQuantityChange(quantity - 1) },
            modifier = Modifier
                .size(28.dp)
                .background(Surface, CircleShape)
        ) {
            Icon(Icons.Default.Remove, null, tint = Primary)
        }

        Box(
            modifier = Modifier
                .width(32.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(quantity.toString(), fontWeight = FontWeight.Medium)
        }

        IconButton(
            onClick = { onQuantityChange(quantity + 1) },
            modifier = Modifier
                .size(28.dp)
                .background(Surface, CircleShape)
        ) {
            Icon(Icons.Default.Add, null, tint = Primary)
        }
    }
}

@Composable
fun EmptyCartView(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text("Your cart is empty", fontWeight = FontWeight.Medium)
    }
}

@Composable
fun PurchaseProtectionSection() {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFF5F5F5))
            .padding(vertical = 18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Icon(
            imageVector = Icons.Default.Shield,
            contentDescription = null,
            tint = Color.DarkGray,
            modifier = Modifier.size(48.dp)
        )

        Spacer(Modifier.height(12.dp))

        Text(
            text = "100% Purchase Protection",
            fontWeight = FontWeight.SemiBold,
            fontSize = 16.sp
        )

        Spacer(Modifier.height(4.dp))

        Text(
            text = "Original Products | Secure Payments",
            color = Color.DarkGray,
            fontSize = 13.sp
        )

        Spacer(Modifier.height(16.dp))

        Text(
            text = "Help Center",
            color = Primary,
            fontWeight = FontWeight.Normal
        )

        Spacer(Modifier.height(16.dp))

        Text(
            text = "Copyright 2026 © FitPro.com or its affiliates.\nAll Rights reserved.",
            fontSize = 12.sp,
            color = Color.DarkGray,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
    }
}