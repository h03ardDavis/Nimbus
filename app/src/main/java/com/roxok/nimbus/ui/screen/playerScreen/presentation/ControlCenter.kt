package com.roxok.nimbus.ui.screen.playerScreen.presentation

import androidx.compose.foundation.Image
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.roxok.nimbus.R
import com.roxok.nimbus.data.AudioFile
import com.roxok.nimbus.data.isNotEmpty
import com.roxok.nimbus.data.AudioPlayerEvent
import com.roxok.nimbus.data.AudioPlayerState
import com.roxok.nimbus.ui.screen.trackScreen.data.MainTrackViewModel
import com.roxok.nimbus.ui.theme.NimbusTheme

@Preview
@Composable
fun Preview() {
    val audio: AudioFile? = null
    val scrollState: ScrollState? = null
    ControlCenter(
        scrollState = scrollState,
        state = AudioPlayerState(),
        onEvent = {}
    )
}
@Composable
fun ControlCenterState(
    scrollState: ScrollState?,
    viewModel: MainTrackViewModel = viewModel<MainTrackViewModel>()
) {
    ControlCenter(
        scrollState = scrollState,
        state = viewModel.state,
        onEvent = viewModel::onEvent
    )
}

@Composable
fun ControlCenter(
    scrollState: ScrollState?,
    state: AudioPlayerState,
    onEvent: (AudioPlayerEvent) -> Unit
) {
    NimbusTheme(){
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            state.selectedAudio.albumArt?.let {
                AsyncImage(
                    model = it,
                    contentDescription = "${state.selectedAudio.title} album art",
                    modifier = Modifier
                        .size(200.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .clickable {},
                    placeholder = painterResource(id = R.drawable.album_cover_placeholder),
                    error = painterResource(id = R.drawable.album_cover_placeholder)
                )

            }

            Text(text = state.selectedAudio.title?: "Unknown", color = Color.White)
            Text(text = state.selectedAudio.artist, color = Color.White)
            Spacer(Modifier.height(45.dp))
            Row(horizontalArrangement = Arrangement.SpaceEvenly, verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = {}) {
                    Image(painter = painterResource(R.drawable.add), contentDescription = "Que")
                }
                IconButton(onClick = {}) {
                    Image(
                        painter = painterResource(R.drawable.add),
                        contentDescription = "Favourite"
                    )
                }
            }
            Row(horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = {}) {
                    Image(
                        painter = painterResource(R.drawable.add),
                        contentDescription = "Previous"
                    )
                }
                PlayPauseButton(
                    enabled = state.selectedAudio.isNotEmpty(),
                    isPlaying = state.isPlaying,
                    modifier = Modifier.padding(horizontal = 26.dp),
                    onPlay = { onEvent(AudioPlayerEvent.Play) },
                    onPause = { onEvent(AudioPlayerEvent.Pause) }
                )
                IconButton(onClick = {}) {
                    Image(
                        painter = painterResource(R.drawable.add),
                        contentDescription = "Skip/Next"
                    )
                }
            }

        }
    }
}