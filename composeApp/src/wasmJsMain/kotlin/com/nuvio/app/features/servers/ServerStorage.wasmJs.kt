package com.nuvio.app.features.servers

import kotlinx.browser.localStorage

internal actual object ServerStorage {
    actual fun read(key: String): String? = localStorage.getItem("nuvio_server_$key")
    actual fun write(key: String, value: String?) {
        if (value == null) localStorage.removeItem("nuvio_server_$key")
        else localStorage.setItem("nuvio_server_$key", value)
    }
    actual fun clear() {}
}
