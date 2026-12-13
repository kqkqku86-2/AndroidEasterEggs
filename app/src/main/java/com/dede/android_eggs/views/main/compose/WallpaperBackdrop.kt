package com.dede.android_eggs.views.main.compose

import android.graphics.drawable.Drawable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.layout.ContentScale
import com.dede.android_eggs.composable.appbar.LocalHazeEnabled
import com.dede.android_eggs.composable.appbar.LocalHazeBlurRadius
import com.dede.android_eggs.composable.appbar.HazeScaffoldDefaults.liquidGlassSurface
import com.kyant.backdrop.backdrops.LayerBackdrop
import com.kyant.backdrop.backdrops.layerBackdrop
import dev.chrisbanes.haze.HazeInput
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.blur.hazeBlur
import dev.chrisbanes.haze.blur.materials.HazeMaterials
import dev.chrisbanes.haze.hazeSource
import dev.chrisbanes.haze.rememberHazeState

@Composable
fun WallpaperBackdrop(
    modifier: Modifier = Modifier,
    hazeState: HazeState = rememberHazeState(),
    wallpaper: Drawable?,
    glassBackdrop: LayerBackdrop,
) {
    val blurRadiusDp = LocalHazeBlurRadius.current
    Box(modifier = modifier) {
        if (wallpaper != null) {
            DrawableImage(
                drawable = wallpaper,
                contentDescription = null,
                modifier = Modifier
                    .fillMaxSize()
                    .layerBackdrop(glassBackdrop)
                    .hazeSource(hazeState),
                contentScale = ContentScale.Crop,
            )
            if (LocalHazeEnabled.current) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .hazeBlur(
                            input = HazeInput.Sources(hazeState),
                            style = HazeMaterials.thin(Color.Transparent).then {
                                blurRadius(blurRadiusDp)
                            },
                        ),
                )
            }
        }
    }
}

@Composable
fun Modifier.liquidGlassWallpaperCard(
    shape: Shape = MaterialTheme.shapes.extraLarge,
): Modifier {
    return liquidGlassSurface(
        shape = shape,
        color = MaterialTheme.colorScheme.surface,
    )
}
