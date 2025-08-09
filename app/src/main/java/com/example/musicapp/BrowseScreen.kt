package com.example.musicapp

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun BrowseScreen() {
    val categories = listOf(
        "Pop",
        "Rock",
        "Hip-Hop",
        "Jazz",
        "Classical",
        "Country",
        "Electronic",
        "Reggae"
    )

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        items(categories) { category ->
            BrowseItem(category, drawable = R.drawable.baseline_apps_24)

        }
    }
}