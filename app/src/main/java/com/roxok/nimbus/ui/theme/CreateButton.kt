package com.roxok.nimbus.ui.theme

import androidx.compose.foundation.layout.fitInside
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.kyant.backdrop.backdrops.LayerBackdrop
import com.kyant.backdrop.drawBackdrop
import com.kyant.backdrop.effects.blur
import com.kyant.backdrop.effects.lens
import com.kyant.backdrop.effects.vibrancy
import com.roxok.nimbus.R

@Composable
fun CreateButton(onClick : () -> Unit, backdrop: LayerBackdrop){
    val createColor = MaterialTheme.colorScheme.primary

    IconButton(onClick = onClick, modifier = Modifier
        .drawBackdrop(
            backdrop = backdrop,
            shape = { CircleShape },
            effects = {
                vibrancy()
                blur(4f.dp.toPx(), TileMode.Repeated)
                lens(22f.dp.toPx(), 32f.dp.toPx())
            },
            onDrawSurface = { drawRect(createColor.copy(alpha = 0.5f)) }
        )
        .size(64f.dp))
    {
        Icon(
            painter = painterResource(R.drawable.add),
            contentDescription = null,
            modifier = Modifier.size(35.dp)
        )
    }
}