package com.nuvio.app.features.search

import kotlinx.browser.localStorage

internal actual object DiscoverSelectionStorage {
    actual fun loadCatalogKey(): String? = localStorage.getItem("nuvio_discover_catalog_key")
    actual fun saveCatalogKey(catalogKey: String) { localStorage.setItem("nuvio_discover_catalog_key", catalogKey) }
}

internal actual object SearchHistoryStorage {
    actual fun loadPayload(): String? = localStorage.getItem("nuvio_search_history_payload")
    actual fun savePayload(payload: String) { localStorage.setItem("nuvio_search_history_payload", payload) }
    actual fun loadEnabled(): Boolean? = null
    actual fun saveEnabled(enabled: Boolean) {}
}
