package com.roxok.nimbus.ui.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.kyant.backdrop.backdrops.LayerBackdrop
import com.kyant.backdrop.backdrops.rememberLayerBackdrop
import com.kyant.backdrop.drawBackdrop
import com.kyant.backdrop.effects.blur
import com.kyant.backdrop.effects.lens
import com.kyant.backdrop.effects.vibrancy
import com.roxok.nimbus.R
import com.roxok.nimbus.data.AudioPlayerEvent
import com.roxok.nimbus.data.AudioPlayerState
import com.roxok.nimbus.data.isNotEmpty
import com.roxok.nimbus.ui.screen.libraryScreen.LibraryViewModel
import com.roxok.nimbus.ui.screen.playerScreen.presentation.ControlCenter
import com.roxok.nimbus.ui.screen.playerScreen.presentation.PlayPauseButton
import com.roxok.nimbus.ui.screen.trackScreen.data.MainTrackViewModel
@Preview
@Composable
fun Preview() {
    val backdrop = rememberLayerBackdrop()

    MediaControl(backdrop, {},AudioPlayerState(), {},Modifier)
}

@Composable
fun MediaControlState(
    backdrop: LayerBackdrop,
    onClick: () -> Unit,
    viewModel: MainTrackViewModel,
    modifier: Modifier = Modifier
) {
    MediaControl(
        backdrop,
        onClick,
        viewModel.state,
        viewModel::onEvent,
        modifier = modifier
    )
}

@Composable
fun MediaControl(backdrop: LayerBackdrop, onClick: () -> Unit, state: AudioPlayerState, onEvent: (AudioPlayerEvent) -> Unit, modifier: Modifier) {

    val color = MaterialTheme.colorScheme.surface

    Row(
        modifier = modifier
            .clickable(onClick = onClick)
            .drawBackdrop(
                backdrop = backdrop,
                shape = { CircleShape },
                effects = {
                    vibrancy()
                    blur(4f.dp.toPx(), TileMode.Repeated)
                    lens(22f.dp.toPx(), 32f.dp.toPx())
                },
                onDrawSurface = { drawRect(color.copy(alpha = 0.5f)) }
            )
            .fillMaxWidth()
            .height(64.dp)
            .padding(start = 7.dp, end = 7.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically){
            AsyncImage(
                model = state.selectedAudio.albumArt,
                contentDescription = "${state.selectedAudio.title} album art",
                modifier = Modifier
                    .size(50.dp)
                    .clip(CircleShape)
                    .clickable {},
                placeholder = painterResource(id = R.drawable.album_cover_placeholder),
                error = painterResource(id = R.drawable.album_cover_placeholder)
            )
            Spacer(Modifier.width(4.dp))
            Column(verticalArrangement = Arrangement.Center) {
                Text(text = state.selectedAudio.title.ifEmpty { "Unknown" }, color = Color.White)
                Text(text = state.selectedAudio.artist.ifEmpty { "Unknown" }, color = Color.White)
            }
        }
        Row() {
            PlayPauseButton(
                enabled = state.selectedAudio.isNotEmpty(),
                isPlaying = state.isPlaying,
                modifier = Modifier.padding(horizontal = 0.dp).requiredSize(60.dp),
                onPlay = { onEvent(AudioPlayerEvent.Play) },
                onPause = { onEvent(AudioPlayerEvent.Pause) }
            )

        }
    }
}