package com.nuvio.app.features.collection

import kotlinx.browser.localStorage

internal actual object CollectionMobileSettingsStorage {
    actual fun loadPayload(): String? = localStorage.getItem("nuvio_collection_mobile_settings")
    actual fun savePayload(payload: String) { localStorage.setItem("nuvio_collection_mobile_settings", payload) }
}

internal actual object CollectionStorage {
    actual fun loadPayload(): String? = localStorage.getItem("nuvio_collection_payload")
    actual fun savePayload(payload: String) { localStorage.setItem("nuvio_collection_payload", payload) }
}
