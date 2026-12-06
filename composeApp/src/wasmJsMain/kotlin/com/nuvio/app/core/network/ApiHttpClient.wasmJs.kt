package com.nuvio.app.core.network

import io.ktor.client.HttpClient
import io.ktor.client.engine.js.Js
import kotlinx.browser.localStorage

internal actual fun createApiHttpClient(): HttpClient = HttpClient(Js)

internal actual object ServerConfigurationStorage {
    actual fun loadCustom(): ServerConfiguration? = null
    actual fun saveCustom(configuration: ServerConfiguration): Boolean = true
    actual fun useOfficial(): Boolean = true
}
