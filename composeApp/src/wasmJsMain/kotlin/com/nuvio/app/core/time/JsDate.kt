package com.nuvio.app.core.time

@JsFun("() => Date.now()")
internal external fun jsDateNow(): Double

@JsFun("(iso) => new Date(iso).getTime()")
internal external fun jsDateParse(iso: String): Double

@JsFun("(ms) => new Date(ms).toISOString()")
internal external fun jsDateToIsoString(ms: Double): String

@JsFun("(ms, locale) => new Date(ms).toLocaleDateString(locale)")
internal external fun jsDateToLocaleDateString(ms: Double, locale: String): String

@JsFun("(ms) => new Date(ms).toLocaleTimeString()")
internal external fun jsDateToLocaleTimeString(ms: Double): String

@JsFun("(ms) => new Date(ms).getFullYear()")
internal external fun jsDateGetFullYear(ms: Double): Int

@JsFun("(ms) => new Date(ms).getMonth() + 1")
internal external fun jsDateGetMonth(ms: Double): Int

@JsFun("(ms) => new Date(ms).getDate()")
internal external fun jsDateGetDate(ms: Double): Int
