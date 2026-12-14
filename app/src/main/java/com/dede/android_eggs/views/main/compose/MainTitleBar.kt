@file:OptIn(ExperimentalMaterial3Api::class)

package com.dede.android_eggs.views.main.compose

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dede.android_eggs.R
import com.dede.android_eggs.composable.appbar.LiquidAppBar
import com.dede.android_eggs.composable.liquid.LiquidButton
import com.dede.android_eggs.ui.composes.icons.rounded.SettingsOutline
import com.dede.android_eggs.resources.R as StringsR

@Composable
@Preview
fun MainTitleBar(
    modifier: Modifier = Modifier,
    searchBarState: BottomSearchBarState = rememberBottomSearchBarState(),
    onSettingsClick: () -> Unit = {},
    scrollBehavior: TopAppBarScrollBehavior? = null,
) {
    LiquidAppBar(
        modifier = modifier,
        title = stringResource(R.string.app_name),
        scrollBehavior = scrollBehavior,
        navigationIcon = {
            AnimatedVisibility(
                visible = !searchBarState.visible,
                enter = fadeIn() + scaleIn(),
                exit = fadeOut() + scaleOut(),
            ) {
                LiquidButton(
                    modifier = Modifier.size(48.dp),
                    contentPadding = 0.dp,
                    onClick = {
                        searchBarState.open()
                    },
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Search,
                        contentDescription = stringResource(android.R.string.search_go),
                    )
                }
            }
        },
        actions = {
            LiquidButton(
                modifier = Modifier.size(48.dp),
                contentPadding = 0.dp,
                onClick = {
                    searchBarState.close()
                    onSettingsClick()
                },
            ) {
                Icon(
                    imageVector = Icons.Rounded.SettingsOutline,
                    contentDescription = stringResource(StringsR.string.label_settings),
                    tint = MaterialTheme.colorScheme.onSurface,
                )
            }
        },
    )
}
