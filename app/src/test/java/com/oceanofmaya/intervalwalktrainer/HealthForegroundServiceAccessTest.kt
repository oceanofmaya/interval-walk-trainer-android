package com.oceanofmaya.intervalwalktrainer

import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class HealthForegroundServiceAccessTest {

    @Test
    fun `api 33 allows health foreground service without activity recognition`() {
        assertTrue(
            HealthForegroundServiceAccess.isStartAllowed(
                sdkInt = 33,
                activityRecognitionGranted = false
            )
        )
    }

    @Test
    fun `api 34 allows health foreground service only with activity recognition`() {
        assertFalse(
            HealthForegroundServiceAccess.isStartAllowed(
                sdkInt = 34,
                activityRecognitionGranted = false
            )
        )
        assertTrue(
            HealthForegroundServiceAccess.isStartAllowed(
                sdkInt = 34,
                activityRecognitionGranted = true
            )
        )
    }

    @Test
    fun `running timer notification update does not start service without permission`() {
        assertFalse(
            HealthForegroundServiceAccess.shouldStartServiceForNotificationUpdate(
                healthForegroundServiceAllowed = false,
                shouldReplaceNotification = true
            )
        )
    }

    @Test
    fun `notification update starts service when permission and state change allow it`() {
        assertTrue(
            HealthForegroundServiceAccess.shouldStartServiceForNotificationUpdate(
                healthForegroundServiceAllowed = true,
                shouldReplaceNotification = true
            )
        )
        assertFalse(
            HealthForegroundServiceAccess.shouldStartServiceForNotificationUpdate(
                healthForegroundServiceAllowed = true,
                shouldReplaceNotification = false
            )
        )
    }
}
