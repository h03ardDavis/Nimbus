package com.roxok.nimbus.ui.screen.trackScreen.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

@Composable
fun SortFilterButton(
    text: String,
    onClick: () -> Unit,
    state: Boolean,
    modifier: Modifier = Modifier
) {
    OutlinedButton(
        onClick = {/*TODO*/},
        enabled = state,
        modifier = Modifier.size(width = 60.dp, height = 30.dp),
        contentPadding = PaddingValues(horizontal = 0.dp),
        colors = ButtonDefaults.outlinedButtonColors(
            contentColor =  MaterialTheme.colorScheme.primary,
            containerColor = MaterialTheme.colorScheme.primary ,
            disabledContentColor = Color.LightGray
        ) ,
        border = BorderStroke(
            width = 1.dp,
            color = if (state) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceContainerLow
        )
    ) {
        Text(
            text = text,
            textAlign = TextAlign.Center,
            overflow = TextOverflow.Visible,
            color = if (state) Color.Black else Color.White
        )
    }
}