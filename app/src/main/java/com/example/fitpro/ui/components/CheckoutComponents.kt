package com.example.fitpro.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fitpro.ui.theme.*
import java.math.BigDecimal
import java.math.RoundingMode

/**
 * Address data for checkout.
 */
data class Address(
    val id: String,
    val name: String,
    val addressLine1: String,
    val addressLine2: String? = null,
    val city: String,
    val state: String,
    val pincode: String,
    val phone: String,
    val isDefault: Boolean = false
) {
    val fullAddress: String
        get() = buildString {
            append(addressLine1)
            addressLine2?.let { append(", $it") }
            append(", $city, $state - $pincode")
        }
}

/**
 * Payment method data for checkout.
 */
data class PaymentMethod(
    val id: String,
    val type: PaymentType,
    val displayName: String,
    val lastFourDigits: String? = null,
    val iconUrl: String? = null
)

enum class PaymentType {
    CREDIT_CARD, DEBIT_CARD, UPI, NET_BANKING, COD, WALLET
}

/**
 * Order summary line item.
 */
data class OrderSummaryItem(
    val label: String,
    val amount: BigDecimal,
    val isDiscount: Boolean = false,
    val isBold: Boolean = false
)

/**
 * Address card for checkout screen.
 *
 * @param address Address to display
 * @param isSelected Whether this address is selected
 * @param onClick Callback when card is tapped
 * @param modifier Modifier for the component
 */
@Composable
fun AddressCard(
    address: Address,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .semantics {
                contentDescription = "Address: ${address.name}, ${address.fullAddress}${if (isSelected) ", selected" else ""}"
            },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) Primary.copy(alpha = 0.05f) else CardBackground
        ),
        border = if (isSelected) {
            androidx.compose.foundation.BorderStroke(2.dp, Primary)
        } else {
            androidx.compose.foundation.BorderStroke(1.dp, Outline)
        }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.Top
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = address.name,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = TextPrimary
                    )
                    if (address.isDefault) {
                        Surface(
                            color = Primary.copy(alpha = 0.1f),
                            shape = RoundedCornerShape(4.dp)
                        ) {
                            Text(
                                text = "Default",
                                fontSize = 10.sp,
                                color = Primary,
                                fontWeight = FontWeight.Medium,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = address.fullAddress,
                    fontSize = 14.sp,
                    color = TextSecondary,
                    lineHeight = 20.sp
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "Phone: ${address.phone}",
                    fontSize = 13.sp,
                    color = TextSecondary
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            // Selection indicator
            Box(
                modifier = Modifier
                    .size(24.dp)
                    .background(
                        color = if (isSelected) Primary else Outline.copy(alpha = 0.3f),
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                if (isSelected) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = null,
                        tint = OnPrimary,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }
    }
}

/**
 * Payment method card for checkout screen.
 *
 * @param method Payment method to display
 * @param onClick Callback when card is tapped
 * @param modifier Modifier for the component
 */
@Composable
fun PaymentMethodCard(
    method: PaymentMethod,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .semantics { contentDescription = "Payment method: ${method.displayName}" },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = CardBackground),
        border = androidx.compose.foundation.BorderStroke(1.dp, Outline)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Payment icon
            Icon(
                imageVector = getPaymentIcon(method.type),
                contentDescription = null,
                tint = Primary,
                modifier = Modifier.size(32.dp)
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = method.displayName,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = TextPrimary
                )
                if (method.lastFourDigits != null) {
                    Text(
                        text = "•••• ${method.lastFourDigits}",
                        fontSize = 13.sp,
                        color = TextSecondary
                    )
                }
            }

            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = "Select",
                tint = TextSecondary
            )
        }
    }
}

/**
 * Order summary card showing totals.
 *
 * @param subtotal Order subtotal
 * @param discount Discount amount (null if no discount)
 * @param shipping Shipping cost (null for free shipping)
 * @param total Order total
 * @param modifier Modifier for the component
 */
@Composable
fun OrderSummaryCard(
    subtotal: BigDecimal,
    discount: BigDecimal? = null,
    shipping: BigDecimal? = null,
    total: BigDecimal,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .semantics { contentDescription = "Order summary, total ${formatAmount(total)}" },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = CardBackground)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Order Summary",
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextPrimary
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Subtotal
            SummaryRow(label = "Subtotal", amount = subtotal)

            // Discount
            if (discount != null && discount > BigDecimal.ZERO) {
                SummaryRow(
                    label = "Discount",
                    amount = discount.negate(),
                    isDiscount = true
                )
            }

            // Shipping
            SummaryRow(
                label = "Shipping",
                amount = shipping ?: BigDecimal.ZERO,
                displayText = if (shipping == null || shipping == BigDecimal.ZERO) "FREE" else null
            )

            Divider(
                modifier = Modifier.padding(vertical = 12.dp),
                color = Divider
            )

            // Total
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Total",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
                Text(
                    text = formatAmount(total),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
            }
        }
    }
}

