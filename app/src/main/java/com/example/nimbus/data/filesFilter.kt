package com.example.nimbus.data

import android.content.Context
import android.net.Uri
import androidx.documentfile.provider.DocumentFile

fun listFolderFiles(context: Context, directoryUri: Uri?): List<DocumentFile> {
    if (directoryUri == null || directoryUri.toString().isEmpty()) return emptyList()

    return try {
        val documentFile = DocumentFile.fromTreeUri(context, directoryUri)
        if (documentFile == null || !documentFile.canRead()) return emptyList()

        documentFile.listFiles().filter { file ->
            val mimeType = file.type
            val name = file.name?.lowercase().orEmpty()

            file.isFile && (
                    (mimeType != null && mimeType.startsWith("audio/")) ||
                            name.endsWith(".mp3") ||
                            name.endsWith(".m4a") ||
                            name.endsWith(".wav") ||
                            name.endsWith(".flac") ||
                            name.endsWith(".ogg") ||
                            name.endsWith(".aac")
                    )
        }
    } catch (e: Exception) {
        e.printStackTrace()
        emptyList()
    }
}
