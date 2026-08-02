package com.roxok.nimbus.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface Route: NavKey {
    @Serializable
    data object Library: Route
    @Serializable
    data object Folder: Route
    @Serializable
    data object Track: Route

    @Serializable
    data class TodoDetail(val todo: String): Route

    @Serializable
    data object ControlCenter : Route
    @Serializable
    data object Settings: Route
}
