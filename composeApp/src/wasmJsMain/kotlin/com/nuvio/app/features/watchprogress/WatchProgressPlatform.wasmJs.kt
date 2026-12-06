package com.nuvio.app.features.watchprogress

import com.nuvio.app.core.time.jsDateNow
import com.nuvio.app.core.time.jsDateParse
import com.nuvio.app.core.time.jsDateToIsoString
import kotlinx.browser.localStorage

internal actual object ContinueWatchingEnrichmentStorage {
    actual fun loadPayload(key: String): String? = localStorage.getItem("nuvio_cw_enrichment_$key")
    actual fun savePayload(key: String, payload: String) { localStorage.setItem("nuvio_cw_enrichment_$key", payload) }
    actual fun removePayload(key: String) { localStorage.removeItem("nuvio_cw_enrichment_$key") }
}

internal actual object ContinueWatchingPreferencesStorage {
    actual fun loadPayload(): String? = localStorage.getItem("nuvio_cw_prefs_payload")
    actual fun savePayload(payload: String) { localStorage.setItem("nuvio_cw_prefs_payload", payload) }
}

actual object CurrentDateProvider {
    actual fun todayIsoDate(): String = jsDateToIsoString(jsDateNow()).take(10)
    actual fun localStartOfDayEpochMs(isoDate: String): Long? {
        val ms = jsDateParse(isoDate)
        return if (ms.isNaN()) null else ms.toLong()
    }
}

internal actual object ResumePromptStorage {
    actual fun loadWasInPlayer(): Boolean = false
    actual fun saveWasInPlayer(value: Boolean) {}
    actual fun loadLastPlayerVideoId(): String? = null
    actual fun saveLastPlayerVideoId(videoId: String?) {}
}

internal actual object WatchProgressClock {
    actual fun nowEpochMs(): Long = jsDateNow().toLong()
}

internal actual object WatchProgressStorage {
    actual fun loadPayload(profileId: Int): String? = localStorage.getItem("nuvio_watch_progress_payload_$profileId")
    actual fun savePayload(profileId: Int, payload: String) { localStorage.setItem("nuvio_watch_progress_payload_$profileId", payload) }
}
