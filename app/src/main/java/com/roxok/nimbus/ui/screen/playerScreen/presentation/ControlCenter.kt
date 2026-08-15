package com.roxok.nimbus.ui.screen.playerScreen.presentation

import androidx.compose.foundation.Image
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.roxok.nimbus.R
import com.roxok.nimbus.data.AudioFile
import com.roxok.nimbus.data.isNotEmpty
import com.roxok.nimbus.data.AudioPlayerEvent
import com.roxok.nimbus.ui.screen.trackScreen.data.MainTrackViewModel

@Composable
fun ControlCenter(
    audio: AudioFile,
    scrollState: ScrollState,
    viewModel: MainTrackViewModel
) {
    val state = viewModel.state

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
        ) {
            AsyncImage(
                model = state.selectedAudio.albumArt,
                contentDescription = "${state.selectedAudio.title} album art",
                modifier = Modifier
                    .size(100.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .clickable{},
                placeholder = painterResource(id = R.drawable.album_cover_placeholder),
                error = painterResource(id = R.drawable.album_cover_placeholder)
           )
            Row(horizontalArrangement = Arrangement.SpaceEvenly) {
                IconButton(onClick = {}) {
                    Image(painter = painterResource(R.drawable.add), contentDescription = "Que")
                }
                IconButton(onClick = {}) {
                    Image(painter = painterResource(R.drawable.add), contentDescription = "Favourite")
                }
            }
            Row(horizontalArrangement = Arrangement.SpaceBetween) {
                IconButton(onClick = {}) {
                    Image(painter = painterResource(R.drawable.add), contentDescription = "Previous")
                }
                PlayPauseButton(
                    enabled = state.selectedAudio.isNotEmpty(),
                    isPlaying = state.isPlaying,
                    modifier = Modifier.padding(horizontal = 26.dp),
                    onPlay = {viewModel.onEvent(event = AudioPlayerEvent.Play)},
                    onPause = {viewModel.onEvent(event = AudioPlayerEvent.Pause)}
                )
                IconButton(onClick = {}) {
                    Image(painter = painterResource(R.drawable.add), contentDescription = "Skip/Next")
                }
           }

       }
}