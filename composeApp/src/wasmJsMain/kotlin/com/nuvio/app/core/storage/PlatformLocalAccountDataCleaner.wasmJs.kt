package com.nuvio.app.core.storage

import kotlinx.browser.localStorage

internal actual object PlatformLocalAccountDataCleaner {
    actual fun wipe() {
        runCatching { localStorage.clear() }
    }
}
