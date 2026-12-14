package com.dede.android_eggs.composable.appbar

import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.dp
import com.kyant.backdrop.backdrops.LayerBackdrop

/**
 * Whether Liquid Glass effects are enabled across app surfaces.
 */
val LocalLiquidGlassEnabled = compositionLocalOf { false }

val LocalLiquidGlassBlurRadius = compositionLocalOf { 24.dp }

val LocalLiquidGlassBackdrop = staticCompositionLocalOf<LayerBackdrop?> { null }
val LocalLiquidGlassOverlayBackdrop = staticCompositionLocalOf<LayerBackdrop?> { null }