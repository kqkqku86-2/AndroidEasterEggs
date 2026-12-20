package com.dede.android_eggs.composable.liquid

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.CornerBasedShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.RectangleShape
import com.kyant.backdrop.shapes.RoundedRectangularShape
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderColors
import androidx.compose.material3.SliderState
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.Dp
import com.dede.android_eggs.composable.appbar.LocalLiquidGlassBackdrop
import com.kyant.backdrop.backdrops.LayerBackdrop
import com.kyant.backdrop.drawBackdrop
import com.kyant.backdrop.effects.blur
import com.kyant.backdrop.effects.lens
import com.kyant.backdrop.effects.vibrancy

@Composable
fun LiquidButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    shape: Shape = CircleShape,
    surfaceColor: Color? = null,
    contentPadding: Dp = 16.dp,
    content: @Composable RowScope.() -> Unit,
) {
    val backdrop = LocalLiquidGlassBackdrop.current
    Row(
        modifier
            .liquidSurface(backdrop, shape, surfaceColor)
            .clip(shape)
            .clickable(enabled = enabled, role = Role.Button, onClick = onClick)
            .height(48.dp)
            .padding(horizontal = contentPadding),
        horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.CenterVertically,
        content = content,
    )
}

@Composable
fun LiquidToggle(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    val backdrop = LocalLiquidGlassBackdrop.current
    val thumbOffset = animateDpAsState(if (checked) 34.dp else 2.dp, label = "toggle offset")
    Box(
        modifier
            .size(width = 64.dp, height = 32.dp)
            .clip(CircleShape)
            .background(
                if (checked) MaterialTheme.colorScheme.primary.copy(alpha = 0.72f)
                else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.16f)
            )
            .toggleable(value = checked, role = Role.Switch, onValueChange = onCheckedChange),
        contentAlignment = Alignment.CenterStart,
    ) {
        Box(
            Modifier
                .offset(x = thumbOffset.value)
                .size(width = 28.dp, height = 28.dp)
                .liquidSurface(backdrop, CircleShape)
                .clip(CircleShape)
                .background(Color.White.copy(alpha = 0.82f)),
        )
    }
}

@Composable
fun LiquidRadioButton(
    selected: Boolean,
    onClick: (() -> Unit)?,
    modifier: Modifier = Modifier,
) {
    val backdrop = LocalLiquidGlassBackdrop.current
    Box(
        modifier = modifier
            .size(48.dp)
            .then(
                if (onClick != null) {
                    Modifier.selectable(
                        selected = selected,
                        role = Role.RadioButton,
                        onClick = onClick,
                    )
                } else {
                    Modifier
                }
            ),
        contentAlignment = Alignment.Center,
    ) {
        Box(
            Modifier
                .size(24.dp)
                .liquidSurface(backdrop, CircleShape)
                .clip(CircleShape)
                .border(
                    width = 2.dp,
                    color = if (selected) MaterialTheme.colorScheme.primary
                    else MaterialTheme.colorScheme.onSurfaceVariant,
                    shape = CircleShape,
                ),
            contentAlignment = Alignment.Center,
        ) {
            if (selected) {
                Box(
                    Modifier
                        .size(12.dp)
                        .background(MaterialTheme.colorScheme.primary, CircleShape),
                )
            }
        }
    }
}

@Composable
fun LiquidSlider(
    value: Float,
    onValueChange: (Float) -> Unit,
    valueRange: ClosedFloatingPointRange<Float>,
    modifier: Modifier = Modifier,
    steps: Int = 0,
) {
    val backdrop = LocalLiquidGlassBackdrop.current
    Box(
        modifier
            .fillMaxWidth()
            .liquidSurface(backdrop, MaterialTheme.shapes.medium)
            .padding(horizontal = 8.dp),
    ) {
        Slider(
            value = value,
            onValueChange = onValueChange,
            valueRange = valueRange,
            steps = steps,
            colors = SliderDefaults.colors(
                activeTrackColor = MaterialTheme.colorScheme.primary,
                inactiveTrackColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.18f),
            ),
        )
    }
}

