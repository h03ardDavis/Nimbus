package com.roxok.nimbus.ui.screen.trackScreen.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.roxok.nimbus.R
import com.roxok.nimbus.ui.component.IconButtonComponent
import com.roxok.nimbus.ui.screen.trackScreen.data.AudioFile

@Composable
fun TrackEntries(
    popMenu: () -> Unit,
    audioFile: AudioFile,
    modifier: Modifier = Modifier
){
   /* // Trigger metadata load if not cached
    LaunchedEffect(uri) {
        if (uri != null) {
            viewModel.loadMetadata(uri)
        }
    }

    val metadata = uri?.let { viewModel.metadataCache[it] }
    */

    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ){
        //TODO album art will be clickable and sen album Id to album screen
        Row(modifier = Modifier.weight(1f)) {
            AsyncImage(
                model = audioFile.albumArt,
                contentDescription = "${audioFile.title} album art",
                modifier = Modifier
                    .size(50.dp)
                    .clip(RoundedCornerShape(16.dp)),
                placeholder = painterResource(id = R.drawable.album_cover_placeholder),
                error = painterResource(id = R.drawable.album_cover_placeholder)
            )
            Spacer(Modifier.width(5.dp))
            Column(
                verticalArrangement = Arrangement.Center, 
                modifier = Modifier.fillMaxHeight()
            ) {
                Text(
                    text = audioFile.title ?: "Unknown Title",
                    overflow = TextOverflow.Ellipsis,
                    color = MaterialTheme.colorScheme.onPrimary,
                    maxLines = 1
                )
                Text(
                    text = audioFile.artist ?: "Unknown Artist",
                    fontSize = 10.sp,
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }
        }
        IconButtonComponent(
            onClick = popMenu,
            painter = painterResource(R.drawable.more_vert),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onPrimary
        )
    }
}

@Preview
@Composable
fun PreviewTrackEntry() {
    Text("Track Entry Preview")
}
