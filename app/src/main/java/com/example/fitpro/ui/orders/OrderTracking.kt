package com.example.fitpro.ui.orders

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.fitpro.ui.components.TopBar


@Composable
fun OrdersTracking(
    modifier: Modifier = Modifier,
    onNavigateBack: () -> Unit = {},
    onOrderClick: (String) -> Unit = {}
) {


    val items = listOf(
        OrderItemUiModel(
            id = "1",
            productName = "Protein Bottle",
            status = OrderStatus.SHIPPED,
            statusText = "Shipped",
            dateText = "Out for Delivery",
            progress = 1f
        ),
        OrderItemUiModel(
            id = "2",
            productName = "Vitamin Bottle",
            status = OrderStatus.OUT_FOR_DELIVERY,
            statusText = "Out for Delivery",
            dateText = "Expected by May 25",
            progress = 0.6f
        ),
        OrderItemUiModel(
            id = "3",
            productName = "Energy Booster",
            status = OrderStatus.DELIVERED,
            statusText = "Delivered",
            dateText = "May 30",
            progress = 0.3f
        )
    )


    Scaffold(
        topBar = {
            TopBar(
                title = "Order Tracking",
                onBackClick = { onNavigateBack() }
            )
        }
    ) { paddingValues ->

        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp)
        ) {

            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(vertical = 12.dp)
            ) {
                items(
                    items = items,
                    key = { it.id }
                ) { item ->
                    OrderItemCard(
                        item = item
                    )
                }
            }
        }
    }
}

@Composable
fun OrderItemCard(item: OrderItemUiModel) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 6.dp
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            // Product Image
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color.LightGray),
                contentAlignment = Alignment.Center
            ) {
                AsyncImage(
                    model ="https://res.cloudinary.com/dlnz6ukow/image/upload/v1768906491/ChatGPT_Image_Jan_20_2026_04_24_18_PM_wvozoe.png",
                    contentDescription = "Product Image",
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(2.dp),
                    contentScale = ContentScale.Fit
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {

                Text(
                    text = item.statusText,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp
                )

                Spacer(modifier = Modifier.height(6.dp))

                LinearProgressIndicator(
                    progress = item.progress,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(RoundedCornerShape(50)),
                    color = statusColor(item.status),
                    trackColor = Color(0xFFE0E0E0)
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = item.dateText,
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            // Status Icon
            StatusIcon(item.status)
        }
    }
}

@Composable
fun StatusIcon(status: OrderStatus) {
    val (icon, tint) = when (status) {
        OrderStatus.SHIPPED -> Icons.Default.CheckCircle to Color(0xFF4CAF50)
        OrderStatus.OUT_FOR_DELIVERY -> Icons.Default.Schedule to Color(0xFF607D8B)
        OrderStatus.DELIVERED -> Icons.Default.RadioButtonUnchecked to Color.Gray
    }

    Icon(
        imageVector = icon,
        contentDescription = null,
        tint = tint,
        modifier = Modifier.size(22.dp)
    )
}

fun statusColor(status: OrderStatus): Color {
    return when (status) {
        OrderStatus.SHIPPED -> Color(0xFF4CAF50)
        OrderStatus.OUT_FOR_DELIVERY -> Color(0xFF90A4AE)
        OrderStatus.DELIVERED -> Color(0xFFBDBDBD)
    }
}



enum class OrderStatus {
    SHIPPED,
    OUT_FOR_DELIVERY,
    DELIVERED
}

data class OrderItemUiModel(
    val id: String,
    val productName: String,
    val imageUrl: String? = null,
    val status: OrderStatus,
    val statusText: String,
    val dateText: String,
    val progress: Float // 0f - 1f
)

