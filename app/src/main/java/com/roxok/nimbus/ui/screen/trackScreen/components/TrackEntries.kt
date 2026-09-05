package com.roxok.nimbus.ui.screen.trackScreen.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.roxok.nimbus.R
import com.roxok.nimbus.ui.component.IconButtonComponent
import com.roxok.nimbus.data.AudioFile
import com.roxok.nimbus.ui.theme.NimbusTheme

//TODO releases the uri of the file to an external var the passed in as an variable
@Composable
fun TrackEntries(
    audioFile: AudioFile,
    selected: Boolean,
    onClick : (AudioFile) -> Unit,
    popMenu: () -> Unit,
    modifier: Modifier = Modifier
){
    Row(
        modifier = modifier.clickable(onClick = { onClick(audioFile) }),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        //TODO album art will be clickable and sen album Id to album screen
        Row(
            modifier = Modifier.weight(1f),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Spacer(Modifier.width(10.dp))
            AsyncImage(
                model = audioFile.albumArt,
                contentDescription = "${audioFile.title} album art",
                modifier = Modifier
                    .size(50.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .clickable {},
                error = painterResource(id = R.drawable.album_cover_placeholder)
            )
            Spacer(Modifier.width(5.dp))
            Column(
                verticalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxHeight()
            ) {
                Text(
                    text = audioFile.title,
                    overflow = TextOverflow.Ellipsis,
                    color = MaterialTheme.colorScheme.onPrimary,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Normal,
                    maxLines = 1
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = audioFile.artist,
                    style = MaterialTheme.typography.labelSmall,
                    color = Color(0xD7FFFFFF),

                    )
            }
        }
        IconButtonComponent(
            onClick = popMenu,
            painter = painterResource(R.drawable.more_vert),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onPrimary,
            modifier = Modifier.background(color = Color.Transparent)
        )
    }
}