/**
 * Order summary breakdown with multiple line items.
 *
 * @param items List of summary items
 * @param modifier Modifier for the component
 */
@Composable
fun OrderSummaryBreakdown(
    items: List<OrderSummaryItem>,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth()
    ) {
        items.forEach { item ->
            SummaryRow(
                label = item.label,
                amount = item.amount,
                isDiscount = item.isDiscount,
                isBold = item.isBold
            )
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
private fun SummaryRow(
    label: String,
    amount: BigDecimal,
    isDiscount: Boolean = false,
    isBold: Boolean = false,
    displayText: String? = null
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            fontSize = 14.sp,
            fontWeight = if (isBold) FontWeight.SemiBold else FontWeight.Normal,
            color = TextSecondary
        )
        Text(
            text = displayText ?: (if (isDiscount) "-${formatAmount(amount.abs())}" else formatAmount(amount)),
            fontSize = 14.sp,
            fontWeight = if (isBold) FontWeight.SemiBold else FontWeight.Normal,
            color = when {
                isDiscount -> PriceColors.Savings
                displayText == "FREE" -> PriceColors.Savings
                else -> TextPrimary
            }
        )
    }
}

/**
 * Checkout section header.
 */
@Composable
fun CheckoutSectionHeader(
    title: String,
    actionText: String? = null,
    onActionClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold,
            color = TextPrimary
        )
        if (actionText != null && onActionClick != null) {
            TextButton(onClick = onActionClick) {
                Text(
                    text = actionText,
                    fontSize = 14.sp,
                    color = Primary
                )
            }
        }
    }
}

private fun getPaymentIcon(type: PaymentType) = when (type) {
    PaymentType.CREDIT_CARD, PaymentType.DEBIT_CARD -> Icons.Default.CreditCard
    PaymentType.UPI -> Icons.Default.PhoneAndroid
    PaymentType.NET_BANKING -> Icons.Default.AccountBalance
    PaymentType.COD -> Icons.Default.LocalAtm
    PaymentType.WALLET -> Icons.Default.Wallet
}

private fun formatAmount(amount: BigDecimal): String {
    return "₹${amount.setScale(0, RoundingMode.HALF_UP)}"
}

// =============================================================================
// PREVIEWS
// =============================================================================

@Preview(showBackground = true, name = "Address Card - Selected")
@Composable
private fun AddressCardSelectedPreview() {
    val address = Address(
        id = "1",
        name = "John Doe",
        addressLine1 = "123 Main Street",
        addressLine2 = "Apartment 4B",
        city = "Mumbai",
        state = "Maharashtra",
        pincode = "400001",
        phone = "+91 9876543210",
        isDefault = true
    )
    InstaMedsTheme {
        AddressCard(
            address = address,
            isSelected = true,
            onClick = {},
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true, name = "Address Card - Not Selected")
@Composable
private fun AddressCardNotSelectedPreview() {
    val address = Address(
        id = "2",
        name = "Jane Smith",
        addressLine1 = "456 Oak Avenue",
        city = "Delhi",
        state = "Delhi",
        pincode = "110001",
        phone = "+91 9876543211"
    )
    InstaMedsTheme {
        AddressCard(
            address = address,
            isSelected = false,
            onClick = {},
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true, name = "Payment Method Card")
@Composable
private fun PaymentMethodCardPreview() {
    val method = PaymentMethod(
        id = "1",
        type = PaymentType.CREDIT_CARD,
        displayName = "Credit Card",
        lastFourDigits = "1234"
    )
    InstaMedsTheme {
        PaymentMethodCard(
            method = method,
            onClick = {},
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true, name = "Order Summary Card")
@Composable
private fun OrderSummaryCardPreview() {
    InstaMedsTheme {
        OrderSummaryCard(
            subtotal = BigDecimal("2998"),
            discount = BigDecimal("300"),
            shipping = null,
            total = BigDecimal("2698"),
            modifier = Modifier.padding(16.dp)
        )
    }
}
