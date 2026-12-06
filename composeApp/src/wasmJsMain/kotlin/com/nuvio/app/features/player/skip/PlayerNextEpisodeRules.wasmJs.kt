package com.nuvio.app.features.player.skip

import com.nuvio.app.core.time.jsDateGetDate
import com.nuvio.app.core.time.jsDateGetFullYear
import com.nuvio.app.core.time.jsDateGetMonth
import com.nuvio.app.core.time.jsDateNow

internal actual fun currentDateComponents(): DateComponents {
    val ms = jsDateNow()
    return DateComponents(
        year = jsDateGetFullYear(ms),
        month = jsDateGetMonth(ms),
        day = jsDateGetDate(ms)
    )
}
