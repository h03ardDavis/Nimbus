package com.example.nimbus

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.view.WindowCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.nimbus.ui.theme.NimbusTheme
import com.example.nimbus.ui.screen.SettingPage
import com.example.nimbus.ui.screen.MainPage
import com.example.nimbus.viewModel.DirectoryViewModel

class MainActivity : ComponentActivity() {
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        WindowCompat.setDecorFitsSystemWindows(window, false)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NimbusTheme() {
                val directoryViewModel = viewModel<DirectoryViewModel>()
                val context = LocalContext.current

                LaunchedEffect(Unit) {
                    directoryViewModel.loadSavedDirectoryFromDevice(context)
                }
                var openSettingPage by remember { mutableStateOf(false) }

                if (openSettingPage){
                    SettingPage(onBackClick = { openSettingPage = false })
                }else {
                    MainPage(onSettingClick = { openSettingPage = true })
                }
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Preview(showSystemUi = true)
@Composable
fun Test(){
    NimbusTheme() {
        var openSettingPage by remember { mutableStateOf(false) }
        if (openSettingPage){
            SettingPage(onBackClick = { openSettingPage = false })
        }else {
            MainPage(onSettingClick = { openSettingPage = true })
        }
    }
}
