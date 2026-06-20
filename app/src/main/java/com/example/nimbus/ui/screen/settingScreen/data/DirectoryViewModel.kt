package com.example.nimbus.ui.screen.settingScreen.data

import android.app.Application
import android.content.Context
import android.net.Uri
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.core.net.toUri
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import androidx.documentfile.provider.DocumentFile
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.nimbus.data.TrackMetaData
import com.example.nimbus.data.getMetadata
import com.example.nimbus.data.listFolderFiles
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

private val Context.dataStore by preferencesDataStore(name = "nimbus_settings")

class DirectoryViewModel(application: Application) : AndroidViewModel(application) {

    private val folderPathKey = stringPreferencesKey("selected_folder_uri")

    var folderAccessEnabled by mutableStateOf(false)
        private set

    var folderUriString by mutableStateOf<String?>("")
        private set

    private val _directoryUri = MutableStateFlow<Uri?>(null)

    // Reactive cache for metadata
    val metadataCache = mutableStateMapOf<Uri, TrackMetaData>()

    fun loadMetadata(uri: Uri) {
        if (metadataCache.containsKey(uri)) return
        
        viewModelScope.launch {
            val meta = getMetadata(context, uri)
            metadataCache[uri] = meta
        }
    }

    fun saveFolderPathUri(context: Context, uriString: String) {
        folderUriString = uriString
        folderAccessEnabled = true
        _directoryUri.value = uriString.toUri()
        metadataCache.clear() // Clear cache when folder changes

        viewModelScope.launch {
            context.dataStore.edit { preferences ->
                preferences[folderPathKey] = uriString
            }
        }
    }

    fun loadSavedFolderPath(context: Context) {
        viewModelScope.launch {
            val preferences = context.dataStore.data.first()
            val savedUri = preferences[folderPathKey]

            if (!savedUri.isNullOrBlank()) {
                folderUriString = savedUri
                folderAccessEnabled = true
                _directoryUri.value = savedUri.toUri()
            }
        }
    }

    fun disableFolderAccess(context: Context) {
        folderAccessEnabled = false
        folderUriString = null
        _directoryUri.value = null
        metadataCache.clear()

        viewModelScope.launch {
            context.dataStore.edit { preferences ->
                preferences.remove(folderPathKey)
            }
        }
    }

    private val context = application.applicationContext

    @OptIn(ExperimentalCoroutinesApi::class)
    val filesList: StateFlow<List<DocumentFile>> = _directoryUri
        .flatMapLatest { uri ->
            flow {
                if (uri == null) {
                    emit(emptyList())
                } else {
                    val rawFiles = withContext(Dispatchers.IO) { listFolderFiles(context, uri) }
                    emit(rawFiles)
                }
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun setDirectory(uri: Uri) {
        _directoryUri.value = uri
    }
}
