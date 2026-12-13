package com.dede.android_eggs.composable.appbar

import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.dp
import com.kyant.backdrop.backdrops.LayerBackdrop
import dev.chrisbanes.haze.HazeState

/**
 * Whether real-time blur and Liquid Glass effects are enabled across app surfaces.
 */
val LocalHazeEnabled = compositionLocalOf { false }

val LocalHazeBlurRadius = compositionLocalOf { 24.dp }

val LocalLiquidGlassBackdrop = staticCompositionLocalOf<LayerBackdrop?> { null }

/**
 * The [HazeState] of the nearest [HazeScaffold], provided to its content scope.
 *
 * Its source is the scaffold content, so the scaffold bars and anything opened from that content
 * blur it. Overlays which have to blur the whole window instead read [LocalOverlayHazeState].
 *
 * Composition locals propagate into popup windows, so effects inside popups can share the
 * same state as the sources in the main window without parameter threading.
 */
val LocalHazeState = staticCompositionLocalOf { HazeState() }