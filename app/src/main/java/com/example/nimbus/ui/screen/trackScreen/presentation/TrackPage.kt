package com.example.nimbus.ui.screen.trackScreen.presentation

import android.os.Build
import androidx.annotation.OptIn
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.media3.common.util.UnstableApi
import com.example.nimbus.ui.screen.settingScreen.data.DirectoryViewModel


@OptIn(UnstableApi::class)
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun TracksPage() {
    val viewModel = viewModel<DirectoryViewModel>()

    //1. Convert your saved string back into a real Android Uri object safely
    val uriString = viewModel.folderUriString
    val directoryUri = remember(uriString) {
        if (!uriString.isNullOrBlank()) uriString.toUri() else null
    }

    val filesList by viewModel.filesList.collectAsStateWithLifecycle()

    //3. Render the file names cleanly using a scrollable LazyColumn
    if (filesList.isEmpty()) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = if (directoryUri == null) "No folder selected. Please check Setting" else "No files found in folder.",
                color = Color.Gray
            )
        }
    } else {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(items = filesList, key = { it.uri.toString() }) { file ->
                TrackEntries(
                    popMenu = {},
                    uri = file.uri,
                    viewModel = viewModel
                )
            }
        }
    }
}
