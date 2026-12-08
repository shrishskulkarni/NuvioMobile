package com.nuvio.app.core.ui

import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape

internal actual val usesNuvioLiquidGlass: Boolean = false

internal actual fun Modifier.nuvioLiquidGlass(
    shape: Shape,
    tint: Color,
    interactive: Boolean,
): Modifier = this
