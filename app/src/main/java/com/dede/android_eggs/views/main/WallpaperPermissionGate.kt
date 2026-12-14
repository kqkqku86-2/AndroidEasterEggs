package com.dede.android_eggs.views.main

import android.Manifest
import android.app.WallpaperManager
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.graphics.drawable.Drawable
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.provider.Settings
import android.util.Log
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.LifecycleResumeEffect
import com.dede.android_eggs.composable.liquid.LiquidButton
import com.dede.android_eggs.preferences.AppSettings
import com.dede.android_eggs.settings_state.rememberPrefValue
import com.dede.android_eggs.resources.R as StringsR

private const val TAG = "WallpaperPermission"

@Composable
fun WallpaperPermissionGate(
    content: @Composable (wallpaper: Drawable?, glassEffectsAvailable: Boolean) -> Unit,
) {
    val context = LocalContext.current
    val permission = remember {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            Manifest.permission.READ_MEDIA_IMAGES
        } else {
            Manifest.permission.READ_EXTERNAL_STORAGE
        }
    }
    val privacyPolicyAgreed = rememberPrefValue(AppSettings.privacyPolicyAgreed)
    var wallpaper by remember { mutableStateOf<Drawable?>(null) }
    var glassEffectsAvailable by remember { mutableStateOf(false) }
    var showPermissionDialog by remember { mutableStateOf(false) }

    fun refreshWallpaperAccess(): Boolean {
        val isMediaPermissionGranted = Build.VERSION.SDK_INT >= Build.VERSION_CODES.M &&
            ContextCompat.checkSelfPermission(context, permission) ==
            android.content.pm.PackageManager.PERMISSION_GRANTED
        val hasAllFilesAccess = Build.VERSION.SDK_INT >= Build.VERSION_CODES.R &&
            Environment.isExternalStorageManager()
        val hasPermission = hasWallpaperPermission(
            apiLevel = Build.VERSION.SDK_INT,
            mediaPermissionGranted = isMediaPermissionGranted,
            allFilesAccessGranted = hasAllFilesAccess,
        )
        val currentWallpaper = if (hasPermission) loadWallpaper(context) else null
        wallpaper = currentWallpaper
        glassEffectsAvailable = currentWallpaper != null
        if (hasPermission) {
            showPermissionDialog = false
        }
        return hasPermission
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission(),
    ) { _ ->
        if (!refreshWallpaperAccess()) {
            showPermissionDialog = true
        }
    }

    LaunchedEffect(privacyPolicyAgreed, permission) {
        if (privacyPolicyAgreed && !refreshWallpaperAccess()) {
            permissionLauncher.launch(permission)
        }
    }

    LifecycleResumeEffect(privacyPolicyAgreed, permission) {
        if (privacyPolicyAgreed) {
            refreshWallpaperAccess()
        }
        onPauseOrDispose { }
    }

    content(wallpaper, glassEffectsAvailable)

    if (showPermissionDialog) {
        AlertDialog(
            onDismissRequest = { showPermissionDialog = false },
            title = {
                Text(stringResource(StringsR.string.dialog_wallpaper_permission_title))
            },
            text = {
                Column {
                    Text(stringResource(StringsR.string.dialog_wallpaper_permission_message))
                    LiquidButton(
                        onClick = {
                            showPermissionDialog = false
                            permissionLauncher.launch(permission)
                        }
                    ) {
                        Text(stringResource(StringsR.string.action_try_again))
                    }
                }
            },
            dismissButton = {
                LiquidButton(onClick = { showPermissionDialog = false }) {
                    Text(stringResource(StringsR.string.action_continue_without_effects))
                }
            },
            confirmButton = {
                LiquidButton(
                    onClick = {
                        openAppSettings(context)
                    }
                ) {
                    Text(stringResource(StringsR.string.action_enable_permission))
                }
            },
        )
    }
}

internal fun hasWallpaperPermission(
    apiLevel: Int,
    mediaPermissionGranted: Boolean,
    allFilesAccessGranted: Boolean,
): Boolean {
    return apiLevel < Build.VERSION_CODES.M ||
        mediaPermissionGranted ||
        (apiLevel >= Build.VERSION_CODES.R && allFilesAccessGranted)
}

private fun loadWallpaper(context: Context): Drawable? {
    return try {
        WallpaperManager.getInstance(context).drawable
    } catch (exception: SecurityException) {
        Log.w(TAG, "Wallpaper access was denied", exception)
        null
    }
}

private fun openAppSettings(context: Context) {
    val intent = Intent(
        Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
        Uri.fromParts("package", context.packageName, null),
    )
    try {
        context.startActivity(intent)
    } catch (exception: ActivityNotFoundException) {
        Log.e(TAG, "Unable to open app settings", exception)
    }
}
