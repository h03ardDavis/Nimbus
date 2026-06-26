package com.roxok.nimbus.ui.screen.libraryScreen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.roxok.nimbus.R
import com.roxok.nimbus.ui.component.TitleTopAppBar
import com.roxok.nimbus.ui.theme.NimbusTheme

@Preview
@Composable
fun LibraryScreen() {
    val listState = rememberLazyListState()

    NimbusTheme(darkTheme = true){
        Scaffold(
            topBar = {
                TitleTopAppBar(
                    index = 0,
                    title = R.string.library_screen,
                    onSettingClick = { },
                )
            }
        ) { innerPadding ->
            LazyColumn (
                state = listState,
                contentPadding = innerPadding,
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.surface)
                    .border(
                        width = 3.dp,
                        color = MaterialTheme.colorScheme.surface
                    )
            ) {

            }
        }
    }
}
