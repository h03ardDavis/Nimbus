package com.roxok.nimbus.ui.screen.trackScreen.presentation

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.minus
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import android.app.Application
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.roxok.nimbus.R
import com.roxok.nimbus.media.MediaListItem
import com.roxok.nimbus.media.MediaReader
import com.roxok.nimbus.ui.component.TitleTopAppBar
import com.roxok.nimbus.ui.screen.trackScreen.components.SortFilterButton
import com.roxok.nimbus.ui.screen.trackScreen.components.TrackEntries
import com.roxok.nimbus.ui.screen.trackScreen.data.MainTrackViewModel
import com.roxok.nimbus.ui.theme.NimbusTheme

@OptIn(ExperimentalFoundationApi::class)
@Preview
@Composable
fun TrackScreen() {
    val context = LocalContext.current
    val viewModel = viewModel<MainTrackViewModel>(
        factory = object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return MainTrackViewModel(context.applicationContext as Application) as T
            }
        }
    )
    var filterState = viewModel.filterState
    var sortState = viewModel.sortState
    val trackViewModel = viewModel
    val listState = rememberLazyListState()


    NimbusTheme(darkTheme = true){
        LazyColumn (
            state = listState,
            modifier = Modifier.
                fillMaxSize()
                .background(MaterialTheme.colorScheme.surface)
                .border(
                    width = 3.dp,
                    color = MaterialTheme.colorScheme.surface
                )
        ) {
            item {
                Row(
                modifier = Modifier
                    .padding(5.dp),
                verticalAlignment = Alignment.CenterVertically
                ) {
                    SortFilterButton(
                        text = "Sort",
                        onClick = {/*TODO*/},
                        state = sortState,
                        modifier = Modifier.size(width = 60.dp, height = 30.dp),
                    )
                    Spacer(modifier = Modifier.width(5.dp))
                    SortFilterButton(
                        text = "Filter",
                        onClick = {/*TODO*/},
                        state = filterState,
                        modifier = Modifier.size(width = 60.dp, height = 30.dp),
                    )
                }
            }
            items(trackViewModel.files) {
                TrackEntries(
                    popMenu = { /*TODO*/ },
                    audioFile = it,
                    modifier = Modifier
                        .fillMaxWidth()
                )
            }
        }
    }
}
