package com.example.fitpro.ui.healthGoals

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Spa
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.fitpro.data.network.dto.GoalUiModel
import com.example.fitpro.ui.components.TopBar
import com.example.fitpro.ui.home.uicomponents.GoalItem

@Composable
fun HealthGoalsScreen(
    modifier: Modifier = Modifier,
    onBackClick: () -> Unit
) {
    val goals = remember {
        listOf(
            GoalUiModel("Muscle", Icons.Default.FitnessCenter, Color(0xFFE3F2FD)),
            GoalUiModel("Weight", Icons.Default.LocalFireDepartment, Color(0xFFFFEBEE)),
            GoalUiModel("Energy", Icons.Default.Bolt, Color(0xFFFFF8E1)),
            GoalUiModel("Wellness", Icons.Default.Spa, Color(0xFFE8F5E9)),
            GoalUiModel("Muscle", Icons.Default.FitnessCenter, Color(0xFFE3F2FD)),
            GoalUiModel("Weight", Icons.Default.LocalFireDepartment, Color(0xFFFFEBEE)),
            GoalUiModel("Energy", Icons.Default.Bolt, Color(0xFFFFF8E1)),
            GoalUiModel("Wellness", Icons.Default.Spa, Color(0xFFE8F5E9)),
            GoalUiModel("Wellness", Icons.Default.Spa, Color(0xFFE8F5E9)),
            GoalUiModel("Muscle", Icons.Default.FitnessCenter, Color(0xFFE3F2FD)),
            GoalUiModel("Weight", Icons.Default.LocalFireDepartment, Color(0xFFFFEBEE)),
            GoalUiModel("Energy", Icons.Default.Bolt, Color(0xFFFFF8E1)),
            GoalUiModel("Wellness", Icons.Default.Spa, Color(0xFFE8F5E9)),
            GoalUiModel("Wellness", Icons.Default.Spa, Color(0xFFE8F5E9)),
            GoalUiModel("Muscle", Icons.Default.FitnessCenter, Color(0xFFE3F2FD)),
            GoalUiModel("Weight", Icons.Default.LocalFireDepartment, Color(0xFFFFEBEE)),
            GoalUiModel("Energy", Icons.Default.Bolt, Color(0xFFFFF8E1)),
            GoalUiModel("Wellness", Icons.Default.Spa, Color(0xFFE8F5E9))
        )
    }


    TopBar(title = "Health Goals") {
        onBackClick()
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF7F8FA))
    ) {

        TopBar("Health Goals") { onBackClick() }

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(
                items = goals,
            ) { goal->
                GoalItem(
                    modifier = Modifier.weight(1f),
                    goal = goal,
                    onClick = {}
                )
            }
        }
    }

}