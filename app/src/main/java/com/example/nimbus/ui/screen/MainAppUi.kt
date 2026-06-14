package com.example.nimbus.ui.screen

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.nimbus.R
import com.example.nimbus.ui.components.IconButtonComponent
import com.example.nimbus.ui.components.TabSelection
import com.example.nimbus.ui.components.TitleTopAppBar
import com.example.nimbus.ui.components.pages.TracksPage
import com.example.nimbus.ui.theme.NimbusTheme

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun MainPage(onSettingClick: () -> Unit) {
    NimbusTheme() {
        val tabs = listOf("Favourites","Playlist", "Tracks", "Albums", "Artists", "Folders")
        val pagerState = rememberPagerState(initialPage = 1, pageCount = {tabs.size})

        Scaffold(modifier = Modifier
            .windowInsetsPadding(WindowInsets.statusBars)
            .fillMaxSize(),
            containerColor = Color(0xFF4F5052),
            topBar = {
                Column(modifier = Modifier.background(MaterialTheme.colorScheme.primary)){
                    TitleTopAppBar(pagerState.currentPage,R.string.app_name, onSettingClick)
                    TabSelection(pagerState = pagerState, tabs = tabs,Modifier.fillMaxWidth())
                }
            }, floatingActionButton = {
                if (pagerState.currentPage == 1){
                    FloatingActionButton(onClick = {  }) {
                        Icon(
                            painter = painterResource(R.drawable.add),
                            contentDescription = "Add",
                            tint = MaterialTheme.colorScheme.onPrimary
                        )
                        /*IconButtonComponent(
                            onClick = { },
                            painter = painterResource(R.drawable.add),
                            contentDescription = "Add",
                            tint =  MaterialTheme.colorScheme.onPrimary,


                        )*/
                    }
                }
            }


        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .background(MaterialTheme.colorScheme.surface)
                    .padding(innerPadding)
                    .padding(start = 5.dp, end = 5.dp, bottom = 5.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(MaterialTheme.colorScheme.secondary)
            ){
                HorizontalPager(
                    state = pagerState,
                    modifier = Modifier
                        .fillMaxSize()
                    //.padding(innerPadding)
                ) { page ->
                    when (page) {
                        2 -> TracksPage()
                    }

                }
            }
        }
    }
}