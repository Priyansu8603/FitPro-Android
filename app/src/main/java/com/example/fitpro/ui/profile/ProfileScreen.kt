package com.example.fitpro.ui.profile

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.fitpro.ui.components.TopBar
import com.example.fitpro.ui.profile.uicomponents.ProfileHeader
import com.example.fitpro.ui.profile.uicomponents.ProfileHeaderShimmer
import com.example.fitpro.ui.profile.uicomponents.ProfileItem
import com.example.fitpro.viewmodel.ProfileViewModel


@Composable
fun ProfileScreen(
    modifier: Modifier = Modifier,
    onBackClick: () -> Unit,
    onNavigate: (ProfileUiEvent) -> Unit,
    viewModel: ProfileViewModel = hiltViewModel()
) {

    val uiState by viewModel.profileUiState.collectAsState()
    val profile = uiState.profile
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        viewModel.loadProfile()
    }

    LaunchedEffect(Unit) {
        viewModel.profileUiEvent.collect { event ->
            onNavigate(event)
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF7F8FA))
    ) {

        TopBar(title = "Profile") {
            onBackClick()
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(vertical = 24.dp)
        ) {

            item {
                when {
                    uiState.isLoading -> {
                        ProfileHeaderShimmer()
                    }

                    uiState.profile != null -> {
                        ProfileHeader(
                            name = profile?.fullName ?: "",
                            email = profile?.email ?: "",
                            imageUrl = profile?.profileImageUrl ?: ""
                        )
                    }

                    else -> {
                        Toast.makeText(context, "${uiState.errorMessage}", Toast.LENGTH_SHORT)
                            .show()
                        ProfileHeader(
                            name = "",
                            email = "",
                            imageUrl = ""
                        )
                    }
                }

                Spacer(Modifier.height(32.dp))

                ProfileItem("My Orders", Icons.Default.Receipt) {
                    viewModel.onProfileItemClick(ProfileUiEvent.NavigateToOrders)
                }
                ProfileItem("Loyalty Points", Icons.Default.CurrencyRupee) {
                    viewModel.onProfileItemClick(ProfileUiEvent.NavigateToSettings)
                }
                ProfileItem("Account Settings", Icons.Default.Settings) {
                    viewModel.onProfileItemClick(ProfileUiEvent.NavigateToSettings)
                }
                ProfileItem("Edit Profile", Icons.Default.Person) {
                    viewModel.onProfileItemClick(ProfileUiEvent.NavigateToEditProfile)
                }
                ProfileItem("Contact", Icons.Default.Email) {
                    viewModel.onProfileItemClick(ProfileUiEvent.NavigateToHelp)
                }
                ProfileItem("Share App", Icons.Default.Share) {
                    viewModel.onProfileItemClick(ProfileUiEvent.NavigateToHelp)
                }
                ProfileItem("Help & Support", Icons.Default.SupportAgent) {
                    viewModel.onProfileItemClick(ProfileUiEvent.NavigateToHelp)
                }
                Spacer(Modifier.weight(1f))

            }
        }
    }
}
