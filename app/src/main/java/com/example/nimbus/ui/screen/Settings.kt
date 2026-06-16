package com.example.nimbus.ui.screen

import android.content.Context
import android.content.Intent
import android.media.browse.MediaBrowser
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.media3.common.MediaItem
import com.example.nimbus.R
import com.example.nimbus.ui.components.IconButtonComponent
import com.example.nimbus.ui.theme.NimbusTheme
import com.example.nimbus.viewModel.DirectoryViewModel

@OptIn(ExperimentalFoundationApi::class,ExperimentalMaterial3Api::class)
@Composable
fun SettingPage(onBackClick: () -> Unit) {
    val viewModel = viewModel<DirectoryViewModel>()
    val listState = rememberLazyListState()
    val context = LocalContext.current

    val directoryPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocumentTree()
    ) {uri: Uri? ->
        if (uri != null) {
            // Take persistent permission so you can access the directory even after app restarts
            val takeFlags: Int = Intent.FLAG_GRANT_READ_URI_PERMISSION or
                    Intent.FLAG_GRANT_WRITE_URI_PERMISSION

            context.contentResolver.takePersistableUriPermission(uri, takeFlags)

            viewModel.saveFolderPathUri(context,uri.toString())
            // Save the URI string to DataStore / SharedPreferences for future use
            val selectedDirectoryUriString = uri.toString()
            println("Selected Directory: $selectedDirectoryUriString")
        }
    }


    NimbusTheme() {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(color = MaterialTheme.colorScheme.surface)
        ) {
            var checked = viewModel.isFolderAccessEnabled
            LazyColumn(
                state = listState,
                modifier = Modifier.fillMaxWidth()
            ) {
                item {
                    TopAppBar(
                        modifier = Modifier/*.offset { IntOffset(-10.dp.roundToPx(), 0.dp.roundToPx()) }
                    Allows offset to be shifted to the left*/,
                        title = {
                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                IconButtonComponent(
                                    onClick = onBackClick,
                                    painter = painterResource(R.drawable.back),
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onSurface
                                )

                                Spacer(
                                    modifier = Modifier.width(5.dp)
                                )
                                Text(text = "Settings", color = MaterialTheme.colorScheme.onSurface)
                            }
                        }, colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = MaterialTheme.colorScheme.surface
                        )
                    )
                }
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 10.dp, end = 10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Allow Folder Access",
                            fontSize = 20.sp,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Switch(
                            checked = checked,
                            onCheckedChange = {
                                checked = it
                                if (checked) {
                                    directoryPickerLauncher.launch(null)
                                }else{
                                    viewModel.disableFolderAccess(context)
                                }
                            },
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = MaterialTheme.colorScheme.primary,
                                checkedTrackColor = MaterialTheme.colorScheme.primaryContainer,
                                uncheckedThumbColor = MaterialTheme.colorScheme.secondary,
                                uncheckedTrackColor = MaterialTheme.colorScheme.secondaryContainer,
                            )
                        )

                    }
                }
            }
        }
    }
}

@Preview
@Composable
fun SettingsPreview() {
    SettingPage {  }
}