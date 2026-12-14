package com.dede.android_eggs.views.main.compose

import android.graphics.drawable.Drawable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.layout.ContentScale
import com.dede.android_eggs.composable.appbar.LocalLiquidGlassBlurRadius
import com.dede.android_eggs.composable.appbar.LocalLiquidGlassEnabled
import com.dede.android_eggs.composable.appbar.LiquidScaffoldDefaults.liquidGlassSurface
import com.kyant.backdrop.backdrops.LayerBackdrop
import com.kyant.backdrop.backdrops.layerBackdrop
import com.kyant.backdrop.drawBackdrop
import com.kyant.backdrop.effects.blur
import com.kyant.backdrop.effects.vibrancy

@Composable
fun WallpaperBackdrop(
    modifier: Modifier = Modifier,
    wallpaper: Drawable?,
    glassBackdrop: LayerBackdrop,
) {
    val blurRadiusDp = LocalLiquidGlassBlurRadius.current
    Box(modifier = modifier) {
        if (wallpaper != null) {
            DrawableImage(
                drawable = wallpaper,
                contentDescription = null,
                modifier = Modifier
                    .fillMaxSize()
                    .layerBackdrop(glassBackdrop),
                contentScale = ContentScale.Crop,
            )
            if (LocalLiquidGlassEnabled.current) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .drawBackdrop(
                            backdrop = glassBackdrop,
                            shape = { RectangleShape },
                            effects = {
                                vibrancy()
                                blur(blurRadiusDp.toPx())
                            },
                            onDrawSurface = { drawRect(Color.Transparent) },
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
