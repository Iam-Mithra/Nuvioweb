package com.nuvio.app.features.notifications

import kotlinx.browser.localStorage

internal actual object EpisodeReleaseNotificationPlatform {
    actual suspend fun notificationsAuthorized(): Boolean = false
    actual suspend fun requestAuthorization(): Boolean = false
    actual suspend fun scheduleEpisodeReleaseNotifications(requests: List<EpisodeReleaseNotificationRequest>) {}
    actual suspend fun clearScheduledEpisodeReleaseNotifications() {}
}

internal actual object EpisodeReleaseNotificationsStorage {
    actual fun loadPayload(): String? = localStorage.getItem("nuvio_episode_release_notifications")
    actual fun savePayload(payload: String) { localStorage.setItem("nuvio_episode_release_notifications", payload) }
}