@Composable
fun LiquidSlider(
    state: SliderState,
    onValueChange: (Float) -> Unit,
    modifier: Modifier = Modifier,
    colors: SliderColors = SliderDefaults.colors(),
    interactionSource: MutableInteractionSource? = null,
    thumb: (@Composable (SliderState) -> Unit)? = null,
    track: (@Composable (SliderState) -> Unit)? = null,
    onValueChangeFinished: (() -> Unit)? = null,
) {
    val backdrop = LocalLiquidGlassBackdrop.current
    val effectiveInteractionSource = interactionSource ?: remember { MutableInteractionSource() }
    Box(
        modifier
            .fillMaxWidth()
            .liquidSurface(backdrop, MaterialTheme.shapes.medium)
            .padding(horizontal = 8.dp),
    ) {
        Slider(
            state = state,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            colors = colors,
            interactionSource = effectiveInteractionSource,
            thumb = thumb ?: {
                SliderDefaults.Thumb(
                    interactionSource = effectiveInteractionSource,
                    isVertical = false,
                    colors = colors,
                    enabled = true,
                )
            },
            track = track ?: { sliderState ->
                SliderDefaults.Track(sliderState = sliderState)
            },
            onValueChangeFinished = onValueChangeFinished,
        )
    }
}

@Composable
fun LiquidVerticalSlider(
    state: SliderState,
    onValueChange: (Float) -> Unit,
    modifier: Modifier = Modifier,
    topToBottom: Boolean = true,
    colors: SliderColors = SliderDefaults.colors(),
    interactionSource: MutableInteractionSource? = null,
    thumb: (@Composable (SliderState) -> Unit)? = null,
    track: @Composable (SliderState) -> Unit,
    onValueChangeFinished: (() -> Unit)? = null,
) {
    val backdrop = LocalLiquidGlassBackdrop.current
    val effectiveInteractionSource = interactionSource ?: remember { MutableInteractionSource() }
    Box(
        modifier
            .liquidSurface(backdrop, CircleShape)
            .padding(vertical = 8.dp),
    ) {
        androidx.compose.material3.VerticalSlider(
            state = state,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxHeight(),
            topToBottom = topToBottom,
            colors = colors,
            interactionSource = effectiveInteractionSource,
            thumb = thumb ?: {
                SliderDefaults.Thumb(
                    interactionSource = effectiveInteractionSource,
                    isVertical = true,
                    colors = colors,
                    enabled = true,
                )
            },
            track = track,
            onValueChangeFinished = onValueChangeFinished,
        )
    }
}

data class LiquidTab(
    val label: String,
    val icon: ImageVector,
)

@Composable
fun LiquidBottomTabs(
    selectedIndex: Int,
    onTabSelected: (Int) -> Unit,
    modifier: Modifier = Modifier,
    tabs: List<LiquidTab>,
) {
    val backdrop = LocalLiquidGlassBackdrop.current
    Box(
        modifier
            .fillMaxWidth()
            .liquidSurface(backdrop, CircleShape)
            .clip(CircleShape)
            .padding(4.dp),
    ) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            tabs.forEachIndexed { index, tab ->
                val selected = selectedIndex == index
                Row(
                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp)
                        .clip(CircleShape)
                        .then(
                            if (selected) {
                                Modifier
                                    .liquidSurface(backdrop, CircleShape)
                                    .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.12f))
                            } else {
                                Modifier
                            }
                        )
                        .selectable(
                            selected = selected,
                            role = Role.Tab,
                            onClick = { onTabSelected(index) },
                        )
                        .padding(horizontal = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp, Alignment.CenterHorizontally),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(
                        imageVector = tab.icon,
                        contentDescription = null,
                        tint = if (selected) MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Text(
                        text = tab.label,
                        style = MaterialTheme.typography.labelMedium,
                        color = if (selected) MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
    }
}

@Composable
private fun Modifier.liquidSurface(
    backdrop: LayerBackdrop?,
    shape: Shape,
    surfaceColor: Color? = null,
): Modifier {
    val safeShape = if (shape === RectangleShape) {
        RoundedCornerShape(0.dp)
    } else {
        shape
    }
    if (backdrop == null) {
        return background(
            surfaceColor ?: MaterialTheme.colorScheme.surface.copy(alpha = 0.92f),
            safeShape,
        )
    }
    val glassColor = surfaceColor ?: MaterialTheme.colorScheme.surface
    val supportsLens = safeShape is CornerBasedShape || safeShape is RoundedRectangularShape
    return drawBackdrop(
        backdrop = backdrop,
        shape = { safeShape },
        effects = {
            vibrancy()
            blur(8.dp.toPx())
            if (supportsLens) {
                lens(12.dp.toPx(), 24.dp.toPx())
            }
        },
        onDrawSurface = {
            drawRect(glassColor.copy(alpha = 0.22f))
        },
    )
}
