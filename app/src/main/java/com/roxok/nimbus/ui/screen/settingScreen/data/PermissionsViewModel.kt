package com.roxok.nimbus.ui.screen.settingScreen.data

import android.Manifest
import android.content.Context
import android.os.Build
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.text.isNullOrBlank

import com.roxok.nimbus.data.dataStore

@HiltViewModel
class PermissionsViewModel @Inject constructor(): ViewModel() {
    private val statePathKey = stringPreferencesKey("user_preference")

    val visiblePermissionDialogQueue = mutableStateListOf<String>()

    fun dismissDialog (){
        if (visiblePermissionDialogQueue.isNotEmpty()) {
            visiblePermissionDialogQueue.removeAt(visiblePermissionDialogQueue.size - 1)
        }
    }

    fun onPermissionResult(
        permission: String,
        isGranted: Boolean
    ){
        if(!isGranted){
            visiblePermissionDialogQueue.add(0, permission)
        }
    }
    var externalAccessEnabled by mutableStateOf(false)
        private set

    val permissionsToRequest = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        arrayOf(Manifest.permission.READ_MEDIA_AUDIO)
    } else {
        arrayOf(
            Manifest.permission.READ_EXTERNAL_STORAGE,
            Manifest.permission.WRITE_EXTERNAL_STORAGE
        )
    }
    fun savePermissionState(context: Context, state: Boolean) {
        externalAccessEnabled = state

        viewModelScope.launch {
            context.dataStore.edit { preferences ->
                preferences[statePathKey] = state.toString()
            }
        }
    }
    fun loadSavedFolderPath(context: Context) {
        viewModelScope.launch {
            val preferences = context.dataStore.data.first()
            val state = preferences[statePathKey]

            if (!state.isNullOrBlank()  ) {
                externalAccessEnabled = state.toBoolean()
            }
        }
    }

}