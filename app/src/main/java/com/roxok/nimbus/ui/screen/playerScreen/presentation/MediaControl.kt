package com.roxok.nimbus.ui.screen.playerScreen.presentation

import android.graphics.Bitmap
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.kyant.backdrop.backdrops.LayerBackdrop
import com.kyant.backdrop.backdrops.layerBackdrop
import com.kyant.backdrop.backdrops.rememberLayerBackdrop
import com.kyant.backdrop.drawBackdrop
import com.kyant.backdrop.effects.blur
import com.kyant.backdrop.effects.lens
import com.kyant.backdrop.effects.vibrancy
import com.roxok.nimbus.R
import com.roxok.nimbus.data.AudioPlayerEvent
import com.roxok.nimbus.data.AudioPlayerState
import com.roxok.nimbus.data.isNotEmpty
import com.roxok.nimbus.ui.screen.trackScreen.data.MainTrackViewModel
import com.roxok.nimbus.ui.theme.NimbusTheme

@Preview
@Composable
fun MediaPreview() {
    val backdrop = rememberLayerBackdrop()
    MediaControl({},AudioPlayerState(), {},Modifier)
}

@Composable
fun MediaControlState(
    onClick: () -> Unit,
    viewModel: MainTrackViewModel,
    modifier: Modifier = Modifier
) {
    MediaControl(
        onClick,
        viewModel.state,
        viewModel::onEvent,
        modifier = modifier
    )
}

@Composable
fun MediaControl(onClick: () -> Unit, state: AudioPlayerState, onEvent: (AudioPlayerEvent) -> Unit, modifier: Modifier) {

    var backgroundColor by remember { mutableStateOf(Color.DarkGray) }
    val albumArtBitmap: Bitmap? = state.selectedAudio.albumArt
    LaunchedEffect(albumArtBitmap) {
        albumArtBitmap?.let {
            backgroundColor = extractBackgroundColor(it)
        }
    }
    //TODO cloud underlay
    NimbusTheme(){
        Row(
            modifier = modifier
                .clickable(onClick = onClick)
                .clip(RoundedCornerShape(10.dp))
                //.border(width = 1.5.dp, color = Color.DarkGray, CircleShape)
                .background(
                    Brush.horizontalGradient(
                    colors = listOf(
                        backgroundColor,
                        backgroundColor.darken(0.7f),
                    )
                ))
               /* .drawBackdrop(
                    backdrop = backdrop,
                    shape = { CircleShape },
                    effects = {
                        vibrancy()
                        blur(4f.dp.toPx(), TileMode.Repeated)
                        lens(22f.dp.toPx(), 32f.dp.toPx())
                    },
                    onDrawSurface = { drawRect(color.copy(alpha = 0.5f)) }
                )*/
                .fillMaxWidth()
                .height(64.dp)
                .padding(start = 6.dp, end = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                AsyncImage(
                    model = state.selectedAudio.albumArtPath ?: state.selectedAudio.albumArt,
                    contentDescription = "${state.selectedAudio.title} album art",
                    modifier = Modifier
                        .size(50.dp)
                        .clip(RoundedCornerShape(5.dp)) ,
                    placeholder = painterResource(id = R.drawable.album_cover_placeholder),
                    error = painterResource(id = R.drawable.album_cover_placeholder)
                )
                Spacer(Modifier.width(4.dp))
                Column(verticalArrangement = Arrangement.Center) {
                    Text(
                        text = state.selectedAudio.title.ifEmpty { "Unknown" },
                        fontSize = 17.sp,
                        color = if (backgroundColor.isDark()) Color.White else Color.Black,
                        textAlign = TextAlign.Start,
                        style = MaterialTheme.typography.labelMedium,
                        overflow = TextOverflow.Ellipsis,
                        maxLines = 1,
                    )
                    Spacer(Modifier.height(3.dp))
                    Text(
                        text = state.selectedAudio.artist.ifEmpty { "Unknown" },
                        color = if (backgroundColor.isDark()) Color.White else Color.Black ,
                        textAlign = TextAlign.Center,
                        style = MaterialTheme.typography.labelSmall,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
            Row() {
                PlayPauseButton(
                    enabled = state.selectedAudio.isNotEmpty(),
                    isPlaying = state.isPlaying,
                    modifier = Modifier
                        .padding(horizontal = 0.dp)
                        .requiredSize(60.dp),
                    onPlay = { onEvent(AudioPlayerEvent.Play) },
                    onPause = { onEvent(AudioPlayerEvent.Pause) }
                )

            }
        }
    }
}
fun Color.darken(factor: Float = 0.7f): Color {
    return this.copy(
        red = (this.red * factor).coerceIn(0f, 1f),
        green = (this.green * factor).coerceIn(0f, 1f),
        blue = (this.blue * factor).coerceIn(0f, 1f),
        alpha = this.alpha
    )
}