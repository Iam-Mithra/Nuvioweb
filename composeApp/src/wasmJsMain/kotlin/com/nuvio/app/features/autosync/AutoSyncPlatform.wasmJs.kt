package com.nuvio.app.features.autosync

internal actual suspend fun <T> autoSyncHttpGet(
    url: String,
    headers: Map<String, String>,
    kind: AutoSyncHttpClientKind,
    timeoutMs: Long?,
    block: suspend (AutoSyncHttpResponse) -> T,
): T {
    error("AutoSync HTTP is unsupported on Web")
}

internal actual fun autoSyncIsCharsetSupported(charsetName: String): Boolean {
    return charsetName.equals("utf-8", ignoreCase = true) || charsetName.equals("utf8", ignoreCase = true)
}

internal actual fun autoSyncDecodeBytes(
    bytes: ByteArray,
    offset: Int,
    length: Int,
    charsetName: String,
    strict: Boolean,
): String? {
    return bytes.decodeToString(offset, offset + length)
}
