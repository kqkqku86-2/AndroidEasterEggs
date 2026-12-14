package com.dede.android_eggs.composable.appbar

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.dede.android_eggs.composable.appbar.LiquidScaffoldDefaults.liquidGlassSurface

@Composable
fun LiquidFloatingSurface(
    modifier: Modifier = Modifier,
    shape: Shape = CircleShape,
    elevation: Dp = 6.dp,
    containerColor: Color = MaterialTheme.colorScheme.surfaceContainerHigh,
    contentColor: Color = MaterialTheme.colorScheme.onSurface,
    content: @Composable () -> Unit,
) {
    val glassEnabled = LocalLiquidGlassEnabled.current
    Surface(
        modifier = if (glassEnabled) {
            modifier.liquidGlassSurface(shape, containerColor)
        } else {
            modifier
        },
        shape = shape,
        color = if (glassEnabled) Color.Transparent else containerColor,
        contentColor = contentColor,
        tonalElevation = if (glassEnabled) 0.dp else elevation,
        shadowElevation = if (glassEnabled) 0.dp else elevation,
        content = content,
    )
}
