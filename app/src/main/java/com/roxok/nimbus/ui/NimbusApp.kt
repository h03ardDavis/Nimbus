package com.roxok.nimbus.ui

import androidx.compose.runtime.Composable
import com.roxok.nimbus.navigation.NavigationRoot
import com.roxok.nimbus.ui.theme.NimbusTheme

@Composable
fun NimbusApp() {
    NimbusTheme() {
        NavigationRoot()
    }
}