package com.nuvio.app.core.poster

import kotlinx.browser.localStorage

internal actual object CustomPosterUrlStorage {
    actual fun loadPattern(): String? = localStorage.getItem("nuvio_custom_poster_pattern")
    actual fun savePattern(pattern: String?) {
        if (pattern == null) localStorage.removeItem("nuvio_custom_poster_pattern")
        else localStorage.setItem("nuvio_custom_poster_pattern", pattern)
    }
    actual fun loadEnabledScreens(): Set<String>? = null
    actual fun saveEnabledScreens(keys: Set<String>?) {}
}
