package com.roxok.nimbus.navigation
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation3.runtime.NavKey
import com.kyant.backdrop.backdrops.LayerBackdrop
import com.kyant.backdrop.drawBackdrop
import com.kyant.backdrop.effects.blur
import com.kyant.backdrop.effects.lens
import com.kyant.backdrop.effects.vibrancy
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

        Box(modifier = modifier) {
            BottomAppBar(
                containerColor = Color.Transparent,
                modifier = Modifier
                    .clip(CircleShape)
                    .border(width = 1.5.dp, color = Color.White, CircleShape)
                    .background(Color.Black)
                    /*.drawBackdrop(
                        backdrop = backdrop,
                        shape = { CircleShape },
                        effects = {
                            vibrancy()
                            blur(4f.dp.toPx(), TileMode.Repeated)
                            lens(22f.dp.toPx(), 32f.dp.toPx())
                        },
                        onDrawSurface = { drawRect(color.copy(alpha = 0.5f)) }
                    )*/
                    .height(64f.dp)
            ) {
                TOP_LEVEL_DESTINATIONS.forEach { (topLevelDestination, data) ->
                    NavigationBarItem(
                        selected = topLevelDestination == selectedKey,
                        onClick = { onSelectedKey(topLevelDestination) },
                        icon = {
                            Icon(
                                painter = painterResource(id = data.icon),
                                modifier = Modifier.size(25.dp),
                                contentDescription = data.title
                            )
                        },
                        label = {
                            Text(
                                text = data.title,
                                fontSize = 12.sp

                            )
                        },
                        colors =  NavigationBarItemDefaults.colors(

                            selectedIconColor = MaterialTheme.colorScheme.primary,
                            unselectedIconColor = Color.White,

                            selectedTextColor = MaterialTheme.colorScheme.primary,
                            unselectedTextColor = Color.White,

                            indicatorColor = Color.Transparent
                        )
                    )
                }
            }
        }
    }
}


