package com.roxok.nimbus.ui.screen.trackScreen.presentation

import android.app.Application
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.roxok.nimbus.data.AudioPlayerEvent
import com.roxok.nimbus.ui.screen.trackScreen.components.SortFilterButton
import com.roxok.nimbus.ui.screen.trackScreen.components.TrackEntries
import com.roxok.nimbus.ui.screen.trackScreen.data.MainTrackViewModel
import com.roxok.nimbus.ui.theme.NimbusTheme
import kotlinx.coroutines.launch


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
    var sortState by remember {mutableStateOf(viewModel.sortState)}
    var filterState by remember {mutableStateOf(viewModel.filterState)}
    val listState = rememberLazyListState()
    //val isLoading by viewModel.isLoading.collectAsStateWithLifecycle()//skeleton screen
    val state = viewModel.state
    val scope = rememberCoroutineScope()



    NimbusTheme(darkTheme = true){
        LazyColumn (
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.surface)
                .border(
                    width = 3.dp,
                    color = MaterialTheme.colorScheme.surface
                )
        ) {
            stickyHeader {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MaterialTheme.colorScheme.surface)
                        .padding(start = 10.dp, top = 3.dp, bottom = 1.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    SortFilterButton(
                        text = "Sort",
                        isSelected = sortState,
                        onClick = { sortState = !sortState },
                        modifier = Modifier.size(width = 56.dp, height = 32.dp),

                    )
                    Spacer(modifier = Modifier.width(5.dp))
                    SortFilterButton(
                        text = "Filter",
                        isSelected = filterState,
                        onClick = { filterState = !filterState},
                        modifier = Modifier.size(width = 56.dp, height = 32.dp),

                        )
                }
            }
           /* itemsIndexed(viewModel.files) { index, file ->
                TrackEntries(
                    id = index,
                    audioFile = file,
                    onClick = {},
                    popMenu = { /*TODO*/ },
                    modifier = Modifier
                        .fillMaxWidth().height(60.dp)
                )
            }*/

            items(viewModel.state.audios){ file ->
                TrackEntries(
                    audioFile = file,
                    selected = file.id == state.selectedAudio.id,
                    onClick = {
                        scope.launch {
                            viewModel.onEvent(event = AudioPlayerEvent.Stop)
                            viewModel.onEvent(event = AudioPlayerEvent.InitAudio(
                                audio = it,
                                context = context,
                                onAudioInitialized =  {
                                    viewModel.onEvent(event = AudioPlayerEvent.Play)
                                }
                            ))
                        }
                    },
                    popMenu = {},
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp)

                )

            }

            item {
                Spacer(modifier = Modifier.height(130.dp))
            }
        }
    }
}
