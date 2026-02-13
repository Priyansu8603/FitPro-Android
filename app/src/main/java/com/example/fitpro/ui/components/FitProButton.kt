package com.example.fitpro.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fitpro.ui.theme.ButtonColors
import com.example.fitpro.ui.theme.InstaMedsTheme
import com.example.fitpro.ui.theme.OnSecondary
import com.example.fitpro.ui.theme.Primary
import com.example.fitpro.ui.theme.Secondary
import com.example.fitpro.ui.theme.TextDisabled

/**
 * Primary button - blue filled with white text.
 * Used for main CTAs like "Proceed to Checkout", "Place Order", "Login".
 *
 * @param text Button text
 * @param onClick Callback when button is tapped
 * @param modifier Modifier for the component
 * @param enabled Whether button is enabled
 * @param isLoading Whether to show loading indicator
 * @param icon Optional leading icon
 */
@Composable
fun FitProPrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    isLoading: Boolean = false,
    icon: ImageVector? = null
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(48.dp)
            .semantics { contentDescription = text },
        enabled = enabled && !isLoading,
        shape = RoundedCornerShape(8.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = ButtonColors.PrimaryBackground,
            contentColor = ButtonColors.PrimaryText,
            disabledContainerColor = ButtonColors.PrimaryDisabled,
            disabledContentColor = ButtonColors.PrimaryDisabledText
        )
    ) {
        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.size(24.dp),
                color = ButtonColors.PrimaryText,
                strokeWidth = 2.dp
            )
        } else {
            if (icon != null) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
            }
            Text(
                text = text,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

/**
 * Outlined button - white background with blue border and text.
 * Used for secondary actions like "Sign Up", "Cancel".
 *
 * @param text Button text
 * @param onClick Callback when button is tapped
 * @param modifier Modifier for the component
 * @param enabled Whether button is enabled
 * @param icon Optional leading icon
 */
@Composable
fun FitProOutlinedButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    icon: ImageVector? = null
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(48.dp)
            .semantics { contentDescription = text },
        enabled = enabled,
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(
            width = 1.dp,
            color = if (enabled) ButtonColors.OutlineBorder else ButtonColors.PrimaryDisabled
        ),
        colors = ButtonDefaults.outlinedButtonColors(
            contentColor = ButtonColors.OutlineText,
            disabledContentColor = ButtonColors.PrimaryDisabledText
        )
    ) {
        if (icon != null) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
        }
        Text(
            text = text,
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

/**
 * Text button - no background, just text.
 * Used for tertiary actions like "Skip", "Forgot Password".
 *
 * @param text Button text
 * @param onClick Callback when button is tapped
 * @param modifier Modifier for the component
 * @param enabled Whether button is enabled
 */
@Composable
fun FitProTextButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    TextButton(
        onClick = onClick,
        modifier = modifier.semantics { contentDescription = text },
        enabled = enabled
    ) {
        Text(
            text = text,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = if (enabled) ButtonColors.TextButtonText else ButtonColors.PrimaryDisabledText
        )
    }
}

/**
 * Add to Cart button - orange/coral filled button.
 * Used on PDP screens.
 *
 * @param onClick Callback when button is tapped
 * @param modifier Modifier for the component
 * @param enabled Whether button is enabled
 * @param isLoading Whether to show loading indicator
 */
