package com.dede.android_eggs.views.settings

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.displayCutout
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.union
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.MoreHoriz
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dede.android_eggs.composable.appbar.LiquidScaffold
import com.dede.android_eggs.composable.liquid.LiquidBottomTabs
import com.dede.android_eggs.composable.liquid.LiquidTab
import com.dede.android_eggs.util.isVivo
import com.dede.android_eggs.views.settings.compose.basic.SettingDivider
import com.dede.android_eggs.views.settings.compose.groups.AboutGroup
import com.dede.android_eggs.views.settings.compose.groups.ContactMeGroup
import com.dede.android_eggs.views.settings.compose.groups.ContributeGroup
import com.dede.android_eggs.views.settings.compose.groups.UiStyleGroup
import com.dede.android_eggs.views.settings.compose.prefs.AppIconPref
import com.dede.android_eggs.views.settings.compose.prefs.CatEditorPref
import com.dede.android_eggs.views.settings.compose.prefs.ColorSourcePref
import com.dede.android_eggs.views.settings.compose.prefs.ComponentManagerPref
import com.dede.android_eggs.views.settings.compose.prefs.DataBackupPref
import com.dede.android_eggs.views.settings.compose.prefs.EggStatsPref
import com.dede.android_eggs.views.settings.compose.prefs.IconShapePref
import com.dede.android_eggs.views.settings.compose.prefs.LanguagePref
import com.dede.android_eggs.views.settings.compose.prefs.LanguagePrefUtil
import com.dede.android_eggs.views.settings.compose.prefs.RetainInRecentsPref
import com.dede.android_eggs.views.settings.compose.prefs.RocketLauncherPref
import com.dede.android_eggs.views.settings.compose.prefs.SnapshotPref
import com.dede.android_eggs.views.settings.compose.prefs.ThemePref
import com.dede.android_eggs.views.settings.compose.prefs.TimelinePref
import com.dede.android_eggs.views.settings.compose.prefs.WidgetsPref
import com.dede.android_eggs.my_eggs.ui.MyEggsPref
import com.dede.android_eggs.resources.R as StringsR

@Preview(widthDp = 320)
@Composable
fun SettingsScreen(onBackClick: () -> Unit = {}) {
    var selectedTab by rememberSaveable { mutableIntStateOf(0) }
    val windowInsets = WindowInsets.systemBars.union(WindowInsets.displayCutout)
    LiquidScaffold(
        title = stringResource(StringsR.string.label_settings),
        onBackClick = onBackClick,
        contentWindowInsets = windowInsets.only(WindowInsetsSides.Vertical),
        topBarWindowInsets = windowInsets.only(WindowInsetsSides.Top),
        bottomBar = {
            Box(
                Modifier
                    .fillMaxWidth()
                    .windowInsetsPadding(WindowInsets.navigationBars)
                    .padding(horizontal = 16.dp, vertical = 8.dp),
            ) {
                LiquidBottomTabs(
                    selectedIndex = selectedTab,
                    onTabSelected = { selectedTab = it },
                    tabs = listOf(
                        LiquidTab(
                            stringResource(StringsR.string.label_main_tab),
                            Icons.Rounded.Tune,
                        ),
                        LiquidTab(
                            stringResource(StringsR.string.label_ui_effects),
                            Icons.Rounded.AutoAwesome,
                        ),
                        LiquidTab(
                            stringResource(StringsR.string.pref_title_language_more),
                            Icons.Rounded.MoreHoriz,
                        ),
                    ),
                )
            }
        },
    ) { contentPadding ->
        SettingsContent(
            modifier = Modifier.padding(horizontal = 12.dp),
            contentPadding = contentPadding,
            selectedTab = selectedTab,
        )
    }
}

@Composable
fun SettingsContent(
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(0.dp),
    selectedTab: Int = 0,
) {
    val layoutDirection = LocalLayoutDirection.current
    Column(
        modifier = Modifier
            .padding(
                start = contentPadding.calculateStartPadding(layoutDirection),
                end = contentPadding.calculateEndPadding(layoutDirection)
            )// 1. horizontal padding
            .verticalScroll(rememberScrollState())// 2. scrollable
            .padding(// 3. vertical padding
                top = contentPadding.calculateTopPadding() + 8.dp,
                bottom = contentPadding.calculateBottomPadding() + 14.dp
            )
            .animateContentSize()
            .then(modifier),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        when (selectedTab) {
            0 -> {
                ThemePref()
                ColorSourcePref()
                AppIconPref()
                IconShapePref()
                if (LanguagePrefUtil.isSupported()) {
                    LanguagePref()
                }
                SettingDivider()
                SnapshotPref()
                TimelinePref()
                EggStatsPref()
                if (!isVivo()) {
                    RetainInRecentsPref()
                }
            }
            1 -> UiStyleGroup()
            else -> {
                CatEditorPref()
                MyEggsPref()
                RocketLauncherPref()
                WidgetsPref()
                ComponentManagerPref()
                DataBackupPref()
                SettingDivider()
                AboutGroup()
                ContributeGroup()
                ContactMeGroup()
            }
        }
    }
}
