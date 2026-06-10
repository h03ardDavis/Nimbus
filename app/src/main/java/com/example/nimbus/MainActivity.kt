package com.example.nimbus

import android.Manifest
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.net.Uri
import androidx.compose.ui.platform.LocalContext
import android.webkit.PermissionRequest
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.nimbus.ui.theme.NimbusTheme
import com.kyant.backdrop.backdrops.rememberLayerBackdrop
import kotlinx.coroutines.launch
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.documentfile.provider.DocumentFile
import androidx.compose.runtime.remember
import androidx.compose.ui.unit.IntOffset

class MainActivity : ComponentActivity() {
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        WindowCompat.setDecorFitsSystemWindows(window, false)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NimbusTheme(

            ) {
                var openSettingPage by remember { mutableStateOf(false) }

                if (openSettingPage){
                    SettingPage(onBackClick = { openSettingPage = false })
                }else {
                    MainPage(onSettingClick = { openSettingPage = true })
                }
            }
        }
    }
}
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
                    TitleTopAppBar(pagerState.currentPage, onSettingClick)
                    TabSelection(pagerState = pagerState, tabs = tabs)
                }
            }, floatingActionButton = {
                if (pagerState.currentPage == 1){
                    FloatingActionButton(onClick = {  }) {
                    IconButton(
                        onClick = {},
                        modifier = Modifier
                        /*.drawBackdrop(
                            backdrop = backdrop,
                            shape = { CircleShape },
                            effects = {
                                blur(4f.dp.toPx())
                                lens(16f.dp.toPx(), 1f.dp.toPx())
                            }
                        )*/
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.add),
                            contentDescription = "Add",
                            tint = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                    }
                }
            }


        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .background(MaterialTheme.colorScheme.primary)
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
@OptIn(ExperimentalFoundationApi::class,ExperimentalMaterial3Api::class)
@Composable
fun TitleTopAppBar(index: Int, onSettingClick: () -> Unit){
    val backgroundColor = Color.White
    val backdrop = rememberLayerBackdrop(){
        drawRect(backgroundColor)
        drawContent()
    }
    TopAppBar(
        title = {
            Text(
                text = "Nimbus",
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 1.sp
            )
        },
        actions = {

            Spacer(Modifier.width(5.dp))
            IconButton(
                onClick = onSettingClick,
                modifier = Modifier
                    .size(40.dp)
                    /*.drawBackdrop(
                        backdrop = backdrop,
                        shape = { CircleShape },
                        effects = {
                            blur(4f.dp.toPx())
                            lens(16f.dp.toPx(), 32f.dp.toPx())
                        }
                    )*/
            ) {
                Icon(
                    painter = painterResource(R.drawable.more_vert),
                    contentDescription = "Settings",
                    tint = MaterialTheme.colorScheme.onPrimary
                )
            }
        }, colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primary
        )
    )
}
@OptIn(ExperimentalFoundationApi::class,ExperimentalMaterial3Api::class)
@Composable
fun SettingPage(onBackClick: () -> Unit) {
    val viewModel = viewModel<MainViewModel>()
    val dialogQueue = viewModel.visiblePermissionDialogQueue
    val listState = rememberLazyListState()
    val context = LocalContext.current
    val permissionResultLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions(),
        onResult = { perms ->
            perms.keys.forEach { permission ->
                viewModel.onPermissionResult(
                    permission = permission,
                    isGranted = perms[permission] == true
                )
            }
        }
    )
    val directoryPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocumentTree()
    ) {uri: Uri? ->
        if (uri != null) {
            // Take persistent permission so you can access the directory even after app restarts
            val takeFlags: Int = Intent.FLAG_GRANT_READ_URI_PERMISSION or
                    Intent.FLAG_GRANT_WRITE_URI_PERMISSION

            context.contentResolver.takePersistableUriPermission(uri, takeFlags)

            viewModel.saveFolderUri(uri.toString())
            // Save the URI string to DataStore / SharedPreferences for future use
            val selectedDirectoryUriString = uri.toString()
            println("Selected Directory: $selectedDirectoryUriString")
        }
    }



    Box(modifier = Modifier
        .fillMaxSize()
        .background(color = MaterialTheme.colorScheme.primary)) {
        var checked by remember {mutableStateOf(false)}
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
                            IconButton(
                                onClick = onBackClick
                            ) {
                                Icon(
                                    painter = painterResource(R.drawable.back),
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onPrimary,
                                )
                            }
                            Spacer( modifier = Modifier.width(5.dp)
                            )
                            Text(text = "Settings", color = MaterialTheme.colorScheme.onPrimary)
                        }
                    },colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primary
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
                    Text(text = "Allow Folder Access", fontSize = 20.sp, color = MaterialTheme.colorScheme.onPrimary)
                    Switch(
                        checked = checked,
                        onCheckedChange = {
                            checked = it
                            if (checked) {
                                directoryPickerLauncher.launch(null)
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
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun TabSelection(pagerState: PagerState, tabs: List<String>) {
    val coroutineScope = rememberCoroutineScope()
    val listState = rememberLazyListState()

    LaunchedEffect(pagerState.currentPage) {
        listState.animateScrollToItem(pagerState.currentPage)
    }
    Box(modifier = Modifier.fillMaxWidth(),contentAlignment = Alignment.Center){
        LazyRow(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.primary),
            state = listState,
            contentPadding = PaddingValues(horizontal = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(24.dp),
        ) {
            itemsIndexed(tabs) { index, title ->
                val isSelected = pagerState.currentPage == index

                val scale by animateFloatAsState(
                    targetValue = if (isSelected) 1.25f else 1.0f,
                    label = "color"
                )
                val textColor by animateColorAsState(
                    targetValue = if (isSelected) MaterialTheme.colorScheme.onPrimary else Color(
                        0xFF888888
                    ),
                    label = "color"
                )

                Text(
                    text = title,
                    color = textColor,
                    fontSize = 16.sp,
                    fontWeight = if (isSelected) FontWeight.Medium else FontWeight.Normal,
                    modifier = Modifier
                        .scale(scale)
                        .padding(vertical = 4.dp)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null
                        ) {
                            coroutineScope.launch {
                                pagerState.animateScrollToPage(index)
                            }
                        }
                )
            }
        }
    }
}
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun TracksPage() {
    val viewModel = viewModel<MainViewModel>()
    val context = LocalContext.current

    //1. Convert your saved string back into a real Android Uri object safely
    val uriString = viewModel.selectedFolderUriString
    val directoryUri = remember(uriString) {
        if(!uriString.isNullOrBlank()) Uri.parse(uriString) else null
    }

    //2.Read the directory entries using DocumentFile API
    val filesList = remember(directoryUri) {
        if (directoryUri != null) {
            val documentFile = DocumentFile.fromTreeUri(context,directoryUri)
            //List all files inside the folder, or an empty array if none found
            documentFile?.listFiles()?.filter { file ->
                val mimeType = file.type
                val name = file.name?.lowercase() ?: ""

                file.isFile && (
                        (mimeType != null && mimeType.startsWith("audio")) ||
                        name.endsWith("mp3") ||
                        name.endsWith("m4a") ||
                        name.endsWith("m4a") ||
                        name.endsWith("wav") ||
                        name.endsWith("flac") ||
                        name.endsWith("ogg") ||
                        name.endsWith("acc")

                        )
            } ?: emptyList()
        }else {
            emptyList()
        }
    }
    //3. Render the file names cleanly using a scrollable LazyColumn
    if (filesList.isEmpty()) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ){
            Text(
                text = if (directoryUri == null) "No folder selected. Please check Setting" else "No files found in folder.",
                color = Color.Gray
            )
        }
    }else {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement =  Arrangement.spacedBy(8.dp)
        ) {
            items(filesList) {file ->
                file.name?.let {fileName ->
                    Text(
                        text = fileName,
                        fontSize = 16.sp,
                        color = Color.Black,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                    )
                }
            }
        }
    }
}
@RequiresApi(Build.VERSION_CODES.O)
@Preview(showSystemUi = true)
@Composable
fun Test(){
    NimbusTheme(
    ) {
        var openSettingPage by remember { mutableStateOf(false) }
        if (openSettingPage){
            SettingPage(onBackClick = { openSettingPage = false })
        }else {
            MainPage(onSettingClick = { openSettingPage = true })
        }
    }
}
