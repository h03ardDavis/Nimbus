package com.roxok.nimbus.ui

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
import com.roxok.nimbus.ui.theme.NimbusTheme
import com.roxok.nimbus.ui.screen.settingScreen.presentation.SettingPage
import com.roxok.nimbus.ui.screen.settingScreen.data.DirectoryViewModel
import com.roxok.nimbus.ui.screen.settingScreen.data.PermissionsViewModel


class MainActivity : ComponentActivity() {
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        WindowCompat.setDecorFitsSystemWindows(window, false)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NimbusTheme() {
                val permissionsViewModel = viewModel<PermissionsViewModel>()
                val context = LocalContext.current

                LaunchedEffect(Unit) {
                    permissionsViewModel.loadSavedFolderPath(context)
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
