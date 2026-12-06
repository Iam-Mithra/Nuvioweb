package com.nuvio.app.features.updater

actual object AppUpdaterPlatform {
    actual val isSupported: Boolean = false
    actual val isDebugBuild: Boolean = false
    actual fun getSupportedAbis(): List<String> = emptyList()
    actual fun getIgnoredTag(): String? = null
    actual fun setIgnoredTag(tag: String?) {}
    actual fun getUpdateChannel(): String? = null
    actual fun setUpdateChannel(channel: String) {}
    actual fun deleteDownloadedApk(path: String) {}
    actual suspend fun downloadApk(
        assetUrl: String,
        assetName: String,
        onProgress: (downloadedBytes: Long, totalBytes: Long?) -> Unit,
    ): Result<String> = Result.failure(Exception("Unsupported on Web"))
    actual fun canRequestPackageInstalls(): Boolean = false
    actual fun openUnknownSourcesSettings() {}
    actual fun installDownloadedApk(path: String): Result<Unit> = Result.failure(Exception("Unsupported on Web"))
}
