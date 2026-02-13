package com.example.fitpro.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fitpro.ui.theme.*

/**
 * FitPro logo for auth screens.
 *
 * @param modifier Modifier for the component
 */
@Composable
fun FitProLogo(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.semantics { contentDescription = "FitPro logo" },
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Logo icon
        Box(
            modifier = Modifier
                .size(80.dp)
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(Primary, PrimaryDark)
                    ),
                    shape = RoundedCornerShape(20.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.FitnessCenter,
                contentDescription = null,
                tint = OnPrimary,
                modifier = Modifier.size(48.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Logo text
        Text(
            text = "FitPro",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = Primary
        )

        Text(
            text = "Supplements",
            fontSize = 14.sp,
            color = TextSecondary,
            letterSpacing = 2.sp
        )
    }
}

/**
 * Auth button - primary or secondary style.
 *
 * @param text Button text
 * @param onClick Callback when button is tapped
 * @param isPrimary Whether to use primary (filled) or secondary (outlined) style
 * @param modifier Modifier for the component
 * @param enabled Whether button is enabled
 * @param isLoading Whether to show loading indicator
 */
@Composable
fun AuthButton(
    text: String,
    onClick: () -> Unit,
    isPrimary: Boolean = true,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    isLoading: Boolean = false
) {
    if (isPrimary) {
        Button(
            onClick = onClick,
            modifier = modifier
                .fillMaxWidth()
                .height(48.dp)
                .semantics { contentDescription = text },
            enabled = enabled && !isLoading,
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Primary,
                disabledContainerColor = Primary.copy(alpha = 0.5f)
            )
        ) {
            if (isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(24.dp),
                    color = OnPrimary,
                    strokeWidth = 2.dp
                )
            } else {
                Text(
                    text = text,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    } else {
        OutlinedButton(
            onClick = onClick,
            modifier = modifier
                .fillMaxWidth()
                .height(48.dp)
                .semantics { contentDescription = text },
            enabled = enabled && !isLoading,
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = Primary
            )
        ) {
            if (isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(24.dp),
                    color = Primary,
                    strokeWidth = 2.dp
                )
            } else {
                Text(
                    text = text,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

/**
 * Auth text field for email, password, etc.
 *
 * @param value Current value
 * @param onValueChange Callback when value changes
 * @param label Field label
 * @param modifier Modifier for the component
 * @param placeholder Placeholder text
 * @param isPassword Whether this is a password field
 * @param keyboardType Keyboard type
 * @param imeAction IME action
 * @param onImeAction Callback for IME action
 * @param isError Whether field has error
 * @param errorMessage Error message to display
 * @param enabled Whether field is enabled
 */
@Composable
fun AuthTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    placeholder: String = "",
    isPassword: Boolean = false,
    keyboardType: KeyboardType = KeyboardType.Text,
    imeAction: ImeAction = ImeAction.Next,
    onImeAction: () -> Unit = {},
    isError: Boolean = false,
    errorMessage: String? = null,
    enabled: Boolean = true
) {
    var passwordVisible by remember { mutableStateOf(false) }

    Column(modifier = modifier.fillMaxWidth()) {
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier
                .fillMaxWidth()
                .semantics { contentDescription = label },
            label = { Text(label) },
            placeholder = if (placeholder.isNotEmpty()) {
                { Text(placeholder, color = TextTertiary) }
            } else null,
            singleLine = true,
            enabled = enabled,
            isError = isError,
            visualTransformation = if (isPassword && !passwordVisible) {
                PasswordVisualTransformation()
            } else {
                VisualTransformation.None
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = if (isPassword) KeyboardType.Password else keyboardType,
                imeAction = imeAction
            ),
            keyboardActions = KeyboardActions(
                onDone = { onImeAction() },
                onNext = { onImeAction() },
                onGo = { onImeAction() }
            ),
            trailingIcon = if (isPassword) {
                {
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(
                            imageVector = if (passwordVisible) {
                                Icons.Default.Visibility
                            } else {
                                Icons.Default.VisibilityOff
                            },
                            contentDescription = if (passwordVisible) "Hide password" else "Show password",
                            tint = TextSecondary
                        )
                    }
                }
            } else null,
            leadingIcon = {
                Icon(
                    imageVector = when {
                        isPassword -> Icons.Default.Lock
                        keyboardType == KeyboardType.Email -> Icons.Default.Email
                        keyboardType == KeyboardType.Phone -> Icons.Default.Phone
                        else -> Icons.Default.Person
                    },
                    contentDescription = null,
                    tint = if (isError) Error else TextSecondary
                )
            },
            shape = RoundedCornerShape(8.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Primary,
                unfocusedBorderColor = Outline,
                errorBorderColor = Error,
                focusedLabelColor = Primary,
                cursorColor = Primary
            )
        )

        // Error message
        if (isError && errorMessage != null) {
            Text(
                text = errorMessage,
                fontSize = 12.sp,
                color = Error,
                modifier = Modifier.padding(start = 16.dp, top = 4.dp)
            )
        }
    }
}

/**
 * Social login button.
 *
 * @param icon Icon for the social platform
 * @param text Button text
 * @param onClick Callback when button is tapped
 * @param modifier Modifier for the component
 */
@Composable
fun SocialLoginButton(
    icon: @Composable () -> Unit,
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(48.dp)
            .semantics { contentDescription = text },
        shape = RoundedCornerShape(8.dp),
        colors = ButtonDefaults.outlinedButtonColors(
            contentColor = TextPrimary
        )
    ) {
        icon()
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = text,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

/**
 * Divider with text in the middle.
 *
 * @param text Text to display
 * @param modifier Modifier for the component
 */
@Composable
fun OrDivider(
    text: String = "OR",
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Divider(
            modifier = Modifier.weight(1f),
            color = Divider
        )
        Text(
            text = text,
            fontSize = 12.sp,
            color = TextTertiary,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        Divider(
            modifier = Modifier.weight(1f),
            color = Divider
        )
    }
}

/**
 * Auth screen footer with terms and privacy links.
 *
 * @param onTermsClick Callback when terms is tapped
 * @param onPrivacyClick Callback when privacy is tapped
 * @param modifier Modifier for the component
 */
@Composable
fun AuthFooter(
    onTermsClick: () -> Unit,
    onPrivacyClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "By continuing, you agree to our",
            fontSize = 12.sp,
            color = TextSecondary,
            textAlign = TextAlign.Center
        )
        Row(
            horizontalArrangement = Arrangement.Center
        ) {
            TextButton(onClick = onTermsClick) {
                Text(
                    text = "Terms of Service",
                    fontSize = 12.sp,
                    color = Primary
                )
            }
            Text(
                text = "and",
                fontSize = 12.sp,
                color = TextSecondary,
                modifier = Modifier.align(Alignment.CenterVertically)
            )
            TextButton(onClick = onPrivacyClick) {
                Text(
                    text = "Privacy Policy",
                    fontSize = 12.sp,
                    color = Primary
                )
            }
        }
    }
}

// =============================================================================
// PREVIEWS
// =============================================================================

@Preview(showBackground = true, name = "FitPro Logo")
@Composable
private fun FitProLogoPreview() {
    InstaMedsTheme {
        FitProLogo(modifier = Modifier.padding(32.dp))
    }
}

@Preview(showBackground = true, name = "Auth Buttons")
@Composable
private fun AuthButtonsPreview() {
    InstaMedsTheme {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            AuthButton(text = "Login", onClick = {}, isPrimary = true)
            AuthButton(text = "Sign Up", onClick = {}, isPrimary = false)
            AuthButton(text = "Loading...", onClick = {}, isLoading = true)
        }
    }
}

@Preview(showBackground = true, name = "Auth Text Fields")
@Composable
private fun AuthTextFieldsPreview() {
    InstaMedsTheme {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            AuthTextField(
                value = "",
                onValueChange = {},
                label = "Email",
                keyboardType = KeyboardType.Email
            )
            AuthTextField(
                value = "password123",
                onValueChange = {},
                label = "Password",
                isPassword = true
            )
            AuthTextField(
                value = "invalid",
                onValueChange = {},
                label = "Email",
                isError = true,
                errorMessage = "Please enter a valid email"
            )
        }
    }
}

@Preview(showBackground = true, name = "Or Divider")
@Composable
private fun OrDividerPreview() {
    InstaMedsTheme {
        OrDivider(modifier = Modifier.padding(16.dp))
    }
}

@Preview(showBackground = true, name = "Auth Footer")
@Composable
private fun AuthFooterPreview() {
    InstaMedsTheme {
        AuthFooter(
            onTermsClick = {},
            onPrivacyClick = {},
            modifier = Modifier.padding(16.dp)
        )
    }
}
