package com.roxok.nimbus.navigation
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.BottomAppBarDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.navigation3.runtime.NavKey
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.kyant.backdrop.backdrops.LayerBackdrop
import com.kyant.backdrop.backdrops.rememberBackdrop
import com.kyant.backdrop.backdrops.rememberLayerBackdrop
import com.kyant.backdrop.drawBackdrop
import com.kyant.backdrop.effects.blur
import com.kyant.backdrop.effects.lens
import com.kyant.backdrop.effects.vibrancy
import com.roxok.nimbus.R
import com.roxok.nimbus.ui.theme.NimbusTheme

@Composable
fun NimbusNavigationBar(
    selectedKey: NavKey,
    onSelectedKey: (NavKey) -> Unit,
    backdrop : LayerBackdrop,
    modifier: Modifier = Modifier,
) {
    NimbusTheme(true){
        val color = MaterialTheme.colorScheme.surface
        Box(
            modifier = modifier
                .safeContentPadding()
                .drawBackdrop(
                    backdrop = backdrop,
                    shape = { CircleShape },
                    effects = {
                        vibrancy()
                        blur(4f.dp.toPx(), TileMode.Repeated)
                        lens(22f.dp.toPx(), 32f.dp.toPx())
                    },
                    onDrawSurface = { drawRect(color.copy(alpha = 0.5f)) }
                )
                .height(64f.dp)
                .fillMaxWidth()
        ) {
            BottomAppBar(
                containerColor = Color.Transparent,
            ) {
                TOP_LEVEL_DESTINATIONS.forEach { (topLevelDestination, data) ->
                    NavigationBarItem(
                        selected = topLevelDestination == selectedKey,
                        onClick = { onSelectedKey(topLevelDestination) },
                        icon = {
                            Icon(
                                painter = androidx.compose.ui.res.painterResource(id = data.icon),
                                contentDescription = data.title
                            )
                        },
                        label = {
                            Text(text = data.title)
                        }
                    )
                }
            }
        }
    }
}

@Preview
@Composable
fun NavPreview() {
    NimbusTheme(darkTheme = true) {
        val backgroundColor = Color.White
        val backdrop = rememberLayerBackdrop {
            drawRect(backgroundColor)
            drawContent()
        }

        BottomAppBar(
            modifier = Modifier
                .drawBackdrop(
                    backdrop = backdrop,
                    shape = { CircleShape },
                    effects = {
                        vibrancy()
                        blur(4f.dp.toPx())
                        lens(16f.dp.toPx(), 32f.dp.toPx())
                    },
                    onDrawSurface = { drawRect(Color.White.copy(alpha = 0.5f)) }
                )
                .height(64f.dp)
                .fillMaxWidth()
        ) {
            NavigationBarItem(
                selected = true,
                onClick = { },
                icon = {
                    Icon(
                        painter = androidx.compose.ui.res.painterResource(id = R.drawable.music_library),
                        contentDescription = null
                    )
                },
                label = {
                    Text(text = "Library")
                }
            )
            NavigationBarItem(
                selected = true,
                onClick = { },
                icon = {
                    Icon(
                        painter = androidx.compose.ui.res.painterResource(id = R.drawable.back),
                        contentDescription = null
                    )
                },
                label = {
                    Text(text = "Folders")
                }
            )
            NavigationBarItem(
                selected = true,
                onClick = { },
                icon = {
                    Icon(
                        painter = androidx.compose.ui.res.painterResource(id = R.drawable.track_icon),
                        contentDescription = null
                    )
                },
                label = {
                    Text(text = "Folders")
                }
            )

        }
    }

}