package com.nuvio.app.core.auth

import kotlinx.browser.localStorage

internal actual object AuthStorage {
    actual fun loadAnonymousUserId(): String? {
        return runCatching { localStorage.getItem("nuvio_anon_user_id") }.getOrNull()
    }

    actual fun saveAnonymousUserId(userId: String) {
        runCatching { localStorage.setItem("nuvio_anon_user_id", userId) }
    }

    actual fun clearAnonymousUserId() {
        runCatching { localStorage.removeItem("nuvio_anon_user_id") }
    }

    actual fun loadFlag(key: String): Boolean {
        return runCatching { localStorage.getItem("nuvio_flag_$key")?.toBoolean() }.getOrNull() ?: false
    }

    actual fun saveFlag(key: String, value: Boolean) {
        runCatching { localStorage.setItem("nuvio_flag_$key", value.toString()) }
    }
}

internal actual fun currentDeviceClientMetadata(): DeviceClientMetadata = DeviceClientMetadata(
    deviceName = "Web Browser",
    platform = "wasm-js"
)
