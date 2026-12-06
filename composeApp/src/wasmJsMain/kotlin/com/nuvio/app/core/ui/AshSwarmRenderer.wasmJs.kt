package com.nuvio.app.core.ui

import androidx.compose.ui.graphics.drawscope.DrawScope

internal actual val ashSwarmMaxGrainBudget: Int = 0

internal actual class AshSwarmRenderer actual constructor(maxGrains: Int) {
    actual fun draw(
        scope: DrawScope,
        count: Int,
        centersX: FloatArray,
        centersY: FloatArray,
        halfWidths: FloatArray,
        halfHeights: FloatArray,
        colors: IntArray,
    ) {}
}
