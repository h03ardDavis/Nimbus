package com.roxok.nimbus.media

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import com.roxok.nimbus.R
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

@Composable
fun MediaListItem(
    file: AudioFile,
    modifier: Modifier = Modifier
){
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ){
        /*when(file.type){
            MediaType.AUDIO -> Image(
                painter = painterResource(id = R.drawable.album_cover_placeholder),
                contentDescription = null,
                modifier = Modifier.width(100.dp)
            )
        }*/
    }
    /*Text(
        text = "${file.name} - ${file.type}",
        modifier = Modifier
            .padding(16.dp)
    )*/
}