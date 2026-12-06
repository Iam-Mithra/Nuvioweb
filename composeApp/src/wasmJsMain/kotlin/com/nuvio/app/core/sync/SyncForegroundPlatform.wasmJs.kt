package com.nuvio.app.core.sync

import kotlinx.browser.localStorage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

internal actual object AppForegroundMonitor {
    actual fun events(): Flow<AppVisibility> = flowOf(AppVisibility.Foreground)
}

internal actual object SyncClientIdentityStorage {
    actual fun loadClientId(): String? = localStorage.getItem("nuvio_sync_client_id")
    actual fun saveClientId(clientId: String) {
        localStorage.setItem("nuvio_sync_client_id", clientId)
    }
}