@Composable
fun AddToCartButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    isLoading: Boolean = false
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(48.dp)
            .semantics { contentDescription = "Add to cart" },
        enabled = enabled && !isLoading,
        shape = RoundedCornerShape(8.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = ButtonColors.AddToCartBackground,
            contentColor = ButtonColors.AddToCartText,
            disabledContainerColor = ButtonColors.PrimaryDisabled,
            disabledContentColor = ButtonColors.PrimaryDisabledText
        )
    ) {
        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.size(24.dp),
                color = ButtonColors.AddToCartText,
                strokeWidth = 2.dp
            )
        } else {
            Icon(
                imageVector = Icons.Default.ShoppingCart,
                contentDescription = null,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Add to Cart",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

/**
 * Buy Now button - blue filled, for immediate purchase.
 *
 * @param onClick Callback when button is tapped
 * @param modifier Modifier for the component
 * @param enabled Whether button is enabled
 * @param isLoading Whether to show loading indicator
 */
@Composable
fun BuyNowButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    isLoading: Boolean = false
) {
    FitProPrimaryButton(
        text = "Buy Now",
        onClick = onClick,
        modifier = modifier,
        enabled = enabled,
        isLoading = isLoading
    )
}

/**
 * Checkout button - blue filled.
 *
 * @param onClick Callback when button is tapped
 * @param modifier Modifier for the component
 * @param enabled Whether button is enabled
 * @param isLoading Whether to show loading indicator
 */
@Composable
fun CheckoutButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    isLoading: Boolean = false
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(48.dp)
            .semantics { contentDescription = "Proceed to checkout" },
        enabled = enabled && !isLoading,
        shape = RoundedCornerShape(8.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = ButtonColors.CheckoutBackground,
            contentColor = ButtonColors.CheckoutText,
            disabledContainerColor = ButtonColors.PrimaryDisabled,
            disabledContentColor = ButtonColors.PrimaryDisabledText
        )
    ) {
        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.size(24.dp),
                color = ButtonColors.CheckoutText,
                strokeWidth = 2.dp
            )
        } else {
            Text(
                text = "Proceed to Checkout",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

/**
 * Place Order button for checkout screen.
 *
 * @param onClick Callback when button is tapped
 * @param modifier Modifier for the component
 * @param enabled Whether button is enabled
 * @param isLoading Whether to show loading indicator
 */
@Composable
fun PlaceOrderButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    isLoading: Boolean = false
) {
    FitProPrimaryButton(
        text = "Place Order",
        onClick = onClick,
        modifier = modifier,
        enabled = enabled,
        isLoading = isLoading
    )
}

/**
 * Small action button for compact spaces.
 *
 * @param text Button text
 * @param onClick Callback when button is tapped
 * @param modifier Modifier for the component
 * @param enabled Whether button is enabled
 * @param backgroundColor Button background color
 * @param textColor Button text color
 */
@Composable
fun SmallActionButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    backgroundColor: Color = Secondary,
    textColor: Color = OnSecondary
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .height(32.dp)
            .semantics { contentDescription = text },
        enabled = enabled,
        shape = RoundedCornerShape(6.dp),
        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 0.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = backgroundColor,
            contentColor = textColor,
            disabledContainerColor = ButtonColors.PrimaryDisabled
        )
    ) {
        Text(
            text = text,
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

/**
 * Icon button with circular background.
 *
 * @param icon Icon to display
 * @param onClick Callback when button is tapped
 * @param modifier Modifier for the component
 * @param enabled Whether button is enabled
 * @param backgroundColor Button background color
 * @param iconTint Icon color
 * @param contentDescription Accessibility description
 */
@Composable
fun FitProIconButton(
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    backgroundColor: Color = Primary.copy(alpha = 0.1f),
    iconTint: Color = Primary,
    contentDescription: String? = null
) {
    IconButton(
        onClick = onClick,
        modifier = modifier
            .size(40.dp)
            .semantics { this.contentDescription = contentDescription ?: "" },
        enabled = enabled,
        colors = IconButtonDefaults.iconButtonColors(
            containerColor = backgroundColor
        )
    ) {
        Icon(
            imageVector = icon,
            contentDescription = contentDescription,
            tint = if (enabled) iconTint else TextDisabled,
            modifier = Modifier.size(24.dp)
        )
    }
}

// =============================================================================
// PREVIEWS
// =============================================================================

@Preview(showBackground = true, name = "Primary Button")
@Composable
private fun FitProPrimaryButtonPreview() {
    InstaMedsTheme {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FitProPrimaryButton(text = "Login", onClick = {})
            FitProPrimaryButton(text = "Disabled", onClick = {}, enabled = false)
            FitProPrimaryButton(text = "Loading", onClick = {}, isLoading = true)
        }
    }
}

@Preview(showBackground = true, name = "Outlined Button")
@Composable
private fun FitProOutlinedButtonPreview() {
    InstaMedsTheme {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FitProOutlinedButton(text = "Sign Up", onClick = {})
            FitProOutlinedButton(text = "Cancel", onClick = {}, enabled = false)
        }
    }
}

@Preview(showBackground = true, name = "Add to Cart Button")
@Composable
private fun AddToCartButtonPreview() {
    InstaMedsTheme {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            AddToCartButton(onClick = {})
            AddToCartButton(onClick = {}, enabled = false)
            AddToCartButton(onClick = {}, isLoading = true)
        }
    }
}

@Preview(showBackground = true, name = "Checkout Button")
@Composable
private fun CheckoutButtonPreview() {
    InstaMedsTheme {
        CheckoutButton(
            onClick = {},
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true, name = "Small Action Button")
@Composable
private fun SmallActionButtonPreview() {
    InstaMedsTheme {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            SmallActionButton(text = "ADD", onClick = {})
            SmallActionButton(text = "BUY", onClick = {}, backgroundColor = Primary)
        }
    }
}

@Preview(showBackground = true, name = "Icon Button")
@Composable
private fun FitProIconButtonPreview() {
    InstaMedsTheme {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FitProIconButton(icon = Icons.Default.Add, onClick = {})
            FitProIconButton(
                icon = Icons.Default.ShoppingCart,
                onClick = {},
                backgroundColor = Secondary.copy(alpha = 0.1f),
                iconTint = Secondary
            )
        }
    }
}
