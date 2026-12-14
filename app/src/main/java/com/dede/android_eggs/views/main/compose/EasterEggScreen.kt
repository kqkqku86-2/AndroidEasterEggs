@file:OptIn(ExperimentalMaterial3Api::class)

package com.dede.android_eggs.views.main.compose

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.activity.compose.BackHandler
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation3.runtime.NavKey
import com.dede.android_eggs.composable.WindowWidthPane
import com.dede.android_eggs.composable.appbar.LiquidScaffold
import com.dede.android_eggs.composable.appbar.LiquidScaffoldDefaults.liquidGlassAppBar
import com.dede.android_eggs.composable.currentWindowWidthPane
import com.dede.android_eggs.data.EasterEggRepository
import com.dede.android_eggs.egg_stats.EggStatsRepository
import com.dede.android_eggs.egg_stats.EggStatsSummary
import com.dede.android_eggs.navigation.EasterEggsDestination
import com.dede.android_eggs.preferences.AppSettings
import com.dede.android_eggs.settings_state.rememberPrefValue
import com.dede.android_eggs.settings_ui.basic.SettingPrefUtil
import com.dede.android_eggs.util.OrientationAngleSensor
import com.dede.android_eggs.views.main.util.EasterEggLogoSensorMatrixConvert
import com.dede.android_eggs.views.settings.SettingsScreen
import com.dede.android_eggs.views.settings.compose.options.IconVisualEffectsPrefUtil
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.components.SingletonComponent
import dagger.multibindings.IntoSet
import javax.inject.Inject

@Module
@InstallIn(SingletonComponent::class)
object EasterEggsScreen : EasterEggsDestination, EasterEggsDestination.Provider {
    override val route: NavKey = EasterEggsDestination.EasterEggs

    @Composable
    override fun Content(route: NavKey) {
        EasterEggScreen()
    }
    @IntoSet
    @Provides
    override fun provider(): EasterEggsDestination = this
}

@HiltViewModel
class EasterEggViewModel @Inject constructor(
    repository: EasterEggRepository,
    eggStatsRepository: EggStatsRepository,
) : ViewModel() {
    val easterEggs = repository.easterEggs
    val releaseDateLookup = repository::findReleaseDateByVersion
    val eggStatsSummaries = eggStatsRepository.observeSummaries()
}

@Composable
fun EasterEggScreen(
    viewModel: EasterEggViewModel = hiltViewModel(),
) {
    val context = LocalContext.current
    var settingsVisible by rememberSaveable { mutableStateOf(false) }

    val logoSensor = remember { EasterEggLogoSensorMatrixConvert() }
    if (IconVisualEffectsPrefUtil.isSupported()) {
        val lifecycleOwner = LocalLifecycleOwner.current
        val iconVisualEffectsEnabled =
            rememberPrefValue(AppSettings.iconVisualEffects) == SettingPrefUtil.ON
        val privacyPolicyAgreed = rememberPrefValue(AppSettings.privacyPolicyAgreed)
        DisposableEffect(iconVisualEffectsEnabled, privacyPolicyAgreed) {
            var orientationAngleSensor: OrientationAngleSensor? = null
            if (iconVisualEffectsEnabled && privacyPolicyAgreed) {
                orientationAngleSensor = OrientationAngleSensor(
                    context, lifecycleOwner, logoSensor
                )
            }
            onDispose {
                orientationAngleSensor?.destroy()
                orientationAngleSensor = null
            }
        }
    }

    val konfettiController = LocalKonfettiState.current
    val highestCount = rememberPrefValue(AppSettings.highestEggCount)
    val summaries by viewModel.eggStatsSummaries.collectAsStateWithLifecycle()
    val statsMap = remember(summaries) {
        summaries.associateBy { it.eggKey }
    }
    CompositionLocalProvider(LocalEasterEggLogoSensor provides logoSensor) {
        if (settingsVisible) {
            BackHandler { settingsVisible = false }
            SettingsScreen(onBackClick = { settingsVisible = false })
            return@CompositionLocalProvider
        }

        when (currentWindowWidthPane()) {
            WindowWidthPane.COMPACT -> {
                EggScreenScaffoldCompact(viewModel, highestCount, statsMap) {
                    settingsVisible = true
                }
            }
            WindowWidthPane.MEDIUM -> {
                EggScreenScaffoldMedium(viewModel, highestCount, statsMap) {
                    settingsVisible = true
                }
            }
            WindowWidthPane.EXPANDED -> {
                EggScreenScaffoldExpanded(viewModel, highestCount, statsMap) {
                    settingsVisible = true
                }
            }
        }

        Konfetti(
            visible = konfettiController.visible,
            onFinished = konfettiController::dismiss
        )
    }
}

