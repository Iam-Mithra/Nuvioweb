package com.nuvio.app.features.p2p

import kotlinx.browser.localStorage
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

internal actual object P2pSettingsStorage {
    actual fun loadP2pEnabled(): Boolean? = null
    actual fun saveP2pEnabled(enabled: Boolean) {}
    actual fun loadEnableUpload(): Boolean? = null
    actual fun saveEnableUpload(enabled: Boolean) {}
    actual fun loadHideTorrentStats(): Boolean? = null
    actual fun saveHideTorrentStats(enabled: Boolean) {}
    actual fun loadTorrentProfile(): String? = null
    actual fun saveTorrentProfile(profile: String) {}
    actual fun loadCacheSize(): String? = null
    actual fun saveCacheSize(size: String) {}
}

actual object P2pStreamingEngine {
    actual val state: StateFlow<P2pStreamingState> = MutableStateFlow(P2pStreamingState.Idle)
    actual val cacheState: StateFlow<P2pCacheUiState> = MutableStateFlow(P2pCacheUiState())
    actual suspend fun startStream(request: P2pStreamRequest): String = error("P2P is unsupported on Web")
    actual suspend fun clearCache(): P2pCacheClearResult = P2pCacheClearResult(0, 0, 0)
    actual fun stopStream() {}
    actual fun shutdown() {}
}
