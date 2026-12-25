package com.thevelvetorchid.app

import androidx.compose.runtime.Composable

@Composable
expect fun PlatformCameraCapture(
    enabled: Boolean,
    onCaptured: () -> Unit,
    onUnavailable: () -> Unit
)
