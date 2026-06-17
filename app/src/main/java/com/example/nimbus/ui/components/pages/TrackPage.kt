package com.example.nimbus.ui.components.pages

import android.net.Uri
import android.os.Build
import androidx.annotation.OptIn
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.documentfile.provider.DocumentFile
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.media3.common.util.UnstableApi
import com.example.nimbus.viewModel.DirectoryViewModel
import kotlin.text.startsWith
import androidx.core.net.toUri


@OptIn(UnstableApi::class)
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun TracksPage() {
    val viewModel = viewModel<DirectoryViewModel>()
    val context = LocalContext.current

    //1. Convert your saved string back into a real Android Uri object safely
    val uriString = viewModel.selectedFolderUriString
    val directoryUri = remember(uriString) {
        if (!uriString.isNullOrBlank()) uriString.toUri() else null
    }

    //2.Read the directory entries using DocumentFile API
    val filesList = remember(directoryUri) {
        if (directoryUri != null) {
            val documentFile = DocumentFile.fromTreeUri(context, directoryUri)
            //List all files inside the folder, or an empty array if none found
            documentFile?.listFiles()?.filter { file ->
                val mimeType = file.type
                val name = file.name?.lowercase() ?: ""

                file.isFile && (
                        (mimeType != null && mimeType.startsWith("audio")) ||
                                name.endsWith("mp3") ||
                                name.endsWith("m4a") ||
                                name.endsWith("m4a") ||
                                name.endsWith("wav") ||
                                name.endsWith("flac") ||
                                name.endsWith("ogg") ||
                                name.endsWith("acc")

                        )
            } ?: emptyList()
        } else {
            emptyList()
        }
    }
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
            items(filesList) { file ->
                file.name?.let { fileName ->
                    Text(
                        text = fileName,
                        fontSize = 16.sp,
                        color = Color.Black,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                    )
                }
            }
        }
    }
}