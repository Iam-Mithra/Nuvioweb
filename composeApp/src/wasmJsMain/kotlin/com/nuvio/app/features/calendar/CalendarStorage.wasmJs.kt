package com.nuvio.app.features.calendar

import kotlinx.browser.localStorage

internal actual object CalendarStorage {
    actual fun loadPayload(profileId: Int): String? = localStorage.getItem("nuvio_calendar_payload_$profileId")
    actual fun savePayload(profileId: Int, payload: String) { localStorage.setItem("nuvio_calendar_payload_$profileId", payload) }
    actual fun loadViewMode(): String? = localStorage.getItem("nuvio_calendar_view_mode")
    actual fun saveViewMode(value: String) { localStorage.setItem("nuvio_calendar_view_mode", value) }
}
