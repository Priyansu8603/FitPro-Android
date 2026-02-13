package com.example.fitpro.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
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
import com.example.fitpro.data.network.dto.HealthGoal
import com.example.fitpro.ui.theme.*

/**
 * Navigation drawer for FitPro app.
 * Shows "Shop by Goal" list with cart and checkout buttons.
 *
 * @param goals List of health goals to display
 * @param onGoalClick Callback when a goal is tapped
 * @param onClose Callback when drawer is closed
 * @param modifier Modifier for the component
 * @param onCartClick Callback when Cart button is tapped
 * @param onCheckoutClick Callback when Checkout button is tapped
 * @param selectedGoalId Currently selected goal ID
 */
@Composable
fun FitProNavigationDrawer(
    goals: List<HealthGoal>,
    onGoalClick: (String) -> Unit,
    onClose: () -> Unit,
    modifier: Modifier = Modifier,
    onCartClick: (() -> Unit)? = null,
    onCheckoutClick: (() -> Unit)? = null,
    selectedGoalId: String? = null
) {
    ModalDrawerSheet(
        modifier = modifier
            .width(280.dp)
            .semantics { contentDescription = "Navigation drawer" },
        drawerContainerColor = NavColors.DrawerBackground
    ) {
        Column(
            modifier = Modifier.fillMaxHeight()
        ) {
            // Header with close button
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Shop by Goal",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
                IconButton(onClick = onClose) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Close drawer",
                        tint = TextSecondary
                    )
                }
            }

            Divider(color = Divider)

            // Goals list
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .padding(vertical = 8.dp)
            ) {
                items(goals) { goal ->
                    GoalDrawerItem(
                        goal = goal,
                        isSelected = goal.id == selectedGoalId,
                        onClick = { onGoalClick(goal.id) }
                    )
                }
            }

            // Bottom buttons
            if (onCartClick != null || onCheckoutClick != null) {
                Divider(color = Divider)

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    if (onCartClick != null) {
                        Button(
                            onClick = onCartClick,
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(8.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Primary
                            )
                        ) {
                            Text(
                                text = "View Cart",
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }

                    if (onCheckoutClick != null) {
                        OutlinedButton(
                            onClick = onCheckoutClick,
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(8.dp),
                            colors = ButtonDefaults.outlinedButtonColors(
                                contentColor = Primary
                            )
                        ) {
                            Text(
                                text = "Checkout",
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }
            }
        }
    }
}

/**
 * Individual goal item in the navigation drawer.
 */
@Composable
private fun GoalDrawerItem(
    goal: HealthGoal,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val backgroundColor = if (isSelected) NavColors.DrawerSelectedItem else NavColors.DrawerBackground
    val textColor = if (isSelected) NavColors.DrawerSelectedText else NavColors.DrawerUnselectedText

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(48.dp)
            .padding(horizontal = 8.dp)
            .background(
                color = backgroundColor,
                shape = RoundedCornerShape(topEnd = 28.dp, bottomEnd = 28.dp)
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp)
            .semantics { contentDescription = "Goal: ${goal.name}${if (isSelected) ", selected" else ""}" },
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Goal emoji
        if (goal.iconEmoji != null) {
            Text(
                text = goal.iconEmoji,
                fontSize = 20.sp
            )
        }

        // Goal name
        Text(
            text = goal.name,
            fontSize = 14.sp,
            fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
            color = textColor
        )
    }
}

/**
 * Drawer content wrapper for use with ModalNavigationDrawer.
 *
 * @param goals List of health goals
 * @param onGoalClick Callback when goal is selected
 * @param onCartClick Callback when cart is tapped
 * @param onCheckoutClick Callback when checkout is tapped
 * @param selectedGoalId Currently selected goal
 * @param content Main screen content
 */
@Composable
fun FitProDrawerLayout(
    goals: List<HealthGoal>,
    onGoalClick: (String) -> Unit,
    onCartClick: () -> Unit,
    onCheckoutClick: () -> Unit,
    selectedGoalId: String? = null,
    drawerState: DrawerState = rememberDrawerState(DrawerValue.Closed),
    content: @Composable () -> Unit
) {
    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            FitProNavigationDrawer(
                goals = goals,
                onGoalClick = onGoalClick,
                onClose = { /* Handle close via drawerState */ },
                onCartClick = onCartClick,
                onCheckoutClick = onCheckoutClick,
                selectedGoalId = selectedGoalId
            )
        },
        content = content
    )
}

// =============================================================================
// PREVIEWS
// =============================================================================

@Preview(showBackground = true, name = "Navigation Drawer")
@Composable
private fun FitProNavigationDrawerPreview() {
    val goals = listOf(
        HealthGoal("1", "Muscle Gain", "muscle-gain", iconEmoji = "💪"),
        HealthGoal("2", "Weight Loss", "weight-loss", iconEmoji = "⚖️"),
        HealthGoal("3", "Wellness", "wellness", iconEmoji = "🌿"),
        HealthGoal("4", "Immunity", "immunity", iconEmoji = "🛡️"),
        HealthGoal("5", "Energy", "energy", iconEmoji = "⚡"),
        HealthGoal("6", "Sleep", "sleep", iconEmoji = "😴"),
        HealthGoal("7", "Joint Health", "joint-health", iconEmoji = "🦴")
    )

    InstaMedsTheme {
        FitProNavigationDrawer(
            goals = goals,
            onGoalClick = {},
            onClose = {},
            onCartClick = {},
            onCheckoutClick = {},
            selectedGoalId = "2"
        )
    }
}

@Preview(showBackground = true, name = "Goal Drawer Item")
@Composable
private fun GoalDrawerItemPreview() {
    val goal = HealthGoal("1", "Muscle Gain", "muscle-gain", iconEmoji = "💪")

    InstaMedsTheme {
        Column {
            GoalDrawerItem(goal = goal, isSelected = false, onClick = {})
            GoalDrawerItem(goal = goal, isSelected = true, onClick = {})
        }
    }
}
