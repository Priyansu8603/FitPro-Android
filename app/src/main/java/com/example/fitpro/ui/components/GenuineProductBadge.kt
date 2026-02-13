package com.example.fitpro.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fitpro.ui.theme.*

/**
 * Genuine product badge - trust indicator from PDP screen.
 * Green checkmark with "Genuine Product" text on light green background.
 *
 * @param modifier Modifier for the component
 */
@Composable
fun GenuineProductBadge(
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.semantics { contentDescription = "Genuine Product Guaranteed" },
        color = TrustColors.GenuineProductBg,
        shape = RoundedCornerShape(8.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                imageVector = Icons.Default.CheckCircle,
                contentDescription = null,
                tint = TrustColors.GenuineProduct,
                modifier = Modifier.size(20.dp)
            )
            Text(
                text = "Genuine Product",
                color = TrustColors.GenuineProduct,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

/**
 * Verified badge - blue checkmark for verified products/brands.
 *
 * @param modifier Modifier for the component
 */
@Composable
fun VerifiedBadge(
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.semantics { contentDescription = "Verified Product" },
        color = TrustColors.VerifiedBg,
        shape = RoundedCornerShape(8.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Verified,
                contentDescription = null,
                tint = TrustColors.Verified,
                modifier = Modifier.size(20.dp)
            )
            Text(
                text = "Verified",
                color = TrustColors.Verified,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

/**
 * FSSAI certified badge - for food safety certification.
 *
 * @param licenseNumber Optional FSSAI license number to display
 * @param modifier Modifier for the component
 */
@Composable
fun FssaiBadge(
    licenseNumber: String? = null,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.semantics { contentDescription = "FSSAI Certified" },
        color = TrustColors.FSSAIBg,
        shape = RoundedCornerShape(8.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Verified,
                contentDescription = null,
                tint = TrustColors.FSSAI,
                modifier = Modifier.size(20.dp)
            )
            Column {
                Text(
                    text = "FSSAI Certified",
                    color = TrustColors.FSSAI,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
                if (licenseNumber != null) {
                    Text(
                        text = "Lic: $licenseNumber",
                        color = TrustColors.FSSAI.copy(alpha = 0.7f),
                        fontSize = 10.sp
                    )
                }
            }
        }
    }
}

/**
 * GMP certified badge - Good Manufacturing Practice certification.
 *
 * @param modifier Modifier for the component
 */
@Composable
fun GmpBadge(
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.semantics { contentDescription = "GMP Certified" },
        color = TrustColors.GMPBg,
        shape = RoundedCornerShape(8.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Verified,
                contentDescription = null,
                tint = TrustColors.GMP,
                modifier = Modifier.size(20.dp)
            )
            Text(
                text = "GMP Certified",
                color = TrustColors.GMP,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

/**
 * Authentic product badge - green checkmark.
 *
 * @param modifier Modifier for the component
 */
@Composable
fun AuthenticBadge(
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.semantics { contentDescription = "100% Authentic" },
        color = TrustColors.AuthenticBg,
        shape = RoundedCornerShape(8.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                imageVector = Icons.Default.CheckCircle,
                contentDescription = null,
                tint = TrustColors.Authentic,
                modifier = Modifier.size(20.dp)
            )
            Text(
                text = "100% Authentic",
                color = TrustColors.Authentic,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

/**
 * Row of trust badges for PDP screen.
 *
 * @param showGenuine Whether to show genuine product badge
 * @param showFssai Whether to show FSSAI badge
 * @param showGmp Whether to show GMP badge
 * @param fssaiLicense FSSAI license number if available
 * @param modifier Modifier for the component
 */
@Composable
fun TrustBadgeRow(
    showGenuine: Boolean = true,
    showFssai: Boolean = false,
    showGmp: Boolean = false,
    fssaiLicense: String? = null,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (showGenuine) {
            GenuineProductBadge(modifier = Modifier.weight(1f))
        }
        if (showFssai) {
            FssaiBadge(licenseNumber = fssaiLicense, modifier = Modifier.weight(1f))
        }
        if (showGmp) {
            GmpBadge(modifier = Modifier.weight(1f))
        }
    }
}

// =============================================================================
// PREVIEWS
// =============================================================================

@Preview(showBackground = true, name = "Genuine Product Badge")
@Composable
private fun GenuineProductBadgePreview() {
    InstaMedsTheme {
        GenuineProductBadge()
    }
}

@Preview(showBackground = true, name = "Verified Badge")
@Composable
private fun VerifiedBadgePreview() {
    InstaMedsTheme {
        VerifiedBadge()
    }
}

@Preview(showBackground = true, name = "FSSAI Badge")
@Composable
private fun FssaiBadgePreview() {
    InstaMedsTheme {
        FssaiBadge(licenseNumber = "10016011000001")
    }
}

@Preview(showBackground = true, name = "GMP Badge")
@Composable
private fun GmpBadgePreview() {
    InstaMedsTheme {
        GmpBadge()
    }
}

@Preview(showBackground = true, name = "Trust Badge Row")
@Composable
private fun TrustBadgeRowPreview() {
    InstaMedsTheme {
        TrustBadgeRow(
            showGenuine = true,
            showFssai = true,
            fssaiLicense = "10016011000001",
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true, name = "All Trust Badges")
@Composable
private fun AllTrustBadgesPreview() {
    InstaMedsTheme {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            GenuineProductBadge()
            VerifiedBadge()
            FssaiBadge(licenseNumber = "10016011000001")
            GmpBadge()
            AuthenticBadge()
        }
    }
}
