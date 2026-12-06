package com.nuvio.app.features.mdblist

import kotlinx.browser.localStorage
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.buildJsonObject

internal actual object PlatformMdbListAuthPersistence : MdbListAuthPersistence {
    actual override fun read(profileId: Int): String? = localStorage.getItem("nuvio_mdblist_auth_$profileId")
    actual override fun write(profileId: Int, value: String?) {
        if (value == null) localStorage.removeItem("nuvio_mdblist_auth_$profileId")
        else localStorage.setItem("nuvio_mdblist_auth_$profileId", value)
    }
    actual override fun clear() {}
}

internal actual object MdbListSettingsStorage {
    actual fun loadEnabled(): Boolean? = null
    actual fun saveEnabled(enabled: Boolean) {}
    actual fun loadApiKey(): String? = null
    actual fun saveApiKey(apiKey: String) {}
    actual fun loadUseImdb(): Boolean? = null
    actual fun saveUseImdb(enabled: Boolean) {}
    actual fun loadUseTmdb(): Boolean? = null
    actual fun saveUseTmdb(enabled: Boolean) {}
    actual fun loadUseTomatoes(): Boolean? = null
    actual fun saveUseTomatoes(enabled: Boolean) {}
    actual fun loadUseMetacritic(): Boolean? = null
    actual fun saveUseMetacritic(enabled: Boolean) {}
    actual fun loadUseTrakt(): Boolean? = null
    actual fun saveUseTrakt(enabled: Boolean) {}
    actual fun loadUseLetterboxd(): Boolean? = null
    actual fun saveUseLetterboxd(enabled: Boolean) {}
    actual fun loadUseAudience(): Boolean? = null
    actual fun saveUseAudience(enabled: Boolean) {}
    actual fun loadUseMal(): Boolean? = null
    actual fun saveUseMal(enabled: Boolean) {}
    actual fun loadShowOnHero(): Boolean? = null
    actual fun saveShowOnHero(enabled: Boolean) {}
    actual fun exportToSyncPayload(): JsonObject = buildJsonObject {}
    actual fun replaceFromSyncPayload(payload: JsonObject) {}
}

internal actual object PlatformMdbListSyncStorage : MdbListSyncStorage {
    actual override suspend fun load(profileId: Int): String? = localStorage.getItem("nuvio_mdblist_sync_$profileId")
    actual override suspend fun save(profileId: Int, payload: String, checkScope: () -> Unit) {
        localStorage.setItem("nuvio_mdblist_sync_$profileId", payload)
    }
    actual override suspend fun remove(profileId: Int, checkScope: () -> Unit) {
        localStorage.removeItem("nuvio_mdblist_sync_$profileId")
    }
    actual fun clearAll() {}
}
