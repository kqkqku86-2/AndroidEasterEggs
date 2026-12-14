package com.dede.android_eggs.settings_ui.basic

import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableIntState
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.vector.ImageVector
import com.dede.android_eggs.composable.liquid.LiquidToggle

@Composable
fun SwitchPref(
    state: MutableState<Boolean>,
    leadingIcon: ImageVector,
    title: String,
    desc: String? = null,
    onCheckedChange: (checked: Boolean) -> Unit = {},
) {
    var boolState by state
    SettingPref(
        leadingIcon = leadingIcon,
        title = title,
        desc = desc,
        trailingContent = {
            LiquidToggle(
                checked = boolState,
                onCheckedChange = {
                    boolState = it
                    onCheckedChange(it)
                })
        },
        onClick = {
            boolState = !boolState
            onCheckedChange(boolState)
        }
    )
}

@Composable
fun SwitchIntPref(
    state: MutableIntState,
    leadingIcon: ImageVector,
    title: String,
    desc: String? = null,
    onCheckedChange: (value: Int) -> Unit = {},
) {
    var intState by state
    SettingPref(
        leadingIcon = leadingIcon,
        title = title,
        desc = desc,
        trailingContent = {
            LiquidToggle(
                checked = intState == SettingPrefUtil.ON,
                onCheckedChange = {
                    intState = if (it) SettingPrefUtil.ON else SettingPrefUtil.OFF
                    onCheckedChange(intState)
                })
        },
        onClick = {
            intState = if (intState == SettingPrefUtil.ON) {
                SettingPrefUtil.OFF
            } else {
                SettingPrefUtil.ON
            }
            onCheckedChange(intState)
        }
    )
}