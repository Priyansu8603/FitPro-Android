package com.example.fitpro.utils

import androidx.compose.runtime.Composable
import android.app.Activity
import android.content.Context
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.remember
import androidx.core.app.ActivityCompat

@Composable
fun rememberPermissionHandler(
    permission: String,
    context: Context,
    onResult: (PermissionResult) -> Unit
): PermissionRequester {

    val launcher =
        rememberLauncherForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { granted ->
            if (granted) {
                onResult(PermissionResult.GRANTED)
            } else {
                val permanentlyDenied =
                    !ActivityCompat.shouldShowRequestPermissionRationale(
                        context as Activity,
                        permission
                    )

                onResult(
                    if (permanentlyDenied)
                        PermissionResult.PERMANENTLY_DENIED
                    else
                        PermissionResult.DENIED
                )
            }
        }

    return remember {
        PermissionRequester {
            launcher.launch(permission)
        }
    }
}

class PermissionRequester(
    val request: () -> Unit
)

enum class PermissionResult {
    GRANTED,
    DENIED,
    PERMANENTLY_DENIED
}