@Composable
private fun EggScreenScaffoldCompact(
    viewModel: EasterEggViewModel,
    highestCount: Int,
    statsMap: Map<String, EggStatsSummary>,
    onSettingsClick: () -> Unit,
) {
    val searchBarState = rememberBottomSearchBarState()
    EggScreenScaffold(
        searchBarState = searchBarState,
        onSettingsClick = onSettingsClick,
    ) { contentPadding ->
        EasterEggList(
            easterEggs = viewModel.easterEggs,
            releaseDateLookup = viewModel.releaseDateLookup,
            searchText = searchBarState.text,
            contentPadding = contentPadding,
            highestCount = highestCount,
            searchBarVisible = searchBarState.visible,
            statsMap = statsMap,
        )
    }
}

@Composable
private fun EggScreenScaffoldMedium(
    viewModel: EasterEggViewModel,
    highestCount: Int,
    statsMap: Map<String, EggStatsSummary>,
    onSettingsClick: () -> Unit,
) {
    val searchBarState = rememberBottomSearchBarState()
    EggScreenScaffold(
        searchBarState = searchBarState,
        onSettingsClick = onSettingsClick,
    ) { contentPadding ->
        EasterEggList(
            easterEggs = viewModel.easterEggs,
            releaseDateLookup = viewModel.releaseDateLookup,
            searchText = searchBarState.text,
            contentPadding = contentPadding,
            highestCount = highestCount,
            searchBarVisible = searchBarState.visible,
            statsMap = statsMap,
        )
    }
}

@Composable
private fun EggScreenScaffoldExpanded(
    viewModel: EasterEggViewModel,
    highestCount: Int,
    statsMap: Map<String, EggStatsSummary>,
    onSettingsClick: () -> Unit,
) {
    val searchBarState = rememberBottomSearchBarState()
    EggScreenScaffold(
        searchBarState = searchBarState,
        onSettingsClick = onSettingsClick,
    ) { contentPadding ->
        EasterEggList(
            easterEggs = viewModel.easterEggs,
            releaseDateLookup = viewModel.releaseDateLookup,
            searchText = searchBarState.text,
            contentPadding = contentPadding,
            highestCount = highestCount,
            searchBarVisible = searchBarState.visible,
            statsMap = statsMap,
        )
    }
}

@Composable
private fun EggScreenScaffold(
    searchBarState: BottomSearchBarState,
    onSettingsClick: () -> Unit,
    content: @Composable (contentPadding: PaddingValues) -> Unit,
) {
    val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior()
    Box(modifier = Modifier.fillMaxSize()) {
        LiquidScaffold(
            scrollBehavior = scrollBehavior,
            topBar = {
                MainTitleBar(
                    modifier = Modifier.liquidGlassAppBar(),
                    searchBarState = searchBarState,
                    onSettingsClick = onSettingsClick,
                    scrollBehavior = scrollBehavior,
                )
            },
        ) { contentPadding ->
            content(contentPadding)
        }

        BottomSearchBar(
            modifier = Modifier.align(Alignment.BottomCenter),
            state = searchBarState,
        )
    }
}
