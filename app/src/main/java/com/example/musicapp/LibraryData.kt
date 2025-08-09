package com.example.musicapp

import androidx.annotation.DrawableRes

data class LibraryData(
    @DrawableRes val icon: Int,
    val title: String,
)
val libraryData = listOf(
    LibraryData(icon = R.drawable.baseline_music_note_24, title = "Songs"),
    LibraryData(icon = R.drawable.baseline_album_24, title = "Albums"),
    LibraryData(icon = R.drawable.baseline_playlist_play_24, title = "Playlists"),
    LibraryData(icon = R.drawable.baseline_person_outline_24, title = "Artists"),
    LibraryData(icon = R.drawable.baseline_favorite_24, title = "Favorites"),
    LibraryData(icon = R.drawable.baseline_download_24, title = "Downloads"),
    LibraryData(icon = R.drawable.baseline_history_24, title = "History"),
)
