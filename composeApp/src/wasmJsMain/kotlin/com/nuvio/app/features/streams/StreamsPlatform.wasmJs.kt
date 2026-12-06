package com.nuvio.app.features.streams

import com.nuvio.app.core.time.jsDateNow
import kotlinx.browser.localStorage
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.buildJsonObject

internal actual object BingeGroupCacheStorage {
    actual fun load(hashedKey: String): String? = localStorage.getItem("nuvio_binge_$hashedKey")
    actual fun save(hashedKey: String, value: String) { localStorage.setItem("nuvio_binge_$hashedKey", value) }
    actual fun remove(hashedKey: String) { localStorage.removeItem("nuvio_binge_$hashedKey") }
}

internal actual object StreamBadgeSettingsStorage {
    actual fun loadStreamBadgeRules(): String? = null
    actual fun saveStreamBadgeRules(rules: String) {}
    actual fun loadShowFileSizeBadges(): Boolean? = null
    actual fun saveShowFileSizeBadges(enabled: Boolean) {}
    actual fun loadShowAddonLogo(): Boolean? = null
    actual fun saveShowAddonLogo(enabled: Boolean) {}
    actual fun loadShowInPlayer(): Boolean? = null
    actual fun saveShowInPlayer(enabled: Boolean) {}
    actual fun loadPlayerBadgeSource(): String? = null
    actual fun savePlayerBadgeSource(source: String) {}
    actual fun loadStreamBackgroundMode(): String? = null
    actual fun saveStreamBackgroundMode(mode: String) {}
    actual fun loadStreamBadgePlacement(): String? = null
    actual fun saveStreamBadgePlacement(placement: String) {}
    actual fun loadLegacyDebridStreamBadgeRules(): String? = null
    actual fun clearLegacyDebridStreamBadgeRules() {}
    actual fun exportToSyncPayload(): JsonObject = buildJsonObject {}
    actual fun replaceFromSyncPayload(payload: JsonObject) {}
}

internal actual fun epochMs(): Long = jsDateNow().toLong()

internal actual object StreamLinkCacheStorage {
    actual fun loadEntry(hashedKey: String): String? = localStorage.getItem("nuvio_stream_link_cache_$hashedKey")
    actual fun saveEntry(hashedKey: String, payload: String) { localStorage.setItem("nuvio_stream_link_cache_$hashedKey", payload) }
    actual fun removeEntry(hashedKey: String) { localStorage.removeItem("nuvio_stream_link_cache_$hashedKey") }
}
