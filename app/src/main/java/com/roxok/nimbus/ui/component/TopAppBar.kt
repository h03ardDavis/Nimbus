package com.roxok.nimbus.ui.component

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.roxok.nimbus.R

@OptIn(ExperimentalFoundationApi::class,ExperimentalMaterial3Api::class)
@Composable
fun TitleTopAppBar(index: Int, title: String, onSettingClick: () -> Unit, iconButton: @Composable () -> Unit = {}, onBackClick: () -> Unit = {}){
    TopAppBar(
        title = {
            Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically){
                iconButton()
                Spacer(
                    modifier = Modifier.width(5.dp)
                )

                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge
                )
            }
        },
        modifier = Modifier.fillMaxWidth(),
        actions = {

            Spacer(Modifier.width(5.dp))
            IconButtonComponent(
                onClick = onSettingClick,
                painter = painterResource(R.drawable.more_vert),
                contentDescription = "Setting",
                tint = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier
                    .size(40.dp)
            )
        }, colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    )
}