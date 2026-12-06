package com.nuvio.app.core.ui

import androidx.compose.ui.graphics.ImageBitmap
import coil3.Image

internal actual fun prepareArtworkBackdrop(image: Image): ImageBitmap {
    return ImageBitmap(1, 1)
}

internal actual fun sampleBackdropPixels(image: Image, targetWidth: Int): SampledPixels? = null
