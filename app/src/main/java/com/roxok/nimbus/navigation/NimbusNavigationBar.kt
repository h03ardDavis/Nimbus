package com.roxok.nimbus.navigation
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.navigation3.runtime.NavKey
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun NimbusNavigationBar(
    selectedKey: NavKey,
    onSelectedKey: (NavKey) -> Unit,
    modifier: Modifier = Modifier,
) {
    BottomAppBar(
        modifier = modifier,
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