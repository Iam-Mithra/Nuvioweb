package com.nuvio.app.core.ui

import kotlinx.browser.localStorage

internal actual object CardDepthStyleStorage {
    actual fun loadPayload(): String? = localStorage.getItem("nuvio_card_depth_style")
    actual fun savePayload(payload: String) { localStorage.setItem("nuvio_card_depth_style", payload) }
}

internal actual object PosterCardStyleStorage {
    actual fun loadPayload(): String? = localStorage.getItem("nuvio_poster_card_style")
    actual fun savePayload(payload: String) { localStorage.setItem("nuvio_poster_card_style", payload) }
}
