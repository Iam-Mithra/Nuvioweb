package com.nuvio.app.core.format

import com.nuvio.app.core.time.jsDateParse
import com.nuvio.app.core.time.jsDateToLocaleDateString
import com.nuvio.app.core.time.jsDateToLocaleTimeString

internal actual fun formatDateSkeleton(isoDate: String, localeTag: String, skeleton: String): String {
    val ms = jsDateParse(isoDate)
    if (ms.isNaN()) return isoDate
    return jsDateToLocaleDateString(ms, localeTag)
}

internal actual fun firstDayOfWeek(): Int = 1

actual fun formatLocalDateTime(epochMs: Long): String {
    val ms = epochMs.toDouble()
    return "${jsDateToLocaleDateString(ms, "en")} ${jsDateToLocaleTimeString(ms)}"
}

actual fun formatLocalTime(epochMs: Long): String {
    return jsDateToLocaleTimeString(epochMs.toDouble())
}

internal actual fun formatCalendarDate(
    isoDate: String,
    localeTag: String,
    includeYear: Boolean,
    abbreviatedMonth: Boolean,
): String {
    val ms = jsDateParse(isoDate)
    if (ms.isNaN()) return isoDate
    return jsDateToLocaleDateString(ms, localeTag)
}
