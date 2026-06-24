package com.roxok.nimbus.ui.screen.settingScreen.presentation

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings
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
import androidx.core.app.ActivityCompat.shouldShowRequestPermissionRationale
import androidx.lifecycle.viewmodel.compose.viewModel
import com.roxok.nimbus.R
import com.roxok.nimbus.ui.component.IconButtonComponent
import com.roxok.nimbus.ui.screen.settingScreen.data.ExternalPermissionTextProvider
import com.roxok.nimbus.ui.screen.settingScreen.data.PermissionDialog
import com.roxok.nimbus.ui.screen.settingScreen.data.PermissionsViewModel
import com.roxok.nimbus.ui.theme.NimbusTheme

@OptIn(ExperimentalFoundationApi::class,ExperimentalMaterial3Api::class)
@Composable
fun SettingPage(onBackClick: () -> Unit) {
    //val viewModel = viewModel<DirectoryViewModel>()
    val listState = rememberLazyListState()
    val context = LocalContext.current

    val permissionsViewModel = viewModel<PermissionsViewModel>()
    val dialogQueue = permissionsViewModel.visiblePermissionDialogQueue

    val multiplePermissionResultLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions(),
        onResult = { perms ->
            perms.keys.forEach { permission ->
                permissionsViewModel.onPermissionResult(
                    permission = permission,
                    isGranted = perms[permission] == true
                )
            }

        }
    )

    NimbusTheme() {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(color = MaterialTheme.colorScheme.surface)
        ) {
            var checked = permissionsViewModel.externalAccessEnabled

            //var checked = viewModel.folderAccessEnabled
            LazyColumn(
                state = listState,
                modifier = Modifier.fillMaxWidth()
            ) {
                item {
                    TopAppBar(
                        modifier = Modifier,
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
                                permissionsViewModel.savePermissionState(context, checked)
                                if (checked) {
                                    val permissionsToRequest = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                                        arrayOf(Manifest.permission.READ_MEDIA_AUDIO)
                                    } else {
                                        arrayOf(
                                            Manifest.permission.READ_EXTERNAL_STORAGE,
                                            Manifest.permission.WRITE_EXTERNAL_STORAGE
                                        )
                                    }
                                    multiplePermissionResultLauncher.launch(permissionsToRequest)
                                   // folderPickerLauncher.launch(null)
                                }else{
                                   // viewModel.disableFolderAccess(context)
                                }
                            },
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = MaterialTheme.colorScheme.primary,
                                checkedTrackColor = MaterialTheme.colorScheme.primaryContainer,
                                uncheckedThumbColor = MaterialTheme.colorScheme.secondary,
                                uncheckedTrackColor = MaterialTheme.colorScheme.secondaryContainer,
                            )
                        )
                        dialogQueue
                            .reversed()
                            .forEach { permission ->
                                PermissionDialog(
                                    permissionTextProvider = when (permission) {
                                        Manifest.permission.WRITE_EXTERNAL_STORAGE -> {
                                            ExternalPermissionTextProvider()
                                        }
                                        Manifest.permission.READ_EXTERNAL_STORAGE -> {
                                            ExternalPermissionTextProvider()
                                        }
                                        Manifest.permission.READ_MEDIA_AUDIO -> {
                                            ExternalPermissionTextProvider()
                                        }

                                        else -> return@forEach
                                    },
                                    isPermanentlyDeclined = !shouldShowRequestPermissionRationale(context as Activity, permission),
                                    onDismiss = permissionsViewModel::dismissDialog,
                                    onOkClick = {
                                        permissionsViewModel.dismissDialog()
                                        multiplePermissionResultLauncher.launch(
                                            arrayOf(permission)
                                        )
                                    },
                                    onGoToAppSettingsClick = {
                                        (context as? Activity)?.openAppSetting()
                                    }
                                )
                            }

                    }
                }
            }
        }
    }
}

fun Activity.openAppSetting() {
    Intent(
        Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
        Uri.fromParts("package", packageName, null)
    ).also(::startActivity)
}

@Preview
@Composable
fun SettingsPreview() {
    SettingPage {  }
}