package com.nuvio.app.features.downloads

import com.nuvio.app.core.time.jsDateNow
import kotlinx.browser.localStorage

internal actual class DownloadSubtitleStorage actual constructor(localVideoUri: String) {
    actual fun read(fileName: String): String? = null
    actual fun write(fileName: String, text: String) {}
    actual fun localFileUri(fileName: String): String? = null
    actual fun remove() {}
}

internal actual object DownloadsClock {
    actual fun nowEpochMs(): Long = jsDateNow().toLong()
}

internal actual object DownloadsLiveStatusPlatform {
    actual fun onItemsChanged(items: List<DownloadItem>) {}
}

internal actual object DownloadsPlatformDownloader {
    actual fun start(
        request: DownloadPlatformRequest,
        onProgress: (downloadedBytes: Long, totalBytes: Long?) -> Unit,
        onSuccess: (localFileUri: String, totalBytes: Long?) -> Unit,
        onFailure: (message: String) -> Unit,
        onPaused: () -> Unit,
    ): DownloadsTaskHandle = object : DownloadsTaskHandle { override fun cancel() {} }

    actual fun restoreItem(item: DownloadItem): DownloadItem = item
    actual fun removeFile(localFileUri: String?): Boolean = true
    actual fun removePartialFile(destinationFileName: String): Boolean = true
    actual fun resolveLocalFileUri(localFileUri: String?, destinationFileName: String): String? = localFileUri
    actual fun openDownloadsDirectory(): Boolean = false
}

internal actual object DownloadsStorage {
    actual fun loadPayload(): String? = localStorage.getItem("nuvio_downloads_payload")
    actual fun savePayload(payload: String) { localStorage.setItem("nuvio_downloads_payload", payload) }
}
