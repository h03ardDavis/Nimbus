package com.roxok.nimbus.ui.screen.trackScreen.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.roxok.nimbus.ui.screen.trackScreen.data.MainTrackViewModel
import com.roxok.nimbus.ui.theme.NimbusTheme

@Preview
@Composable
fun SortFilterBar () {
    val viewModel = viewModel<MainTrackViewModel>()
    var filterState = viewModel.filterState
    var sortState = viewModel.sortState


    NimbusTheme(true){
        Row(
            modifier = Modifier
                .padding(5.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedButton(
                onClick = {/*TODO*/},
                enabled = sortState,
                modifier = Modifier.size(width = 60.dp, height = 30.dp),
                contentPadding = PaddingValues(horizontal = 0.dp),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor =  MaterialTheme.colorScheme.primary,
                    containerColor = MaterialTheme.colorScheme.primary ,
                    disabledContentColor = Color.LightGray
                ) ,
                border = BorderStroke(
                    width = 1.dp,
                    color = if (sortState) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceContainerLow
                )
            ) {
                Text(
                    text = "Sort",
                    textAlign = TextAlign.Center,
                    overflow = TextOverflow.Visible,
                    color = if (sortState) Color.Black else Color.White
                )
            }
            Spacer(modifier = Modifier.width(5.dp))
            OutlinedButton(
                onClick = {/*TODO*/},
                enabled = filterState,
                modifier = Modifier.size(width = 60.dp, height = 30.dp),
                contentPadding = PaddingValues(horizontal = 0.dp),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor =  MaterialTheme.colorScheme.primary,
                    containerColor = MaterialTheme.colorScheme.primary ,
                    disabledContentColor = Color.Gray
                ) ,
                border = BorderStroke(
                    width = 1.dp,
                    color = if (filterState) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceContainerLow
                )
            ) {
                Text(
                    text = "Filter",
                    textAlign = TextAlign.Center,
                    overflow = TextOverflow.Visible,
                    color = if (filterState) Color.Black else Color.White
                )
            }
        }
    }
}