package com.dede.android_eggs.views.main.compose

import android.app.WallpaperManager
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import com.dede.android_eggs.composable.appbar.LocalHazeEnabled
import dev.chrisbanes.haze.HazeInput
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.blur.hazeBlur
import dev.chrisbanes.haze.blur.materials.HazeMaterials
import dev.chrisbanes.haze.hazeSource
import dev.chrisbanes.haze.rememberHazeState

val LocalWallpaperHazeState = staticCompositionLocalOf { HazeState() }

@Composable
fun WallpaperBackdrop(
    modifier: Modifier = Modifier,
    hazeState: HazeState = rememberHazeState(),
) {
    val context = LocalContext.current
    val wallpaper = remember(context) {
        WallpaperManager.getInstance(context).drawable
    }

    Box(modifier = modifier) {
        if (wallpaper != null) {
            DrawableImage(
                drawable = wallpaper,
                contentDescription = null,
                modifier = Modifier
                    .fillMaxSize()
                    .hazeSource(hazeState),
                contentScale = ContentScale.Crop,
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .hazeBlur(
                        input = HazeInput.Sources(hazeState),
                        style = HazeMaterials.thick(
                            MaterialTheme.colorScheme.background.copy(alpha = 0.28f)
                        ),
                    ),
            )
        }
    }
}

@Composable
fun Modifier.hazeWallpaperCard(
    state: HazeState = LocalWallpaperHazeState.current,
    shape: Shape = MaterialTheme.shapes.extraLarge,
): Modifier {
    if (!LocalHazeEnabled.current) return this
    return clip(shape).hazeBlur(
        input = HazeInput.Sources(state),
        style = HazeMaterials.thin(MaterialTheme.colorScheme.surface.copy(alpha = 0.16f)),
    )
}
