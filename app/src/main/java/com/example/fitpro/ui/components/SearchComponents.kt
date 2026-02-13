package com.example.fitpro.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fitpro.data.network.dto.*
import com.example.fitpro.ui.theme.*

/**
 * Search bar component with icon, input field, and clear button.
 *
 * @param query Current search query
 * @param onQueryChange Callback when query changes
 * @param onSearch Callback when search is submitted
 * @param placeholder Placeholder text
 * @param modifier Modifier for the component
 * @param autoFocus Whether to auto-focus the search field
 */
@Composable
fun SearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    onSearch: () -> Unit,
    placeholder: String = "Search supplements...",
    modifier: Modifier = Modifier,
    autoFocus: Boolean = false
) {
    val focusRequester = remember { FocusRequester() }

    LaunchedEffect(autoFocus) {
        if (autoFocus) {
            focusRequester.requestFocus()
        }
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(48.dp)
            .background(InputColors.Background, RoundedCornerShape(8.dp))
            .clip(RoundedCornerShape(8.dp))
            .semantics { contentDescription = "Search field" }
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Search icon
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = null,
                tint = TextTertiary,
                modifier = Modifier.size(24.dp)
            )

            Spacer(modifier = Modifier.width(12.dp))

            // Input field
            Box(
                modifier = Modifier.weight(1f),
                contentAlignment = Alignment.CenterStart
            ) {
                if (query.isEmpty()) {
                    Text(
                        text = placeholder,
                        color = InputColors.Placeholder,
                        fontSize = 16.sp
                    )
                }
                BasicTextField(
                    value = query,
                    onValueChange = onQueryChange,
                    modifier = Modifier
                        .fillMaxWidth()
                        .focusRequester(focusRequester),
                    textStyle = TextStyle(
                        color = TextPrimary,
                        fontSize = 16.sp
                    ),
                    singleLine = true,
                    cursorBrush = SolidColor(Primary),
                    keyboardOptions = KeyboardOptions(
                        imeAction = ImeAction.Search
                    ),
                    keyboardActions = KeyboardActions(
                        onSearch = { onSearch() }
                    )
                )
            }

            // Clear button
            if (query.isNotEmpty()) {
                Spacer(modifier = Modifier.width(8.dp))
                IconButton(
                    onClick = { onQueryChange("") },
                    modifier = Modifier.size(32.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Clear,
                        contentDescription = "Clear search",
                        tint = TextSecondary,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }
}

/**
 * Search suggestion item with icon and text.
 * Used for recent searches and suggestions.
 *
 * @param icon Icon to display (clock for recent, search for suggestion)
 * @param text Suggestion text
 * @param onClick Callback when item is tapped
 * @param modifier Modifier for the component
 * @param onRemove Optional callback to remove from recent searches
 */
@Composable
fun SearchSuggestionItem(
    icon: ImageVector,
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    onRemove: (() -> Unit)? = null
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(48.dp)
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp)
            .semantics { contentDescription = "Search suggestion: $text" },
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = TextTertiary,
            modifier = Modifier.size(20.dp)
        )

        Spacer(modifier = Modifier.width(16.dp))

        Text(
            text = text,
            fontSize = 14.sp,
            color = TextPrimary,
            modifier = Modifier.weight(1f)
        )

        if (onRemove != null) {
            IconButton(
                onClick = onRemove,
                modifier = Modifier.size(32.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Remove",
                    tint = TextTertiary,
                    modifier = Modifier.size(18.dp)
                )
            }
        } else {
            Icon(
                imageVector = Icons.Default.NorthWest,
                contentDescription = null,
                tint = TextTertiary,
                modifier = Modifier.size(16.dp)
            )
        }
    }
}

/**
 * Search result item showing product preview.
 *
 * @param product Product to display
 * @param onClick Callback when item is tapped
 * @param onAddToCart Callback when add to cart is tapped
 * @param modifier Modifier for the component
 */
@Composable
fun SearchResultItem(
    product: Supplement,
    onClick: () -> Unit,
    onAddToCart: () -> Unit,
    modifier: Modifier = Modifier
) {
    ProductCard(
        product = product,
        onProductClick = { onClick() },
        onAddToCart = { onAddToCart() },
        variant = ProductCardVariant.LIST,
        modifier = modifier
    )
}

/**
 * Recent searches section with header and items.
 *
 * @param searches List of recent search queries
 * @param onSearchClick Callback when a search item is tapped
 * @param onRemove Callback when a search is removed
 * @param onClearAll Callback when "Clear All" is tapped
 * @param modifier Modifier for the component
 */
