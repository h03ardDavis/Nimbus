package com.roxok.nimbus.ui.screen.trackScreen.presentation

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.roxok.nimbus.R
import com.roxok.nimbus.ui.component.TitleTopAppBar
import com.roxok.nimbus.ui.screen.trackScreen.components.SortFilterBar
import com.roxok.nimbus.ui.theme.NimbusTheme

@OptIn(ExperimentalFoundationApi::class)
@Preview
@Composable
fun TrackScreen() {
    NimbusTheme(darkTheme = true){
        val listState = rememberLazyListState()
        Scaffold(
            topBar = {
                TitleTopAppBar(
                    index = 0,
                    title = R.string.track_screen,
                    onSettingClick = { },
                )
            }
        ) { innerPadding ->
            LazyColumn (state = listState,
                modifier = Modifier.
                    fillMaxSize()
                    .padding(innerPadding)
                    .background(MaterialTheme.colorScheme.surface)) {
                //TODO add sort, filter and let it stay at the top
                item { SortFilterBar() }

            }

        }
    }
}
