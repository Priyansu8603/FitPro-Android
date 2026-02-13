package com.example.fitpro.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.fitpro.ui.theme.*

/**
 * User data for profile display.
 */
data class User(
    val id: String,
    val name: String,
    val email: String,
    val phone: String? = null,
    val avatarUrl: String? = null,
    val isVerified: Boolean = false
)

/**
 * Profile header with avatar and user info.
 *
 * @param user User data (null for guest)
 * @param modifier Modifier for the component
 * @param onEditClick Callback when edit button is tapped
 */
@Composable
fun ProfileHeader(
    user: User?,
    modifier: Modifier = Modifier,
    onEditClick: (() -> Unit)? = null
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(24.dp)
            .semantics { contentDescription = "Profile header${user?.let { ", ${it.name}" } ?: ", Guest"}" },
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Avatar
        Box(
            contentAlignment = Alignment.BottomEnd
        ) {
            if (user?.avatarUrl != null) {
                AsyncImage(
                    model = user.avatarUrl,
                    contentDescription = "Profile picture",
                    modifier = Modifier
                        .size(80.dp)
                        .clip(CircleShape)
                        .background(SurfaceVariant),
                    contentScale = ContentScale.Crop
                )
            } else {
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .background(Primary.copy(alpha = 0.1f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = null,
                        tint = Primary,
                        modifier = Modifier.size(40.dp)
                    )
                }
            }

            // Edit button
            if (onEditClick != null && user != null) {
                IconButton(
                    onClick = onEditClick,
                    modifier = Modifier
                        .size(28.dp)
                        .background(Primary, CircleShape)
                ) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = "Edit profile",
                        tint = OnPrimary,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // User name
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = user?.name ?: "Guest User",
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextPrimary
            )
            if (user?.isVerified == true) {
                Icon(
                    imageVector = Icons.Default.Verified,
                    contentDescription = "Verified",
                    tint = Primary,
                    modifier = Modifier.size(20.dp)
                )
            }
        }

        // Email
        if (user?.email != null) {
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = user.email,
                fontSize = 14.sp,
                color = TextSecondary
            )
        }

        // Phone
        if (user?.phone != null) {
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = user.phone,
                fontSize = 14.sp,
                color = TextSecondary
            )
        }
    }
}

/**
 * Profile menu item with icon, title, and chevron.
 *
 * @param icon Icon for the menu item
 * @param title Title text
 * @param onClick Callback when item is tapped
 * @param modifier Modifier for the component
 * @param subtitle Optional subtitle text
 * @param showChevron Whether to show chevron icon
 * @param badge Optional badge text
 */
@Composable
fun ProfileMenuItem(
    icon: ImageVector,
    title: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    showChevron: Boolean = true,
    badge: String? = null
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(56.dp)
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp)
            .semantics { contentDescription = title },
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Icon
        Box(
            modifier = Modifier
                .size(40.dp)
                .background(Primary.copy(alpha = 0.1f), RoundedCornerShape(8.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = Primary,
                modifier = Modifier.size(24.dp)
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        // Title and subtitle
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = TextPrimary
            )
            if (subtitle != null) {
                Text(
                    text = subtitle,
                    fontSize = 13.sp,
                    color = TextSecondary
                )
            }
        }

        // Badge
        if (badge != null) {
            Surface(
                color = Secondary,
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = badge,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = OnSecondary,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
        }

        // Chevron
        if (showChevron) {
            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = null,
                tint = TextTertiary
            )
        }
    }
}

/**
 * Profile section with grouped menu items.
 *
 * @param title Section title
 * @param modifier Modifier for the component
 * @param content Menu items content
 */
@Composable
fun ProfileSection(
    title: String,
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = title.uppercase(),
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            color = TextTertiary,
            letterSpacing = 0.5.sp,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(0.dp),
            colors = CardDefaults.cardColors(containerColor = CardBackground)
        ) {
            Column {
                content()
            }
        }
    }
}

/**
 * Logout button for profile screen.
 *
 * @param onClick Callback when button is tapped
 * @param modifier Modifier for the component
 */
@Composable
fun LogoutButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(56.dp)
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp)
            .semantics { contentDescription = "Logout" },
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.Default.ExitToApp,
            contentDescription = null,
            tint = Error,
            modifier = Modifier.size(24.dp)
        )

        Spacer(modifier = Modifier.width(12.dp))

        Text(
            text = "Logout",
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            color = Error
        )
    }
}

/**
 * Guest prompt card for unauthenticated users.
 *
 * @param onLoginClick Callback when login button is tapped
 * @param onSignUpClick Callback when sign up button is tapped
 * @param modifier Modifier for the component
 */
@Composable
fun GuestPromptCard(
    onLoginClick: () -> Unit,
    onSignUpClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Primary.copy(alpha = 0.05f))
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = Icons.Default.Person,
                contentDescription = null,
                tint = Primary,
                modifier = Modifier.size(48.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Sign in to unlock all features",
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextPrimary,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Track orders, save favorites, and get personalized recommendations",
                fontSize = 14.sp,
                color = TextSecondary,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = onSignUpClick,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("Sign Up")
                }
                Button(
                    onClick = onLoginClick,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Primary)
                ) {
                    Text("Login")
                }
            }
        }
    }
}

// =============================================================================
// PREVIEWS
// =============================================================================

@Preview(showBackground = true, name = "Profile Header")
@Composable
private fun ProfileHeaderPreview() {
    val user = User(
        id = "1",
        name = "John Doe",
        email = "john.doe@example.com",
        phone = "+91 9876543210",
        isVerified = true
    )
    InstaMedsTheme {
        ProfileHeader(
            user = user,
            onEditClick = {}
        )
    }
}

@Preview(showBackground = true, name = "Profile Header - Guest")
@Composable
private fun ProfileHeaderGuestPreview() {
    InstaMedsTheme {
        ProfileHeader(user = null)
    }
}

@Preview(showBackground = true, name = "Profile Menu Item")
@Composable
private fun ProfileMenuItemPreview() {
    InstaMedsTheme {
        Column {
            ProfileMenuItem(
                icon = Icons.Default.ShoppingBag,
                title = "My Orders",
                subtitle = "View order history",
                onClick = {}
            )
            ProfileMenuItem(
                icon = Icons.Default.Favorite,
                title = "Wishlist",
                badge = "3",
                onClick = {}
            )
            ProfileMenuItem(
                icon = Icons.Default.Settings,
                title = "Settings",
                onClick = {}
            )
        }
    }
}

@Preview(showBackground = true, name = "Profile Section")
@Composable
private fun ProfileSectionPreview() {
    InstaMedsTheme {
        ProfileSection(title = "Account") {
            ProfileMenuItem(
                icon = Icons.Default.ShoppingBag,
                title = "My Orders",
                onClick = {}
            )
            Divider(color = Divider)
            ProfileMenuItem(
                icon = Icons.Default.Favorite,
                title = "Wishlist",
                onClick = {}
            )
        }
    }
}

@Preview(showBackground = true, name = "Guest Prompt")
@Composable
private fun GuestPromptPreview() {
    InstaMedsTheme {
        GuestPromptCard(
            onLoginClick = {},
            onSignUpClick = {}
        )
    }
}
