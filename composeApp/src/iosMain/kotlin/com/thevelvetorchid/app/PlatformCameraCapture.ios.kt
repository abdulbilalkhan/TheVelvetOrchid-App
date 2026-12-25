package com.thevelvetorchid.app

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
actual fun PlatformCameraCapture(
    enabled: Boolean,
    onCaptured: (ByteArray) -> Unit,
    onUnavailable: () -> Unit
) {
    Button(onClick = onUnavailable, enabled = enabled) {
        Text(if (enabled) "Camera capture unavailable in this preview" else "Give photo consent to continue")
    }
}
