package com.example.fitpro.ui.profile.uicomponents

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.fitpro.R

@Composable
fun ProfileHeader(
    name: String?,
    email: String?,
    imageUrl:String?
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxWidth()
    ) {
        AsyncImage(
            model = imageUrl?.takeIf { it.isNotBlank() } ?: R.drawable.profile,
            contentDescription = "Profile",
            modifier = Modifier
                .size(96.dp)
                .clip(CircleShape)
        )

        Spacer(Modifier.height(12.dp))

        Text(
            text = if(name.isNullOrBlank())"undefined Name" else name,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily(Font(R.font.poppins_bold))
        )

        Text(
            text = if (email.isNullOrBlank())"undefined Email" else email,
            fontSize = 13.sp,
            color = Color.Gray,
            fontFamily = FontFamily(Font(R.font.poppins_medium))

        )
    }
}
