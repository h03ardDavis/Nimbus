package com.example.nimbus

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class MainViewModel: ViewModel (){
    val visiblePermissionDialogQueue = mutableStateListOf<String>()

    @RequiresApi(Build.VERSION_CODES.VANILLA_ICE_CREAM)
    fun dismissDialog (){
        visiblePermissionDialogQueue.removeLast()
    }

    fun onPermissionResult(
        permission: String,
        isGranted: Boolean
    ){
        if(!isGranted){
            visiblePermissionDialogQueue.add(0, permission)
        }
    }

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