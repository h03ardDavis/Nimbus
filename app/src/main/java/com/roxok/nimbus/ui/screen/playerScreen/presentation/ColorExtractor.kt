package com.roxok.nimbus.ui.screen.playerScreen.presentation

import android.graphics.Bitmap
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.palette.graphics.Palette
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

suspend fun extractBackgroundColor(bitmap: Bitmap): Color = withContext(Dispatchers.Default) {
    val palette = Palette.from(bitmap).generate()
    val rgb = palette.getDominantSwatch()?.rgb
        ?: palette.getVibrantSwatch()?.rgb
        ?: palette.getMutedSwatch()?.rgb

    if (rgb != null) Color(rgb) else Color.DarkGray // Fallback color
}

fun Color.isDark(): Boolean {
    return this.luminance() < 0.5f
}
