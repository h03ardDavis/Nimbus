package com.roxok.nimbus

import android.Manifest
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.app.ActivityCompat
import androidx.core.view.WindowCompat
import com.roxok.nimbus.navigation.NavigationRoot
import com.roxok.nimbus.ui.theme.NimbusTheme
import dagger.hilt.android.AndroidEntryPoint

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
        super.onCreate(savedInstanceState)
        WindowCompat.enableEdgeToEdge(window)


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
                /*val permissionsViewModel = viewModel<PermissionsViewModel>()
                val context = LocalContext.current

                LaunchedEffect(Unit) {
                    permissionsViewModel.loadSavedFolderPath(context)
                }*/
                NavigationRoot()
            }
        }
    }
}