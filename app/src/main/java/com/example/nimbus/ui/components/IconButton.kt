package com.example.nimbus.ui.components

import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.unit.dp

@Composable
fun IconButtonComponent(
    onClick: () -> Unit,
    painter: Painter,
    contentDescription: String?,
    tint: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier
) {
    IconButton(
        onClick = onClick,
        modifier = Modifier
            .size(40.dp)
        /*.drawBackdrop(
            backdrop = backdrop,
            shape = { CircleShape },
            effects = {
                blur(4f.dp.toPx())
                lens(16f.dp.toPx(), 32f.dp.toPx())
            }
        )*/
    ) {
        Icon(
            painter = painter,
            contentDescription = contentDescription,
            tint = tint
        )
    }
}