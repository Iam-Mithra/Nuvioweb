package com.nuvio.app.features.details

import kotlinx.browser.localStorage

internal actual object MetaScreenSettingsStorage {
    actual fun loadPayload(): String? = localStorage.getItem("nuvio_meta_screen_settings")
    actual fun savePayload(payload: String) { localStorage.setItem("nuvio_meta_screen_settings", payload) }
}

internal actual object SeasonViewModeStorage {
    actual fun load(): SeasonViewMode? = localStorage.getItem("nuvio_season_view_mode")?.let(SeasonViewMode::parse)
    actual fun save(mode: SeasonViewMode) { localStorage.setItem("nuvio_season_view_mode", SeasonViewMode.persist(mode)) }
}
