package com.example.fitpro.ui.auth

import android.content.pm.ActivityInfo
import android.widget.Toast
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.fitpro.ui.components.LockScreenOrientation
import com.example.fitpro.viewmodel.AuthViewModel

private const val OTP_LENGTH = 4
private const val RESEND_TIMEOUT_SECONDS = 120

@Composable
fun OtpVerificationScreen(
    phoneNumber: String,
    authViewModel: AuthViewModel = hiltViewModel(),
    onOtpVerified: () -> Unit = {},
    onResendClick: () -> Unit = {}
) {
    LockScreenOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT)

    var otpValue by rememberSaveable { mutableStateOf("") }
    var remainingSeconds by rememberSaveable { mutableStateOf(RESEND_TIMEOUT_SECONDS) }

    val focusRequester = remember { FocusRequester() }
    val keyboardController = LocalSoftwareKeyboardController.current
    val context = LocalContext.current

    LaunchedEffect(remainingSeconds) {
        if (remainingSeconds > 0) {
            kotlinx.coroutines.delay(1_000)
            remainingSeconds--
        }
    }
    LaunchedEffect(Unit) {
        authViewModel.otpEvent.collect { event ->
            when (event) {
                OtpUiEvent.Success -> onOtpVerified()
                is OtpUiEvent.ShowError ->
                    Toast.makeText(context, event.message, Toast.LENGTH_SHORT).show()
            }
        }
    }

    Surface(
        modifier = Modifier
            .fillMaxSize()
            .imePadding(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = "Verify OTP",
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily(Font(R.font.poppins_bold))
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Enter the 4-digit code sent to your phone",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(32.dp))

            // OTP INPUT
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) {
                        focusRequester.requestFocus()
                        keyboardController?.show()
                    },
                contentAlignment = Alignment.Center
            ) {

                HiddenOtpTextField(
                    otpValue = otpValue,
                    onOtpChange = { otpValue = it },
                    focusRequester = focusRequester
                )

                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    repeat(OTP_LENGTH) { index ->
                        OtpDigitBox(
                            digit = otpValue.getOrNull(index)?.toString().orEmpty(),
                            isFocused = index == otpValue.length.coerceAtMost(OTP_LENGTH - 1)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = { authViewModel.verifyOtp(phoneNumber = phoneNumber, otpValue) },
                enabled = otpValue.length == OTP_LENGTH,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text("Verify")
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (remainingSeconds > 0) {
                Text(
                    text = "Resend OTP in ${formatTime(remainingSeconds)}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            } else {
                TextButton(
                    onClick = {
                        otpValue = ""
                        remainingSeconds = RESEND_TIMEOUT_SECONDS
                        onResendClick()
                        focusRequester.requestFocus()
                        keyboardController?.show()
                    }
                ) {
                    Text("Resend OTP")
                }
            }
        }
    }

    LaunchedEffect(Unit) {
        focusRequester.requestFocus()
    }
}

private fun formatTime(seconds: Int): String {
    val minutes = seconds / 60
    val remaining = seconds % 60
    return "%02d:%02d".format(minutes, remaining)
}


@Composable
private fun HiddenOtpTextField(
    otpValue: String,
    onOtpChange: (String) -> Unit,
    focusRequester: FocusRequester
) {
    TextField(
        value = otpValue,
        onValueChange = { raw ->
            onOtpChange(
                raw
                    .filter { it.isDigit() }
                    .take(OTP_LENGTH)
            )
        },
        modifier = Modifier
            .size(1.dp)
            .focusRequester(focusRequester),
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.NumberPassword
        ),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.Transparent,
            unfocusedContainerColor = Color.Transparent,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent
        )
    )
}

@Composable
fun OtpDigitBox(
    digit: String,
    isFocused: Boolean
) {
    val primary = MaterialTheme.colorScheme.primary

    val elevation by animateFloatAsState(
        targetValue = if (isFocused) 18f else 0f,
        label = "elevation"
    )

    val scale by animateFloatAsState(
        targetValue = if (isFocused) 1.08f else 1f,
        label = "scale"
    )

    val borderColor by animateColorAsState(
        targetValue = if (isFocused) primary
        else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f),
        label = "borderColor"
    )

    Box(
        modifier = Modifier
            .size(56.dp)
            .scale(scale)
            .graphicsLayer {
                shadowElevation = elevation
                shape = RoundedCornerShape(12.dp)
                clip = false
                ambientShadowColor = primary
                spotShadowColor = primary
            }
            .background(
                color = MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(12.dp)
            )
            .border(
                width = 2.dp,
                color = borderColor,
                shape = RoundedCornerShape(12.dp)
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = digit,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
    }
}
