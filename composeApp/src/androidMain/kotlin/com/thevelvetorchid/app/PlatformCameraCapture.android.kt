package com.thevelvetorchid.app

import android.graphics.Bitmap
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import java.io.ByteArrayOutputStream

@Composable
actual fun PlatformCameraCapture(
    enabled: Boolean,
    onCaptured: (ByteArray) -> Unit,
    onUnavailable: () -> Unit
) {
    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.TakePicturePreview()) { bitmap: Bitmap? ->
        if (bitmap == null) {
            onUnavailable()
        } else {
            val output = ByteArrayOutputStream()
            bitmap.compress(Bitmap.CompressFormat.JPEG, 88, output)
            onCaptured(output.toByteArray())
        }
    }
    Button(onClick = { if (enabled) launcher.launch(null) else onUnavailable() }, enabled = enabled) {
        Text(if (enabled) "Open camera" else "Give photo consent to continue")
    }
}
