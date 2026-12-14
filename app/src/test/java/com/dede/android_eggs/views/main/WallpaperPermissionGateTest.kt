package com.dede.android_eggs.views.main

import android.os.Build
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class WallpaperPermissionGateTest {

    @Test
    fun mediaPermissionGrantIsAcceptedOnAndroid11Through13() {
        assertTrue(
            hasWallpaperPermission(
                apiLevel = Build.VERSION_CODES.R,
                mediaPermissionGranted = true,
                allFilesAccessGranted = false,
            ),
        )
        assertTrue(
            hasWallpaperPermission(
                apiLevel = Build.VERSION_CODES.S,
                mediaPermissionGranted = true,
                allFilesAccessGranted = false,
            ),
        )
        assertTrue(
            hasWallpaperPermission(
                apiLevel = Build.VERSION_CODES.TIRAMISU,
                mediaPermissionGranted = true,
                allFilesAccessGranted = false,
            ),
        )
    }

    @Test
    fun allFilesAccessIsAcceptedOnAndroid11AndLater() {
        assertTrue(
            hasWallpaperPermission(
                apiLevel = Build.VERSION_CODES.R,
                mediaPermissionGranted = false,
                allFilesAccessGranted = true,
            ),
        )
        assertTrue(
            hasWallpaperPermission(
                apiLevel = Build.VERSION_CODES.S,
                mediaPermissionGranted = false,
                allFilesAccessGranted = true,
            ),
        )
        assertTrue(
            hasWallpaperPermission(
                apiLevel = Build.VERSION_CODES.TIRAMISU,
                mediaPermissionGranted = false,
                allFilesAccessGranted = true,
            ),
        )
    }

    @Test
    fun missingMediaAndAllFilesAccessRequiresPermission() {
        assertFalse(
            hasWallpaperPermission(
                apiLevel = Build.VERSION_CODES.R,
                mediaPermissionGranted = false,
                allFilesAccessGranted = false,
            ),
        )
        assertFalse(
            hasWallpaperPermission(
                apiLevel = Build.VERSION_CODES.S,
                mediaPermissionGranted = false,
                allFilesAccessGranted = false,
            ),
        )
        assertFalse(
            hasWallpaperPermission(
                apiLevel = Build.VERSION_CODES.TIRAMISU,
                mediaPermissionGranted = false,
                allFilesAccessGranted = false,
            ),
        )
    }

    @Test
    fun allFilesAccessIsNotAcceptedBeforeAndroid11() {
        assertFalse(
            hasWallpaperPermission(
                apiLevel = Build.VERSION_CODES.Q,
                mediaPermissionGranted = false,
                allFilesAccessGranted = true,
            ),
        )
    }
}
