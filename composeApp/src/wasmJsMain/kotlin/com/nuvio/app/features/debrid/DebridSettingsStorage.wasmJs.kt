package com.nuvio.app.features.debrid

import kotlinx.browser.localStorage
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.buildJsonObject

internal actual object DebridSettingsStorage {
    actual fun loadEnabled(): Boolean? = localStorage.getItem("nuvio_debrid_enabled")?.toBoolean()
    actual fun saveEnabled(enabled: Boolean) { localStorage.setItem("nuvio_debrid_enabled", enabled.toString()) }
    actual fun loadCloudLibraryEnabled(): Boolean? = null
    actual fun saveCloudLibraryEnabled(enabled: Boolean) {}
    actual fun loadPreferredResolverProviderId(): String? = null
    actual fun savePreferredResolverProviderId(providerId: String) {}
    actual fun loadProviderApiKey(providerId: String): String? = null
    actual fun saveProviderApiKey(providerId: String, apiKey: String) {}
    actual fun loadTorboxApiKey(): String? = null
    actual fun saveTorboxApiKey(apiKey: String) {}
    actual fun loadRealDebridApiKey(): String? = null
    actual fun saveRealDebridApiKey(apiKey: String) {}
    actual fun loadInstantPlaybackPreparationLimit(): Int? = null
    actual fun saveInstantPlaybackPreparationLimit(limit: Int) {}
    actual fun loadStreamMaxResults(): Int? = null
    actual fun saveStreamMaxResults(maxResults: Int) {}
    actual fun loadStreamSortMode(): String? = null
    actual fun saveStreamSortMode(mode: String) {}
    actual fun loadStreamMinimumQuality(): String? = null
    actual fun saveStreamMinimumQuality(quality: String) {}
    actual fun loadStreamDolbyVisionFilter(): String? = null
    actual fun saveStreamDolbyVisionFilter(filter: String) {}
    actual fun loadStreamHdrFilter(): String? = null
    actual fun saveStreamHdrFilter(filter: String) {}
    actual fun loadStreamCodecFilter(): String? = null
    actual fun saveStreamCodecFilter(filter: String) {}
    actual fun loadStreamPreferences(): String? = null
    actual fun saveStreamPreferences(preferences: String) {}
    actual fun loadStreamNameTemplate(): String? = null
    actual fun saveStreamNameTemplate(template: String) {}
    actual fun loadStreamDescriptionTemplate(): String? = null
    actual fun saveStreamDescriptionTemplate(template: String) {}
    actual fun loadPendingDeviceAuthorization(providerId: String): String? = null
    actual fun savePendingDeviceAuthorization(providerId: String, payload: String) {}
    actual fun clearPendingDeviceAuthorization(providerId: String) {}
    actual fun exportToSyncPayload(): JsonObject = buildJsonObject {}
    actual fun replaceFromSyncPayload(payload: JsonObject) {}
}
