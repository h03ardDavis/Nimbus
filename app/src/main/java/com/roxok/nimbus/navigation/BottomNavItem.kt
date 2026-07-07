package com.roxok.nimbus.navigation

import com.roxok.nimbus.R

data class BottomNavItem(
    //TODO change to painter(I forgot if I had completed this?)
    val icon: Int,
    val title: String,
)
val TOP_LEVEL_DESTINATIONS = mapOf(
    Route.Library to BottomNavItem(icon = R.drawable.music_library, title = "Library"),
    Route.Create to BottomNavItem(icon = R.drawable.add, title = "Create"),
    Route.Track to BottomNavItem(icon = R.drawable.track_icon, title = "Tracks")

)
