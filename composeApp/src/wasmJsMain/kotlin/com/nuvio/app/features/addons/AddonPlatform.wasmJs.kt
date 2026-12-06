package com.nuvio.app.features.addons

import io.ktor.client.HttpClient
import io.ktor.client.engine.js.Js
import io.ktor.client.request.get
import io.ktor.client.request.headers
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.bodyAsBytes
import io.ktor.client.statement.bodyAsText
import io.ktor.http.ContentType
import io.ktor.http.contentType

internal actual object AddonStorage {
    actual fun loadInstalledAddonUrls(profileId: Int): List<String> = emptyList()
    actual fun saveInstalledAddonUrls(profileId: Int, urls: List<String>) {}
    actual fun loadAddonEnabledStates(profileId: Int): Map<String, Boolean> = emptyMap()
    actual fun saveAddonEnabledStates(profileId: Int, states: Map<String, Boolean>) {}
}

private val addonHttpClient by lazy { HttpClient(Js) }

actual suspend fun httpGetText(url: String): String {
    return addonHttpClient.get(url).bodyAsText()
}

actual suspend fun httpPostJson(url: String, body: String): String {
    return addonHttpClient.post(url) {
        contentType(ContentType.Application.Json)
        setBody(body)
    }.bodyAsText()
}

actual suspend fun httpGetTextWithHeaders(url: String, headers: Map<String, String>): String {
    return addonHttpClient.get(url) {
        headers { headers.forEach { (k, v) -> append(k, v) } }
    }.bodyAsText()
}

actual suspend fun httpPostJsonWithHeaders(url: String, body: String, headers: Map<String, String>): String {
    return addonHttpClient.post(url) {
        contentType(ContentType.Application.Json)
        headers { headers.forEach { (k, v) -> append(k, v) } }
        setBody(body)
    }.bodyAsText()
}

actual suspend fun httpRequestRaw(
    method: String,
    url: String,
    headers: Map<String, String>,
    body: String,
    followRedirects: Boolean,
    maxResponseBodyBytes: Int,
    bodyBytes: ByteArray?
): RawHttpResponse {
    val resp = addonHttpClient.get(url) {
        headers { headers.forEach { (k, v) -> append(k, v) } }
    }
    val bytes = resp.bodyAsBytes()
    val respHeaders = mutableMapOf<String, String>()
    resp.headers.forEach { name, values -> respHeaders[name] = values.joinToString(",") }
    return RawHttpResponse(
        status = resp.status.value,
        statusText = resp.status.description,
        url = url,
        body = bytes.decodeToString(),
        headers = respHeaders,
        bodyBytes = bytes
    )
}
