package com.roxok.nimbus.ui

import android.Manifest
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.core.app.ActivityCompat
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.roxok.nimbus.ui.screen.trackScreen.data.MediaReader
import com.roxok.nimbus.ui.theme.NimbusTheme


class MainActivity : ComponentActivity() {
//TODO workout proper permission
    //TODO add navigation to setting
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
        enableEdgeToEdge()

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


