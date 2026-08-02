package com.roxok.nimbus.ui.component

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalFoundationApi::class,ExperimentalMaterial3Api::class)
@Composable
fun TitleTopAppBar(
    title: String,
    iconButton: @Composable () -> Unit = {},
    actionButton: @Composable () -> Unit = {},
    onBackClick: () -> Unit = {}
){
    TopAppBar(
        modifier = Modifier.height(80.dp),
        title = {

        },
        navigationIcon = {
            Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically, modifier = Modifier.padding(start = 7.dp)){
                iconButton()
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge
                )
            }
        },

        actions = {
            actionButton()
        }, colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    )
}