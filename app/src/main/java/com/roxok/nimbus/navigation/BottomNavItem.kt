package com.roxok.nimbus.navigation

import com.roxok.nimbus.R

data class BottomNavItem(
    val icon: Int,
    val title: String,
)
val TOP_LEVEL_DESTINATIONS = mapOf(
    Route.Library to BottomNavItem(icon = R.drawable.music_library, title = "Library"),
    Route.Track to BottomNavItem(icon = R.drawable.track_icon, title = "Tracks"),
    Route.Folder to BottomNavItem(icon = R.drawable.icons8_folder_144, title = "Folders"),

)
