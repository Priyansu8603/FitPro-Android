package com.example.fitpro.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fitpro.data.network.dto.HealthGoal
import com.example.fitpro.ui.theme.*

/**
 * Health goal chip - pill-shaped button for "Shop by Goal" section.
 * Horizontal scrollable row on home screen.
 *
 * @param goal The health goal to display
 * @param onClick Callback when goal is tapped
 * @param modifier Modifier for the component
 * @param isSelected Whether the goal is currently selected
 */
@Composable
fun GoalChip(
    goal: HealthGoal,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    isSelected: Boolean = false
) {
    val backgroundColor = if (isSelected) {
        getGoalColor(goal.slug)
    } else {
        getGoalBackgroundColor(goal.slug)
    }

    val textColor = if (isSelected) {
        Color.White
    } else {
        getGoalColor(goal.slug)
    }

    Card(
        modifier = modifier
            .height(36.dp)
            .clickable(onClick = onClick)
            .semantics {
                contentDescription = "Goal: ${goal.name}${if (isSelected) ", selected" else ""}"
            },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = backgroundColor),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isSelected) 4.dp else 1.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            // Goal emoji/icon
            if (goal.iconEmoji != null) {
                Text(
                    text = goal.iconEmoji,
                    fontSize = 16.sp
                )
            }

            // Goal name
            Text(
                text = goal.name,
                fontSize = 13.sp,
                fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
                color = textColor
            )
        }
    }
}

/**
 * Horizontal scrollable row of goal chips.
 *
 * @param goals List of health goals to display
 * @param selectedGoalId Currently selected goal ID (null if none)
 * @param onGoalClick Callback when a goal is tapped
 * @param modifier Modifier for the component
 */
@Composable
fun GoalChipRow(
    goals: List<HealthGoal>,
    selectedGoalId: String? = null,
    onGoalClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        goals.forEach { goal ->
            GoalChip(
                goal = goal,
                onClick = { onGoalClick(goal.id) },
                isSelected = goal.id == selectedGoalId
            )
        }
    }
}

/**
 * Goal filter chip with "All" option.
 *
 * @param goals List of health goals
 * @param selectedGoalId Currently selected goal ID (null for "All")
 * @param onGoalClick Callback when a goal is tapped
 * @param onAllClick Callback when "All" is tapped
 * @param modifier Modifier for the component
 */
@Composable
fun GoalFilterRow(
    goals: List<HealthGoal>,
    selectedGoalId: String? = null,
    onGoalClick: (String) -> Unit,
    onAllClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // "All" chip
        Card(
            modifier = Modifier
                .height(36.dp)
                .clickable(onClick = onAllClick)
                .semantics {
                    contentDescription = "All goals${if (selectedGoalId == null) ", selected" else ""}"
                },
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = if (selectedGoalId == null) Primary else SurfaceVariant
            )
        ) {
            Box(
                modifier = Modifier
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "All",
                    fontSize = 13.sp,
                    fontWeight = if (selectedGoalId == null) FontWeight.SemiBold else FontWeight.Medium,
                    color = if (selectedGoalId == null) OnPrimary else TextPrimary
                )
            }
        }

        // Goal chips
        goals.forEach { goal ->
            GoalChip(
                goal = goal,
                onClick = { onGoalClick(goal.id) },
                isSelected = goal.id == selectedGoalId
            )
        }
    }
}

// Helper functions to get goal-specific colors
private fun getGoalColor(slug: String): Color {
    return when (slug.lowercase()) {
        "muscle-gain" -> GoalColors.MuscleGain
        "weight-loss" -> GoalColors.WeightLoss
        "wellness" -> GoalColors.Wellness
        "immunity" -> GoalColors.Immunity
        "pre-workout" -> GoalColors.PreWorkout
        "fat-burner" -> GoalColors.FatBurner
        "energy" -> GoalColors.Energy
        "sleep" -> GoalColors.Sleep
        "joint-health" -> GoalColors.JointHealth
        else -> Primary
    }
}

private fun getGoalBackgroundColor(slug: String): Color {
    return when (slug.lowercase()) {
        "muscle-gain" -> GoalColors.MuscleGainBg
        "weight-loss" -> GoalColors.WeightLossBg
        "wellness" -> GoalColors.WellnessBg
        "immunity" -> GoalColors.ImmunityBg
        "pre-workout" -> GoalColors.PreWorkoutBg
        "fat-burner" -> GoalColors.FatBurnerBg
        "energy" -> GoalColors.EnergyBg
        "sleep" -> GoalColors.SleepBg
        "joint-health" -> GoalColors.JointHealthBg
        else -> SurfaceVariant
    }
}

// =============================================================================
// PREVIEWS
// =============================================================================

@Preview(showBackground = true, name = "Goal Chip")
@Composable
private fun GoalChipPreview() {
    val goal = HealthGoal(
        id = "1",
        name = "Muscle Gain",
        slug = "muscle-gain",
        iconEmoji = "💪"
    )
    InstaMedsTheme {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            GoalChip(goal = goal, onClick = {}, isSelected = false)
            GoalChip(goal = goal, onClick = {}, isSelected = true)
        }
    }
}

@Preview(showBackground = true, name = "Goal Chip Row")
@Composable
private fun GoalChipRowPreview() {
    val goals = listOf(
        HealthGoal("1", "Muscle Gain", "muscle-gain", iconEmoji = "💪"),
        HealthGoal("2", "Weight Loss", "weight-loss", iconEmoji = "⚖️"),
        HealthGoal("3", "Wellness", "wellness", iconEmoji = "🌿"),
        HealthGoal("4", "Immunity", "immunity", iconEmoji = "🛡️"),
        HealthGoal("5", "Energy", "energy", iconEmoji = "⚡")
    )
    InstaMedsTheme {
        GoalChipRow(
            goals = goals,
            selectedGoalId = "2",
            onGoalClick = {},
            modifier = Modifier.padding(vertical = 16.dp)
        )
    }
}

@Preview(showBackground = true, name = "Goal Filter Row")
@Composable
private fun GoalFilterRowPreview() {
    val goals = listOf(
        HealthGoal("1", "Muscle Gain", "muscle-gain", iconEmoji = "💪"),
        HealthGoal("2", "Weight Loss", "weight-loss", iconEmoji = "⚖️"),
        HealthGoal("3", "Wellness", "wellness", iconEmoji = "🌿")
    )
    InstaMedsTheme {
        GoalFilterRow(
            goals = goals,
            selectedGoalId = null,
            onGoalClick = {},
            onAllClick = {},
            modifier = Modifier.padding(vertical = 16.dp)
        )
    }
}
