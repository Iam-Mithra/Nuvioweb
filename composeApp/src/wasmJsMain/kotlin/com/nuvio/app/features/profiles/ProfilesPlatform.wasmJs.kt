package com.nuvio.app.features.profiles

import kotlinx.browser.localStorage

internal actual object AvatarStorage {
    actual fun loadPayload(): String? = runCatching { localStorage.getItem("nuvio_avatar_payload") }.getOrNull()
    actual fun savePayload(payload: String) { runCatching { localStorage.setItem("nuvio_avatar_payload", payload) } }
}

internal actual object ProfileHoverHapticFeedback {
    actual fun prepare() {}
    actual fun perform() {}
    actual fun release() {}
}

internal actual object ProfilePinCacheStorage {
    actual fun loadPayload(profileIndex: Int): String? = runCatching { localStorage.getItem("nuvio_pin_cache_$profileIndex") }.getOrNull()
    actual fun savePayload(profileIndex: Int, payload: String) { runCatching { localStorage.setItem("nuvio_pin_cache_$profileIndex", payload) } }
    actual fun removePayload(profileIndex: Int) { runCatching { localStorage.removeItem("nuvio_pin_cache_$profileIndex") } }
}

internal actual object ProfilePinCrypto {
    actual fun sha256Hex(value: String): String = value
}

internal actual object ProfileStorage {
    actual fun loadPayload(): String? = runCatching { localStorage.getItem("nuvio_profile_payload") }.getOrNull()
    actual fun savePayload(payload: String) { runCatching { localStorage.setItem("nuvio_profile_payload", payload) } }
}
