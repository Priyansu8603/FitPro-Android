package com.example.fitpro.ui.profile.uicomponents

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.example.fitpro.ui.profile.uiModifiers.shimmerEffect

@Composable
fun ProfileHeaderShimmer() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxWidth()
    ) {

        // Profile Image shimmer
        Box(
            modifier = Modifier
                .size(96.dp)
                .clip(CircleShape)
                .shimmerEffect()
        )

        Spacer(Modifier.height(12.dp))

        // Name shimmer
        Box(
            modifier = Modifier
                .height(18.dp)
                .width(140.dp)
                .clip(RoundedCornerShape(6.dp))
                .shimmerEffect()
        )

        Spacer(Modifier.height(8.dp))

        // Email shimmer
        Box(
            modifier = Modifier
                .height(13.dp)
                .width(200.dp)
                .clip(RoundedCornerShape(6.dp))
                .shimmerEffect()
        )
    }
}
