package com.example.fitpro.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material3.*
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
 * Section header with title and optional "View All" link.
 * Used for sections like "Shop by Goal", "Best Sellers".
 *
 * @param title Section title text
 * @param onViewAllClick Optional callback for "View All" link
 * @param modifier Modifier for the component
 */
@Composable
fun SectionHeader(
    title: String,
    onViewAllClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .semantics { contentDescription = "Section: $title" },
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold,
            color = TextPrimary
        )

        if (onViewAllClick != null) {
            Row(
                modifier = Modifier
                    .clickable(onClick = onViewAllClick)
                    .padding(4.dp)
                    .semantics { contentDescription = "View all $title" },
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "View All",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = Primary
                )
                Icon(
                    imageVector = Icons.Default.ChevronRight,
                    contentDescription = null,
                    tint = Primary,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}

/**
 * Backward compatibility alias for existing code using onSeeAllClick.
 */
@Composable
fun SectionHeader(
    title: String,
    onSeeAllClick: (() -> Unit)?,
    modifier: Modifier = Modifier,
    @Suppress("UNUSED_PARAMETER") legacyParam: Unit = Unit
) {
    SectionHeader(
        title = title,
        onViewAllClick = onSeeAllClick,
        modifier = modifier
    )
}

// =============================================================================
// PREVIEWS
// =============================================================================

@Preview(showBackground = true, name = "Section Header with View All")
@Composable
private fun SectionHeaderWithViewAllPreview() {
    InstaMedsTheme {
        SectionHeader(
            title = "Best Sellers",
            onViewAllClick = {}
        )
    }
}

@Preview(showBackground = true, name = "Section Header without View All")
@Composable
private fun SectionHeaderWithoutViewAllPreview() {
    InstaMedsTheme {
        SectionHeader(
            title = "Shop by Goal",
            onViewAllClick = null
        )
    }
}
