package com.roxok.nimbus.ui.screen.playerScreen.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.indication
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.roxok.nimbus.R

@Composable
fun PlayPauseButton(
    enabled: Boolean,
    onPlay: () -> Unit,
    onPause: () -> Unit,
    isPlaying: Boolean,
    modifier: Modifier = Modifier,

) {
    Box(
        modifier = modifier

            .clip(shape = CircleShape)
            .requiredSize(54.dp)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                enabled = true,
                onClick = {if (isPlaying) onPause() else onPlay()},
                role = Role.Button
            )
            .background(MaterialTheme.colorScheme.primary),
        contentAlignment = Alignment.Center
    ){
        Icon(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            painter = painterResource(id = if (isPlaying) R.drawable.icons8_play_96 else R.drawable.icons8_pause_96),
            contentDescription = ""
        )

    }

}