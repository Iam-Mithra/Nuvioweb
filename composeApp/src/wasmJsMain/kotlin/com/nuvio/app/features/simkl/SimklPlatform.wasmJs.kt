package com.nuvio.app.features.simkl

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.graphics.painter.Painter
import com.nuvio.app.core.time.jsDateNow
import kotlinx.browser.localStorage

@Composable
actual fun simklBrandPainter(asset: SimklBrandAsset): Painter = ColorPainter(Color.Gray)

internal actual object SimklPlatformClock {
    actual fun nowEpochMs(): Long = jsDateNow().toLong()
}

internal actual object SimklPkceCrypto {
    actual fun secureRandomBytes(size: Int): ByteArray = ByteArray(size)
    actual fun sha256(value: ByteArray): ByteArray = value
}

internal actual object SimklAuthStorage {
    actual fun loadMetadataPayload(): String? = null
    actual fun saveMetadataPayload(payload: String) {}
    actual fun loadAccessToken(): String? = localStorage.getItem("nuvio_simkl_token")
    actual fun saveAccessToken(value: String?) {
        if (value == null) localStorage.removeItem("nuvio_simkl_token")
        else localStorage.setItem("nuvio_simkl_token", value)
    }
    actual fun loadCodeVerifier(): String? = null
    actual fun saveCodeVerifier(value: String?) {}
    actual fun removeProfile(profileId: Int) {}
}

internal actual object SimklSyncStorage {
    actual fun loadPayload(): String? = localStorage.getItem("nuvio_simkl_sync_payload")
    actual fun savePayload(payload: String) { localStorage.setItem("nuvio_simkl_sync_payload", payload) }
    actual fun removeProfile(profileId: Int) {}
}
