package com.example.nimbus.viewModel

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
private val Context.dataStore by preferencesDataStore(name = "nimbus_settings")

class DirectoryViewModel : ViewModel() {

    // Unique device key identifier for our folder path string
    private val FOLDER_URI_KEY = stringPreferencesKey("selected_folder_uri")

    var isFolderAccessEnabled by mutableStateOf(false)
        private set

    var selectedFolderUriString by mutableStateOf<String?>("")
        private set

    /**
     * Call this inside your MainActivity onCreate (or via an init block passing context)
     * to load the saved path from the device's disk right when the app turns on!
     */
    fun loadSavedDirectoryFromDevice(context: Context) {
        viewModelScope.launch {
            val preferences = context.dataStore.data.first()
            val savedUri = preferences[FOLDER_URI_KEY]

            if (!savedUri.isNullOrBlank()) {
                selectedFolderUriString = savedUri
                isFolderAccessEnabled = true
            }
        }
    }

    /**
     * Saves the folder string to runtime memory AND permanently flushes it
     * onto the device storage disk.
     */
    fun saveFolderUri(context: Context, uriString: String) {
        selectedFolderUriString = uriString
        isFolderAccessEnabled = true

        // COMMUNICATE WITH DEVICE: Spin up a background routine to save the string permanently
        viewModelScope.launch {
            context.dataStore.edit { preferences ->
                preferences[FOLDER_URI_KEY] = uriString
            }
        }
    }

    /**
     * Wipes out the directory tracking memory and clears it from the device storage.
     */
    fun disableFolderAccess(context: Context) {
        isFolderAccessEnabled = false
        selectedFolderUriString = null

        viewModelScope.launch {
            context.dataStore.edit { preferences ->
                preferences.remove(FOLDER_URI_KEY)
            }
        }
    }
}