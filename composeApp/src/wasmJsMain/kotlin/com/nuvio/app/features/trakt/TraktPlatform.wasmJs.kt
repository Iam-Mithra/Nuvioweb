package com.nuvio.app.features.trakt

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.graphics.painter.Painter
import com.nuvio.app.core.time.jsDateNow
import com.nuvio.app.core.time.jsDateParse
import kotlinx.browser.localStorage
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.buildJsonObject

internal actual object TraktAuthStorage {
    actual fun loadPayload(profileId: Int): String? = localStorage.getItem("nuvio_trakt_auth_payload_$profileId")
    actual fun savePayload(profileId: Int, payload: String) { localStorage.setItem("nuvio_trakt_auth_payload_$profileId", payload) }
    actual fun removeProfile(profileId: Int) { localStorage.removeItem("nuvio_trakt_auth_payload_$profileId") }
}

@Composable
actual fun traktBrandPainter(asset: TraktBrandAsset): Painter = ColorPainter(Color.Gray)

internal actual object TraktCommentsStorage {
    actual fun loadEnabled(): Boolean? = null
    actual fun saveEnabled(enabled: Boolean) {}
    actual fun exportToSyncPayload(): JsonObject = buildJsonObject {}
    actual fun replaceFromSyncPayload(payload: JsonObject) {}
}

internal actual object TraktLibraryStorage {
    actual fun loadPayload(): String? = localStorage.getItem("nuvio_trakt_library")
    actual fun savePayload(payload: String) { localStorage.setItem("nuvio_trakt_library", payload) }
}

internal actual object TraktPlatformClock {
    actual fun nowEpochMs(): Long = jsDateNow().toLong()
    actual fun parseIsoDateTimeToEpochMs(value: String): Long? {
        val ms = jsDateParse(value)
        return if (ms.isNaN()) null else ms.toLong()
    }
    actual fun availableProcessors(): Int = 4
}

internal actual object TraktSettingsStorage {
    actual fun loadPayload(): String? = localStorage.getItem("nuvio_trakt_settings")
    actual fun savePayload(payload: String) { localStorage.setItem("nuvio_trakt_settings", payload) }
    actual fun loadPendingWatchProgressSourcePayload(profileId: Int): String? = null
    actual fun savePendingWatchProgressSourcePayload(profileId: Int, payload: String) {}
    actual fun clearPendingWatchProgressSourcePayload(profileId: Int) {}
}
