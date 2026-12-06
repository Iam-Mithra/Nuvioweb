package com.nuvio.app.features.library

import com.nuvio.app.core.time.jsDateNow
import kotlinx.browser.localStorage

internal actual object LibraryClock {
    actual fun nowEpochMs(): Long = jsDateNow().toLong()
}

internal actual object LibraryDisplaySettingsStorage {
    actual fun loadPayload(): String? = localStorage.getItem("nuvio_library_display_settings")
    actual fun savePayload(payload: String) { localStorage.setItem("nuvio_library_display_settings", payload) }
}

internal actual object LibraryStorage {
    actual fun loadPayload(profileId: Int): String? = localStorage.getItem("nuvio_library_payload_$profileId")
    actual fun savePayload(profileId: Int, payload: String) { localStorage.setItem("nuvio_library_payload_$profileId", payload) }
}
