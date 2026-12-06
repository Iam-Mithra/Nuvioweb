package com.nuvio.app

class WasmPlatform : Platform {
    override val name: String = "WebAssembly (Browser)"
}

actual fun getPlatform(): Platform = WasmPlatform()

internal actual val isIos: Boolean = false

internal actual val supportsPosterNavigationMotion: Boolean = false
