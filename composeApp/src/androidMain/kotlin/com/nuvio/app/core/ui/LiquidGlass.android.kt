package com.nuvio.app.core.ui

import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import com.wexpa.liquidglass.Glass
import com.wexpa.liquidglass.glassEffect

internal actual val usesNuvioLiquidGlass: Boolean = true

internal actual fun Modifier.nuvioLiquidGlass(
    shape: Shape,
    tint: Color,
    interactive: Boolean,
): Modifier = glassEffect(
    glass = Glass.Regular.tint(tint).interactive(interactive),
    shape = shape,
)
