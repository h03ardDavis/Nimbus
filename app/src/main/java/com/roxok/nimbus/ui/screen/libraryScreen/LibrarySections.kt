package com.roxok.nimbus.ui.screen.libraryScreen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.remember
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.roxok.nimbus.R
import com.roxok.nimbus.data.AudioFile

@Composable
fun LibrarySection(
    audioFile: List<AudioFile>,
    header: String,
    limit: Int,
    modifier: Modifier = Modifier
){
    val listState = rememberLazyListState()
    val displayedFiles = remember(audioFile) { audioFile.take(limit) }

    Column(modifier = Modifier.padding(10.dp)){
        Text(text = header, color = MaterialTheme.colorScheme.onSurface, style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(5.dp))
        LazyRow(state = listState) {
            items(
                items = displayedFiles,
                key = { it.id }
            ) {
                AsyncImage(
                    model = it.albumArtPath,
                    contentDescription = "${it.title} album art",
                    modifier = Modifier
                        .clip(RoundedCornerShape(5.dp))
                        .requiredSize(120.dp),
                    placeholder = painterResource(id = R.drawable.album_cover_placeholder),
                    error = painterResource(id = R.drawable.album_cover_placeholder)
                )
                Spacer(Modifier.width(10.dp))
            }
            item{
                Box(
                    modifier = Modifier.size(120.dp)
                        . clip(RoundedCornerShape(5.dp))
                        .background(Color.White)
                )
            }
        }
    }
}