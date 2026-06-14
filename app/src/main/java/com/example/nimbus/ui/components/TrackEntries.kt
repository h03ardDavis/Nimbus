package com.example.nimbus.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.nimbus.R

@Composable
fun TrackEntries(
    title: String,
    @DrawableRes albumCover: Int,
    artist:String,
    popMenu: () -> Unit,
    modifier: Modifier = Modifier
){
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,

    ){
        Row(){
            Image(
                painter = painterResource(albumCover),
                contentDescription = "$title album cover",
                modifier = Modifier
                    .size(50.dp)
                    .clip(CircleShape)
            )
            Spacer(Modifier.width(5.dp))
            Column(verticalArrangement = Arrangement.Center, modifier = Modifier.fillMaxHeight()) {
                Text(text = title, color = MaterialTheme.colorScheme.onPrimary)
                Text(text = artist, color = MaterialTheme.colorScheme.onPrimary)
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
@Composable
@Preview
fun Preview() {
    TrackEntries(
        title = "Song Title",
        albumCover = R.drawable.album_cover_placeholder,
        artist = "Bull",
        popMenu = {},
        modifier = Modifier.fillMaxWidth().height(62.dp).padding(5.dp)


        )
}
