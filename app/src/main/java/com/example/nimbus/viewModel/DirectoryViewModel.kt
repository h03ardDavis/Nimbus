package com.example.nimbus.viewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class DirectoryViewModel: ViewModel() {
    var isFolderAccessEnabled by mutableStateOf(false)
        private set

    var selectedFolderUriString by mutableStateOf<String?>(null)
        private set

    fun saveFolderUri(uriString: String) {
        selectedFolderUriString = uriString
        isFolderAccessEnabled = true
        // TODO: Persist this string to DataStore / SharedPreferences here
        // so it loads back up when the app restarts!
    }
    fun disableFolderAccess() {
        isFolderAccessEnabled = false
        selectedFolderUriString = null
    }
}