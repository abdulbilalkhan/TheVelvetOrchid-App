package com.thevelvetorchid.app

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
actual fun PlatformCameraCapture(
    enabled: Boolean,
    onCaptured: () -> Unit,
    onUnavailable: () -> Unit
) {
    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.TakePicturePreview()) { bitmap ->
        if (bitmap != null) onCaptured() else onUnavailable()
    }
    Button(onClick = { if (enabled) launcher.launch(null) else onUnavailable() }, enabled = enabled) {
        Text(if (enabled) "Open camera" else "Give photo consent to continue")
    }
}
