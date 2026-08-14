package com.roxok.nimbus.ui

import android.Manifest
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.platform.LocalContext
import androidx.core.app.ActivityCompat
import androidx.core.view.WindowCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import com.roxok.nimbus.ui.screen.playerScreen.data.AudioPlayerEvent
import com.roxok.nimbus.ui.screen.playerScreen.data.PlayerViewModel
import com.roxok.nimbus.ui.screen.settingScreen.data.PermissionsViewModel
import com.roxok.nimbus.ui.theme.NimbusTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
//TODO workout proper permission
    /*private val mediaReader by lazy {
        MediaReader(applicationContext)
    }
    private val viewModel by viewModels<MediaViewModel>(
        factoryProducer = {
            object : ViewModelProvider.Factory {
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return MediaViewModel(mediaReader) as T
                }
            }
        }
    )*/

    override fun onCreate(savedInstanceState: Bundle?) {
        WindowCompat.enableEdgeToEdge(window)
        super.onCreate(savedInstanceState)

        val playerViewModel by viewModels<PlayerViewModel>()
        val state = playerViewModel.state
        val permissions = if(Build.VERSION.SDK_INT >= 33) {
            arrayOf(
                Manifest.permission.READ_MEDIA_AUDIO,
                Manifest.permission.READ_MEDIA_VIDEO,
                Manifest.permission.READ_MEDIA_IMAGES,
            )
        } else {
            arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE)
        }

        ActivityCompat.requestPermissions(
            this,
            permissions,
            0
        )

        setContent {
            NimbusTheme() {
                val permissionsViewModel = viewModel<PermissionsViewModel>()
                val context = LocalContext.current

                LaunchedEffect(Unit) {
                    permissionsViewModel.loadSavedFolderPath(context)
                    if (state.audios.isEmpty()) {
                        playerViewModel.onEvent(event = AudioPlayerEvent.LoadMedias)
                    }
                }
                NimbusApp()
            }
        }
    }
}
/*
@Preview
@Composable
fun Preview(){
    NimbusTheme() {
        NimbusApp()
    }
}*/


