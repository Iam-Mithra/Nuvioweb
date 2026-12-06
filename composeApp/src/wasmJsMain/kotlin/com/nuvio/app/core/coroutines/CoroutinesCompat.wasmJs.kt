package com.nuvio.app.core.coroutines

import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

public actual fun <T> runBlocking(
    context: CoroutineContext,
    block: suspend CoroutineScope.() -> T
): T {
    var result: Any? = null
    var exception: Throwable? = null
    val scope = CoroutineScope(context)
    scope.launch {
        try {
            result = block()
        } catch (e: Throwable) {
            exception = e
        }
    }
    exception?.let { throw it }
    @Suppress("UNCHECKED_CAST")
    return result as T
}

public actual val ioDispatcher: CoroutineDispatcher
    get() = Dispatchers.Default
