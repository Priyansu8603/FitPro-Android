package com.example.fitpro.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fitpro.ui.theme.*
import java.math.BigDecimal
import java.math.RoundingMode

/**
 * Price size variants for different display contexts.
 */
enum class PriceSize {
    SMALL,  // Cart items: 14sp bold
    MEDIUM, // Product cards: 16sp bold + 12sp strikethrough
    LARGE   // PDP: 20sp bold + 14sp strikethrough + discount text
}

/**
 * Price display component showing selling price and optional MRP/discount.
 *
 * @param sellingPrice Current selling price
 * @param mrp Optional maximum retail price (for strikethrough display)
 * @param discountInfo Optional discount info text like "(780 discount)"
 * @param modifier Modifier for the component
 * @param size Display size variant
 */
@Composable
fun PriceDisplay(
    sellingPrice: BigDecimal,
    mrp: BigDecimal? = null,
    discountInfo: String? = null,
    modifier: Modifier = Modifier,
    size: PriceSize = PriceSize.MEDIUM
) {
    val formattedPrice = formatPrice(sellingPrice)
    val formattedMrp = mrp?.let { formatPrice(it) }
    val hasDiscount = mrp != null && mrp > sellingPrice

    val (priceFontSize, mrpFontSize) = when (size) {
        PriceSize.SMALL -> 14.sp to 10.sp
        PriceSize.MEDIUM -> 16.sp to 12.sp
        PriceSize.LARGE -> 20.sp to 14.sp
    }

    val semanticsDesc = buildString {
        append("Price: $formattedPrice")
        if (hasDiscount && formattedMrp != null) {
            append(", original price: $formattedMrp")
        }
    }

    when (size) {
        PriceSize.SMALL -> {
            Text(
                text = formattedPrice,
                fontSize = priceFontSize,
                fontWeight = FontWeight.Bold,
                color = PriceColors.Current,
                modifier = modifier.semantics { contentDescription = semanticsDesc }
            )
        }
        PriceSize.MEDIUM -> {
            Row(
                modifier = modifier.semantics { contentDescription = semanticsDesc },
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = formattedPrice,
                    fontSize = priceFontSize,
                    fontWeight = FontWeight.Bold,
                    color = PriceColors.Current
                )
                if (hasDiscount && formattedMrp != null) {
                    Text(
                        text = formattedMrp,
                        fontSize = mrpFontSize,
                        color = PriceColors.Original,
                        textDecoration = TextDecoration.LineThrough
                    )
                }
            }
        }
        PriceSize.LARGE -> {
            Column(
                modifier = modifier.semantics { contentDescription = semanticsDesc }
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = formattedPrice,
                        fontSize = priceFontSize,
                        fontWeight = FontWeight.Bold,
                        color = PriceColors.Current
                    )
                    if (hasDiscount && formattedMrp != null) {
                        Text(
                            text = formattedMrp,
                            fontSize = mrpFontSize,
                            color = PriceColors.Original,
                            textDecoration = TextDecoration.LineThrough
                        )
                    }
                }
                if (discountInfo != null) {
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = discountInfo,
                        fontSize = 12.sp,
                        color = PriceColors.Savings,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}

/**
 * Total price display for cart footer and checkout.
 *
 * @param label Label text like "Total:"
 * @param amount Total amount
 * @param modifier Modifier for the component
 */
@Composable
fun TotalPriceDisplay(
    label: String,
    amount: BigDecimal,
    modifier: Modifier = Modifier
) {
    val formattedAmount = formatPrice(amount)

    Row(
        modifier = modifier.semantics { contentDescription = "$label $formattedAmount" },
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = TextPrimary
        )
        Spacer(modifier = Modifier.weight(1f))
        Text(
            text = formattedAmount,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = TextPrimary
        )
    }
}

/**
 * Savings display - shows how much the user saves.
 *
 * @param amount Savings amount
 * @param modifier Modifier for the component
 */
@Composable
fun SavingsDisplay(
    amount: BigDecimal,
    modifier: Modifier = Modifier
) {
    val formattedAmount = formatPrice(amount)

    Text(
        text = "You save $formattedAmount",
        fontSize = 12.sp,
        fontWeight = FontWeight.Medium,
        color = PriceColors.Savings,
        modifier = modifier.semantics { contentDescription = "You save $formattedAmount" }
    )
}

/**
 * Discount percentage display.
 *
 * @param percent Discount percentage
 * @param modifier Modifier for the component
 */
@Composable
fun DiscountPercentDisplay(
    percent: Int,
    modifier: Modifier = Modifier
) {
    Text(
        text = "$percent% OFF",
        fontSize = 12.sp,
        fontWeight = FontWeight.SemiBold,
        color = PriceColors.Discount,
        modifier = modifier.semantics { contentDescription = "$percent percent off" }
    )
}

/**
 * Price with discount calculation.
 * Shows price, MRP, and calculates/displays discount percentage.
 *
 * @param sellingPrice Current selling price
 * @param mrp Maximum retail price
 * @param modifier Modifier for the component
 */
@Composable
fun PriceWithDiscount(
    sellingPrice: BigDecimal,
    mrp: BigDecimal,
    modifier: Modifier = Modifier
) {
    val discount = if (mrp > BigDecimal.ZERO && mrp > sellingPrice) {
        ((mrp - sellingPrice) * BigDecimal(100) / mrp).setScale(0, RoundingMode.HALF_UP).toInt()
    } else 0

    val savings = mrp - sellingPrice

    Column(modifier = modifier) {
        PriceDisplay(
            sellingPrice = sellingPrice,
            mrp = if (discount > 0) mrp else null,
            size = PriceSize.LARGE
        )
        if (discount > 0) {
            Spacer(modifier = Modifier.height(4.dp))
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                DiscountPercentDisplay(percent = discount)
                SavingsDisplay(amount = savings)
            }
        }
    }
}

private fun formatPrice(amount: BigDecimal): String {
    return "₹${amount.setScale(0, RoundingMode.HALF_UP)}"
}

// =============================================================================
// PREVIEWS
// =============================================================================

@Preview(showBackground = true, name = "Price Small")
@Composable
private fun PriceSmallPreview() {
    InstaMedsTheme {
        PriceDisplay(
            sellingPrice = BigDecimal("1499"),
            size = PriceSize.SMALL,
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true, name = "Price Medium")
@Composable
private fun PriceMediumPreview() {
    InstaMedsTheme {
        PriceDisplay(
            sellingPrice = BigDecimal("1499"),
            mrp = BigDecimal("1799"),
            size = PriceSize.MEDIUM,
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true, name = "Price Large")
@Composable
private fun PriceLargePreview() {
    InstaMedsTheme {
        PriceDisplay(
            sellingPrice = BigDecimal("1499"),
            mrp = BigDecimal("1799"),
            discountInfo = "(You save ₹300)",
            size = PriceSize.LARGE,
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true, name = "Total Price")
@Composable
private fun TotalPricePreview() {
    InstaMedsTheme {
        TotalPriceDisplay(
            label = "Total:",
            amount = BigDecimal("2398"),
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        )
    }
}

@Preview(showBackground = true, name = "Price With Discount")
@Composable
private fun PriceWithDiscountPreview() {
    InstaMedsTheme {
        PriceWithDiscount(
            sellingPrice = BigDecimal("1499"),
            mrp = BigDecimal("1799"),
            modifier = Modifier.padding(16.dp)
        )
    }
}
