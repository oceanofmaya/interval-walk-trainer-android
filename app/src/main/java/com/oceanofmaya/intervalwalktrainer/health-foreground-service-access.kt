@file:Suppress("MatchingDeclarationName")

package com.oceanofmaya.intervalwalktrainer

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.content.ContextCompat

/**
 * Android 14+ health foreground services require a granted runtime prerequisite.
 * This app uses ACTIVITY_RECOGNITION for that requirement.
 */
internal object HealthForegroundServiceAccess {
    const val HEALTH_FOREGROUND_SERVICE_MIN_SDK = 34

    fun isStartAllowed(
        sdkInt: Int,
        activityRecognitionGranted: Boolean
    ): Boolean {
        return sdkInt < HEALTH_FOREGROUND_SERVICE_MIN_SDK || activityRecognitionGranted
    }

    fun shouldStartServiceForNotificationUpdate(
        healthForegroundServiceAllowed: Boolean,
        shouldReplaceNotification: Boolean
    ): Boolean {
        return healthForegroundServiceAllowed && shouldReplaceNotification
    }
}

internal fun Context.isHealthForegroundServiceStartAllowed(): Boolean {
    val activityRecognitionGranted =
        Build.VERSION.SDK_INT < Build.VERSION_CODES.Q ||
            ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.ACTIVITY_RECOGNITION
            ) == PackageManager.PERMISSION_GRANTED
    return HealthForegroundServiceAccess.isStartAllowed(
        sdkInt = Build.VERSION.SDK_INT,
        activityRecognitionGranted = activityRecognitionGranted
    )
}
