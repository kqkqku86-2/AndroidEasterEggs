package com.dede.android_eggs.views.settings.compose.groups

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.BlurOn
import androidx.compose.material.icons.rounded.Gradient
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dede.android_eggs.preferences.AppSettings
import com.dede.android_eggs.composable.liquid.LiquidSlider
import com.dede.android_eggs.settings_state.rememberPrefBoolState
import com.dede.android_eggs.settings_state.rememberPrefIntState
import com.dede.android_eggs.settings_ui.basic.ExpandOptionsPref
import com.dede.android_eggs.settings_ui.basic.OptionShapes
import com.dede.android_eggs.settings_ui.basic.SettingPref
import com.dede.android_eggs.settings_ui.basic.SwitchOption
import com.dede.android_eggs.settings_ui.basic.imageVectorIconBlock
import com.dede.android_eggs.views.main.compose.EasterEggBackdropBitmapCache
import com.dede.android_eggs.views.settings.compose.options.HighestEggCountOption
import com.dede.android_eggs.views.settings.compose.options.IconVisualEffectsOption
import com.dede.android_eggs.views.settings.compose.options.IconVisualEffectsPrefUtil
import kotlin.math.roundToInt
import com.dede.android_eggs.resources.R as StringsR

@Preview
@Composable
fun UiStyleGroup() {
    var liquidGlassEnabled by rememberPrefBoolState(AppSettings.liquidGlassEnabled)
    var cardBackdropBlur by rememberPrefBoolState(AppSettings.eggItemBackdropBlur)
    val glassTransparency = rememberPrefIntState(AppSettings.glassTransparency)
    val glassBlurRadius = rememberPrefIntState(AppSettings.glassBlurRadius)

    ExpandOptionsPref(
        leadingIcon = Icons.Rounded.AutoAwesome,
        title = stringResource(StringsR.string.pref_title_ui_style),
    ) {
        SwitchOption(
            shape = OptionShapes.firstShape(),
            leadingIcon = imageVectorIconBlock(imageVector = Icons.Rounded.BlurOn),
            title = stringResource(StringsR.string.pref_title_liquid_glass),
            desc = stringResource(StringsR.string.pref_summary_liquid_glass),
            checked = liquidGlassEnabled,
            onCheckedChange = {
                liquidGlassEnabled = it
            },
        )
        SettingPref(
            shape = OptionShapes.defaultShape,
            leadingIcon = imageVectorIconBlock(imageVector = Icons.Rounded.Gradient),
            title = stringResource(
                StringsR.string.pref_title_glass_transparency,
                glassTransparency.intValue.coerceIn(0, 90),
            ),
            desc = stringResource(StringsR.string.pref_summary_glass_transparency),
            interactive = false,
        ) {
            LiquidSlider(
                value = glassTransparency.intValue.coerceIn(0, 90).toFloat(),
                onValueChange = { glassTransparency.intValue = it.roundToInt() },
                valueRange = 0f..90f,
                steps = 8,
                modifier = Modifier.padding(horizontal = 12.dp),
            )
        }
        SettingPref(
            shape = OptionShapes.defaultShape,
            leadingIcon = imageVectorIconBlock(imageVector = Icons.Rounded.BlurOn),
            title = stringResource(
                StringsR.string.pref_title_glass_blur_radius,
                glassBlurRadius.intValue.coerceIn(0, 48),
            ),
            desc = stringResource(StringsR.string.pref_summary_glass_blur_radius),
            interactive = false,
        ) {
            LiquidSlider(
                value = glassBlurRadius.intValue.coerceIn(0, 48).toFloat(),
                onValueChange = { glassBlurRadius.intValue = it.roundToInt() },
                valueRange = 0f..48f,
                steps = 11,
                modifier = Modifier.padding(horizontal = 12.dp),
            )
        }
        SwitchOption(
            leadingIcon = imageVectorIconBlock(imageVector = Icons.Rounded.Gradient),
            title = stringResource(StringsR.string.pref_title_card_backdrop_blur),
            desc = stringResource(StringsR.string.pref_summary_card_backdrop_blur),
            checked = cardBackdropBlur,
            onCheckedChange = {
                cardBackdropBlur = it
                if (!it) {
                    EasterEggBackdropBitmapCache.clear()
                }
            },
        )
        if (IconVisualEffectsPrefUtil.isSupported()) {
            IconVisualEffectsOption()
        }
        HighestEggCountOption(
            shape = OptionShapes.lastShape(),
        )
    }
}
