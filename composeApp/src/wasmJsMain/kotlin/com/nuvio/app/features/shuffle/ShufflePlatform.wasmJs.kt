package com.nuvio.app.features.shuffle

import kotlinx.browser.localStorage

internal actual object EpisodeShuffleStorage {
    actual fun load(profileId: Int): String? = localStorage.getItem("nuvio_shuffle_$profileId")
    actual fun save(profileId: Int, payload: String) { localStorage.setItem("nuvio_shuffle_$profileId", payload) }

    actual fun loadPresets(profileId: Int): String? = runCatching { localStorage.getItem("nuvio_multi_shuffle_presets_$profileId") }.getOrNull()
    actual fun savePresets(profileId: Int, payload: String) { runCatching { localStorage.setItem("nuvio_multi_shuffle_presets_$profileId", payload) } }
}
