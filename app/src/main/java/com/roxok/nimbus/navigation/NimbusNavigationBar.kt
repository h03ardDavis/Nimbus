package com.roxok.nimbus.navigation
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.BottomAppBarDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.navigation3.runtime.NavKey
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.roxok.nimbus.ui.theme.NimbusTheme

@Composable
fun NimbusNavigationBar(
    selectedKey: NavKey,
    onSelectedKey: (NavKey) -> Unit,
    modifier: Modifier = Modifier,
) {
    NimbusTheme(true){
        BottomAppBar(
            modifier = modifier,
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.onSurface,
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