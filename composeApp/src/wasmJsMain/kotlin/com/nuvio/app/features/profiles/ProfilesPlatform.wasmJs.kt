package com.nuvio.app.features.profiles

import kotlinx.browser.localStorage

internal actual object AvatarStorage {
    actual fun loadPayload(): String? = localStorage.getItem("nuvio_avatar_payload")
    actual fun savePayload(payload: String) { localStorage.setItem("nuvio_avatar_payload", payload) }
}

internal actual object ProfileHoverHapticFeedback {
    actual fun prepare() {}
    actual fun perform() {}
    actual fun release() {}
}

internal actual object ProfilePinCacheStorage {
    actual fun loadPayload(profileIndex: Int): String? = localStorage.getItem("nuvio_pin_cache_$profileIndex")
    actual fun savePayload(profileIndex: Int, payload: String) { localStorage.setItem("nuvio_pin_cache_$profileIndex", payload) }
    actual fun removePayload(profileIndex: Int) { localStorage.removeItem("nuvio_pin_cache_$profileIndex") }
}

internal actual object ProfilePinCrypto {
    actual fun sha256Hex(value: String): String = value
}

internal actual object ProfileStorage {
    actual fun loadPayload(): String? = localStorage.getItem("nuvio_profile_payload")
    actual fun savePayload(payload: String) { localStorage.setItem("nuvio_profile_payload", payload) }
}
