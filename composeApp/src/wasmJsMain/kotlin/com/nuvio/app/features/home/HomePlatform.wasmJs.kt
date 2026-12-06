package com.nuvio.app.features.home

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.nuvio.app.features.home.components.CollectionCardRemoteImage
import kotlinx.browser.localStorage

internal actual object HomeCatalogSettingsStorage {
    actual fun loadPayload(): String? = localStorage.getItem("nuvio_home_catalog_settings")
    actual fun savePayload(payload: String) { localStorage.setItem("nuvio_home_catalog_settings", payload) }
}
