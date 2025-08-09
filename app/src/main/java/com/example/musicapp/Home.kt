package com.example.musicapp

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.Card
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.material.primarySurface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

@Composable
fun Home() {
    val categories = listOf(
        "Pop", "Rock", "Hip-Hop", "Jazz", "Classical", "Country", "Electronic", "Reggae"
    )

    val sections = listOf(
        "Top Charts", "New Releases", "Trending", "Recommended", "Playlists", "Artists", "Albums"
    )

    LazyColumn {
        items(sections) { section ->
            Text(
                text = section,
                style = MaterialTheme.typography.h6,
                modifier = Modifier.padding(16.dp)
            )
            LazyRow {
                items(categories) { cat ->
                    BrowseItem(cat, drawable = R.drawable.baseline_apps_24)
                }
            }
        }
    }
}

@Composable
fun BrowseItem(category: String,drawable:Int) {
    Card (
        modifier = Modifier
            .padding(8.dp)
            .padding(horizontal = 16.dp).height(200.dp).width(150.dp),
        elevation = 4.dp,
        shape = MaterialTheme.shapes.medium,
        backgroundColor = MaterialTheme.colors.primarySurface,
        border = BorderStroke(1.dp, Color.Companion.DarkGray)
    ){
        Column (
            modifier = Modifier.padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            Text(
                text = category,
                style = MaterialTheme.typography.body1,
                modifier = Modifier
                    .padding(8.dp)
                    .padding(horizontal = 16.dp)
            )
            Image(
                painter = painterResource(id = drawable),
                contentDescription = null,
                modifier = Modifier
                    .padding(8.dp),
            )
        }
    }

}