@Composable
fun RecentSearches(
    searches: List<String>,
    onSearchClick: (String) -> Unit,
    onRemove: (String) -> Unit,
    onClearAll: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Recent Searches",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextSecondary
            )
            TextButton(onClick = onClearAll) {
                Text(
                    text = "Clear All",
                    fontSize = 12.sp,
                    color = Primary
                )
            }
        }

        // Search items
        searches.forEach { search ->
            SearchSuggestionItem(
                icon = Icons.Default.History,
                text = search,
                onClick = { onSearchClick(search) },
                onRemove = { onRemove(search) }
            )
        }
    }
}

/**
 * Trending/Popular searches section.
 *
 * @param searches List of trending search terms
 * @param onSearchClick Callback when a search is tapped
 * @param modifier Modifier for the component
 */
@Composable
fun TrendingSearches(
    searches: List<String>,
    onSearchClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        // Header
        Text(
            text = "Trending Searches",
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            color = TextSecondary,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
        )

        // Trending chips
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            searches.take(4).forEach { search ->
                SuggestionChip(
                    onClick = { onSearchClick(search) },
                    label = { Text(search, fontSize = 12.sp) },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.TrendingUp,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                )
            }
        }
    }
}

/**
 * Filter chip for search filters.
 *
 * @param text Filter text
 * @param isSelected Whether filter is selected
 * @param onClick Callback when filter is tapped
 * @param modifier Modifier for the component
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchFilterChip(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    FilterChip(
        selected = isSelected,
        onClick = onClick,
        label = { Text(text, fontSize = 13.sp) },
        modifier = modifier.semantics { contentDescription = "$text filter${if (isSelected) ", selected" else ""}" },
        colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = Primary.copy(alpha = 0.1f),
            selectedLabelColor = Primary
        )
    )
}

/**
 * Sort option item for sort bottom sheet.
 *
 * @param text Sort option text
 * @param isSelected Whether option is selected
 * @param onClick Callback when option is tapped
 * @param modifier Modifier for the component
 */
@Composable
fun SortOptionItem(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(48.dp)
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp)
            .semantics { contentDescription = "$text${if (isSelected) ", selected" else ""}" },
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = text,
            fontSize = 16.sp,
            color = if (isSelected) Primary else TextPrimary,
            fontWeight = if (isSelected) FontWeight.Medium else FontWeight.Normal
        )

        if (isSelected) {
            Icon(
                imageVector = Icons.Default.Check,
                contentDescription = null,
                tint = Primary,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

// =============================================================================
// PREVIEWS
// =============================================================================

@Preview(showBackground = true, name = "Search Bar - Empty")
@Composable
private fun SearchBarEmptyPreview() {
    InstaMedsTheme {
        SearchBar(
            query = "",
            onQueryChange = {},
            onSearch = {},
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true, name = "Search Bar - With Query")
@Composable
private fun SearchBarWithQueryPreview() {
    InstaMedsTheme {
        SearchBar(
            query = "whey protein",
            onQueryChange = {},
            onSearch = {},
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true, name = "Search Suggestion Item")
@Composable
private fun SearchSuggestionItemPreview() {
    InstaMedsTheme {
        Column {
            SearchSuggestionItem(
                icon = Icons.Default.History,
                text = "whey protein",
                onClick = {},
                onRemove = {}
            )
            SearchSuggestionItem(
                icon = Icons.Default.Search,
                text = "whey protein isolate",
                onClick = {}
            )
        }
    }
}

@Preview(showBackground = true, name = "Recent Searches")
@Composable
private fun RecentSearchesPreview() {
    InstaMedsTheme {
        RecentSearches(
            searches = listOf("whey", "creatine", "bcaa"),
            onSearchClick = {},
            onRemove = {},
            onClearAll = {}
        )
    }
}

@Preview(showBackground = true, name = "Search Filter Chips")
@Composable
private fun SearchFilterChipsPreview() {
    InstaMedsTheme {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            SearchFilterChip(text = "Proteins", isSelected = true, onClick = {})
            SearchFilterChip(text = "Vitamins", isSelected = false, onClick = {})
            SearchFilterChip(text = "Pre-Workout", isSelected = false, onClick = {})
        }
    }
}

@Preview(showBackground = true, name = "Sort Options")
@Composable
private fun SortOptionsPreview() {
    InstaMedsTheme {
        Column {
            SortOptionItem(text = "Relevance", isSelected = true, onClick = {})
            SortOptionItem(text = "Price: Low to High", isSelected = false, onClick = {})
            SortOptionItem(text = "Price: High to Low", isSelected = false, onClick = {})
            SortOptionItem(text = "Rating", isSelected = false, onClick = {})
        }
    }
}
