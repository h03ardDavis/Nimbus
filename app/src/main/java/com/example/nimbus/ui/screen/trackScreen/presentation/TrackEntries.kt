package com.example.nimbus.ui.screen.trackScreen.presentation

import android.content.Context
import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.produceState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.nimbus.R
import com.example.nimbus.data.TrackMetaData
import com.example.nimbus.data.getMetadata
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.nimbus.ui.components.IconButtonComponent

@Composable
fun TrackEntries(
    popMenu: () -> Unit,
    context: Context,
    uri: Uri?,
    modifier: Modifier = Modifier
){
    val metadataState = produceState<TrackMetaData?>(initialValue = null, uri) {
        value = getMetadata(context, uri)
    }
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,

    ){ metadataState.value?.let { metadata ->
        Row() {
            metadata.artwork?.let {bitmap ->
                Image(
                    bitmap = bitmap.asImageBitmap(),
                    contentDescription = "${metadata.title} Album Cover",
                    modifier = Modifier
                        .size(50.dp)
                        .clip(CircleShape)
                )
            }
            Spacer(Modifier.width(5.dp))
            Column(verticalArrangement = Arrangement.Center, modifier = Modifier.fillMaxHeight().weight(1f)) {
                Text(
                    text = metadata.title ?: "Unknown Title",
                    color = MaterialTheme.colorScheme.onPrimary,
                    maxLines = 1
                )
                Text(
                    text = metadata.artist ?: "Unknown Artist",
                    fontSize = 10.sp,
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }
            IconButtonComponent(
                onClick = popMenu,
                painter = painterResource(R.drawable.more_vert),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onPrimary
            )
        }
    }

    }
}
@Preview
@Composable
fun preview() {
    TrackEntries(
        popMenu = {},
        context = LocalContext.current,
        uri = null
    )
}
