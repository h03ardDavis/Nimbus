package com.roxok.nimbus.ui.screen.trackScreen.components

import android.graphics.BitmapFactory
import android.net.Uri
import androidx.compose.foundation.Image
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.roxok.nimbus.R
import com.roxok.nimbus.ui.component.IconButtonComponent
import com.roxok.nimbus.ui.screen.settingScreen.data.DirectoryViewModel

@Composable
fun TrackEntries(
    popMenu: () -> Unit,
    uri: Uri?,
    viewModel: DirectoryViewModel,
    modifier: Modifier = Modifier
){
    // Trigger metadata load if not cached
    LaunchedEffect(uri) {
        if (uri != null) {
            viewModel.loadMetadata(uri)
        }
    }

    val metadata = uri?.let { viewModel.metadataCache[it] }

    val albumArt = remember(metadata?.artworkBytes) {
        metadata?.artworkBytes?.let { bytes ->
            try {
                // Optimal decoding for small icons
                val options = BitmapFactory.Options().apply {
                    inJustDecodeBounds = true
                }
                BitmapFactory.decodeByteArray(bytes, 0, bytes.size, options)
                
                // Downsample to roughly 100px (standard for 50dp icon)
                options.inSampleSize = calculateInSampleSize(options, 100, 100)
                options.inJustDecodeBounds = false
                
                BitmapFactory.decodeByteArray(bytes, 0, bytes.size, options)
            } catch (_: Exception) {
                null
            }
        }
    }

    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ){
        Row(modifier = Modifier.weight(1f)) {
            if (albumArt != null) {
                Image(
                    bitmap = albumArt.asImageBitmap(),
                    contentDescription = "${metadata?.title} Album Cover",
                    modifier = Modifier
                        .size(50.dp)
                        .clip(RoundedCornerShape(16.dp))
                )
            } else {
                // Placeholder when no art is found or still loading
                Image(
                    painter = painterResource(R.drawable.album_cover_placeholder),
                    contentDescription = "Placeholder",
                    modifier = Modifier
                        .size(50.dp)
                        .clip(RoundedCornerShape(16.dp))
                )
            }
            Spacer(Modifier.width(5.dp))
            Column(
                verticalArrangement = Arrangement.Center, 
                modifier = Modifier.fillMaxHeight()
            ) {
                Text(
                    text = metadata?.title ?: "Loading...",
                    overflow = TextOverflow.Ellipsis,
                    color = MaterialTheme.colorScheme.onPrimary,
                    maxLines = 1
                )
                Text(
                    text = metadata?.artist ?: "Unknown Artist",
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

// Helper to calculate scaling factor for Bitmaps
fun calculateInSampleSize(options: BitmapFactory.Options, reqWidth: Int, reqHeight: Int): Int {
    val (height: Int, width: Int) = options.outHeight to options.outWidth
    var inSampleSize = 1
    if (height > reqHeight || width > reqWidth) {
        val halfHeight: Int = height / 2
        val halfWidth: Int = width / 2
        while (halfHeight / inSampleSize >= reqHeight && halfWidth / inSampleSize >= reqWidth) {
            inSampleSize *= 2
        }
    }
    return inSampleSize
}

@Preview
@Composable
fun PreviewTrackEntry() {
    Text("Track Entry Preview")
}
