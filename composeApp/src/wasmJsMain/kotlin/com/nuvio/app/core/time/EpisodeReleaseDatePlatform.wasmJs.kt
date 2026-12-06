package com.nuvio.app.core.time

internal actual object EpisodeReleaseDatePlatform {
    actual fun nowEpochMs(): Long = jsDateNow().toLong()
    actual fun localIsoDateAtEpochMs(epochMs: Long): String? {
        return jsDateToIsoString(epochMs.toDouble()).take(10)
    }
    actual fun localDateTimeToEpochMs(normalizedIsoDateTime: String): Long? {
        val ms = jsDateParse(normalizedIsoDateTime)
        return if (ms.isNaN()) null else ms.toLong()
    }
}
