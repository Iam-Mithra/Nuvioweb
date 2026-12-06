package com.nuvio.app.features.watched

import com.nuvio.app.core.time.jsDateNow
import kotlinx.browser.localStorage

actual object WatchedClock {
    actual fun nowEpochMs(): Long = jsDateNow().toLong()
}

actual object WatchedStorage {
    actual fun loadPayload(profileId: Int): String? = localStorage.getItem("nuvio_watched_payload_$profileId")
    actual fun savePayload(profileId: Int, payload: String) { localStorage.setItem("nuvio_watched_payload_$profileId", payload) }
}
