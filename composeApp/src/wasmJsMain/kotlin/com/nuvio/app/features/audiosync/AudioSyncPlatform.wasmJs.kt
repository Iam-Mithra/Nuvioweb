package com.nuvio.app.features.audiosync

internal actual fun startAudioSyncThread(name: String, body: () -> Unit) {
    body()
}

internal actual fun audioSyncIso3Language(value: String, code: String): String? = null

internal actual fun ensureAudioSyncInitialized() {}
