@file:OptIn(ExperimentalMaterial3Api::class)

package com.dede.android_eggs.composable.appbar

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.shape.CornerBasedShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FabPosition
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScaffoldDefaults
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.unit.dp
import com.dede.android_eggs.composable.appbar.LiquidAppBarDefaults.LiquidAppBarBackButton
import com.dede.android_eggs.composable.appbar.LiquidScaffoldDefaults.liquidGlassAppBar
import com.kyant.backdrop.backdrops.LayerBackdrop
import com.kyant.backdrop.drawBackdrop
import com.kyant.backdrop.effects.blur
import com.kyant.backdrop.effects.lens
import com.kyant.backdrop.effects.vibrancy
import com.kyant.backdrop.shapes.RoundedRectangularShape

@Composable
fun LiquidScaffold(
    title: String,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    onBackClick: (() -> Unit)? = null,
    actions: @Composable RowScope.() -> Unit = {},
    bottomBar: @Composable () -> Unit = {},
    floatingActionButton: @Composable () -> Unit = {},
    floatingActionButtonPosition: FabPosition = FabPosition.End,
    snackbarHost: @Composable () -> Unit = {},
    containerColor: Color = MaterialTheme.colorScheme.background,
    contentWindowInsets: WindowInsets = ScaffoldDefaults.contentWindowInsets,
    topBarWindowInsets: WindowInsets = TopAppBarDefaults.windowInsets,
    scrollBehavior: TopAppBarScrollBehavior = TopAppBarDefaults.pinnedScrollBehavior(),
    content: @Composable (PaddingValues) -> Unit,
) {
    LiquidScaffold(
        modifier = modifier,
        topBar = {
            LiquidAppBar(
                title = title,
                subtitle = subtitle,
                modifier = Modifier.liquidGlassAppBar(),
                navigationIcon = {
                    if (onBackClick != null) {
                        LiquidAppBarBackButton(onClick = onBackClick)
                    }
                },
                actions = actions,
                windowInsets = topBarWindowInsets,
                scrollBehavior = scrollBehavior,
            )
        },
        bottomBar = bottomBar,
        floatingActionButton = floatingActionButton,
        floatingActionButtonPosition = floatingActionButtonPosition,
        snackbarHost = snackbarHost,
        containerColor = containerColor,
        contentWindowInsets = contentWindowInsets,
        scrollBehavior = scrollBehavior,
        content = content,
    )
}

@Composable
fun LiquidScaffold(
    modifier: Modifier = Modifier,
    topBar: @Composable () -> Unit = {},
    bottomBar: @Composable () -> Unit = {},
    floatingActionButton: @Composable () -> Unit = {},
    floatingActionButtonPosition: FabPosition = FabPosition.End,
    snackbarHost: @Composable () -> Unit = {},
    containerColor: Color = MaterialTheme.colorScheme.background,
    contentWindowInsets: WindowInsets = ScaffoldDefaults.contentWindowInsets,
    scrollBehavior: TopAppBarScrollBehavior? = TopAppBarDefaults.pinnedScrollBehavior(),
    content: @Composable (PaddingValues) -> Unit,
) {
    val scaffoldModifier = if (scrollBehavior != null) {
        modifier.nestedScroll(scrollBehavior.nestedScrollConnection)
    } else {
        modifier
    }

    Scaffold(
        modifier = scaffoldModifier,
        topBar = topBar,
        bottomBar = bottomBar,
        floatingActionButton = floatingActionButton,
        floatingActionButtonPosition = floatingActionButtonPosition,
        snackbarHost = snackbarHost,
        containerColor = containerColor,
        contentWindowInsets = contentWindowInsets,
        content = content,
    )
}

object LiquidScaffoldDefaults {

    @Composable
    fun Modifier.liquidGlassSurface(
        shape: Shape,
        color: Color = MaterialTheme.colorScheme.surface,
        backdrop: LayerBackdrop? = LocalLiquidGlassBackdrop.current,
    ): Modifier {
        if (!LocalLiquidGlassEnabled.current || backdrop == null) {
            return this
        }
        val safeShape = if (shape === RectangleShape) RoundedCornerShape(0.dp) else shape
        val supportsLens = safeShape is CornerBasedShape || safeShape is RoundedRectangularShape
        val blurRadius = LocalLiquidGlassBlurRadius.current
        return drawBackdrop(
            backdrop = backdrop,
            shape = { safeShape },
            effects = {
                vibrancy()
                blur(blurRadius.toPx())
                if (supportsLens) {
                    lens(12.dp.toPx(), 24.dp.toPx())
                }
            },
            onDrawSurface = { drawRect(color.copy(alpha = 0.08f)) },
        )
    }

    @Composable
    fun Modifier.liquidGlassAppBar(): Modifier {
        return liquidGlassSurface(
            shape = RoundedCornerShape(0.dp),
            color = MaterialTheme.colorScheme.surface,
        )
    }

    @Composable
    fun Modifier.liquidGlassBottomBar(): Modifier {
        return liquidGlassSurface(
            shape = RoundedCornerShape(0.dp),
            color = MaterialTheme.colorScheme.surface,
        )
    }

    @Composable
    fun Modifier.liquidGlassOverlayBackdrop(
        backdrop: LayerBackdrop? = LocalLiquidGlassOverlayBackdrop.current
            ?: LocalLiquidGlassBackdrop.current,
        fallbackColor: Color = BottomSheetDefaults.ScrimColor,
    ): Modifier {
        if (!LocalLiquidGlassEnabled.current || backdrop == null) {
            return background(fallbackColor)
        }
        val blurRadius = LocalLiquidGlassBlurRadius.current
        return drawBackdrop(
            backdrop = backdrop,
            shape = { RoundedCornerShape(0.dp) },
            effects = {
                vibrancy()
                blur(blurRadius.toPx())
                lens(12.dp.toPx(), 24.dp.toPx())
            },
            onDrawSurface = { drawRect(Color.Transparent) },
        )
    }
}
