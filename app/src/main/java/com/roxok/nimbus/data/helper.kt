package com.roxok.nimbus.data

import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import androidx.activity.compose.ManagedActivityResultLauncher
import androidx.annotation.StringRes
import androidx.core.content.ContextCompat
import android.provider.Settings
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

fun setupPermission(
    context: Context,
    permissions: Array<String>,
    launcher: ManagedActivityResultLauncher<Array<String>, Map<String, Boolean>>,
    onPermissionsGranted : (() -> Unit)? = null
) {
    if(permissions.all{ permission ->
            ContextCompat.checkSelfPermission(
                context,
                permission
            ) == PackageManager.PERMISSION_GRANTED
        }){
        onPermissionsGranted?.invoke()
    }else{
        launcher.launch(permissions)
    }

}

fun showPermissionRationalDialog(
    context: Context,
    dialogText: String,
    errorText: String,
    @StringRes okButtonResTextId: Int,
    @StringRes cancelButtonTextResId: Int,
    packageName: String
) {
    AlertDialog.Builder(context).setMessage(dialogText)
        .setPositiveButton(okButtonResTextId) { _,_ ->
            try{
                val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS)
                val uri = Uri.fromParts("package", packageName, null)
                intent.data = uri
                context.startActivity(intent)
            }catch (exp: Exception){
                AlertDialog.Builder(context).setMessage(errorText)
            }
        }.setNeutralButton(cancelButtonTextResId) { dialog, _ ->
            dialog.dismiss()
        }.show()

}
fun AudioFile.isNotEmpty(): Boolean {
    return this != AudioFile.emptyMetadata()
}

@Composable
fun screenHeight(): Dp {
    return LocalContext.current.resources.displayMetrics.heightPixels.dp /
            LocalDensity.current.density
}