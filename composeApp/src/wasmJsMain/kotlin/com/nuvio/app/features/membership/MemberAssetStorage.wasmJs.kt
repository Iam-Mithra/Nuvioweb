package com.nuvio.app.features.membership

import kotlinx.browser.localStorage

internal actual object MemberAssetStorage {
    actual fun loadAccessPayload(): String? = localStorage.getItem("nuvio_member_access")
    actual fun saveAccessPayload(payload: String) { localStorage.setItem("nuvio_member_access", payload) }
    actual fun loadProfileBackgroundCatalogPayload(): String? = localStorage.getItem("nuvio_member_bg_catalog")
    actual fun saveProfileBackgroundCatalogPayload(payload: String) { localStorage.setItem("nuvio_member_bg_catalog", payload) }
    actual fun loadProfileBackground(cacheKey: String): ByteArray? = null
    actual fun saveProfileBackground(cacheKey: String, bytes: ByteArray) {}
    actual fun loadProfileAvatar(cacheKey: String): String? = null
    actual fun saveProfileAvatar(cacheKey: String, bytes: ByteArray): String? = null
    actual fun clearAccess() {}
}
