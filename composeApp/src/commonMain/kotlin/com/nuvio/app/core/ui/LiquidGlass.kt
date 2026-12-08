package com.nuvio.app.core.ui

import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape

internal expect val usesNuvioLiquidGlass: Boolean

internal expect fun Modifier.nuvioLiquidGlass(
    shape: Shape,
    tint: Color,
    interactive: Boolean = false,
): Modifier
