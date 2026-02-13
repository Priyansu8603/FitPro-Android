package com.example.fitpro.ui.home

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Spa
import androidx.compose.ui.graphics.Color
import com.example.fitpro.data.network.dto.GoalUiModel
import com.example.fitpro.domain.models.HealthGoal

fun HealthGoal.toUiModel(): GoalUiModel {
    return GoalUiModel(
        title = name,
        icon = iconForSlug(slug),
        backgroundColor = colorForSlug(slug)
    )
}

fun List<HealthGoal>.toUiModelList(): List<GoalUiModel> =
    map { it.toUiModel() }

private fun iconForSlug(slug: String) = when (slug) {
    "muscle-gain" -> Icons.Default.FitnessCenter
    "weight-loss" -> Icons.Default.LocalFireDepartment
    "energy" -> Icons.Default.Bolt
    "wellness" -> Icons.Default.Spa
    else -> goalIcons.random()
}

private fun colorForSlug(slug: String) = when (slug) {
    "muscle-gain" -> Color(0xFFE3F2FD)
    "weight-loss" -> Color(0xFFFFEBEE)
    "energy" -> Color(0xFFFFF8E1)
    "wellness" -> Color(0xFFE8F5E9)
    else -> goalColors.random()
}

private val goalIcons = listOf(
    Icons.Default.FitnessCenter,
    Icons.Default.LocalFireDepartment,
    Icons.Default.Bolt,
    Icons.Default.Spa
)

private val goalColors = listOf(
    Color(0xFFE3F2FD),
    Color(0xFFFFEBEE),
    Color(0xFFFFF8E1),
    Color(0xFFE8F5E9)
)