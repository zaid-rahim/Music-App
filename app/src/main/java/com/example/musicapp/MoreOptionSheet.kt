package com.example.musicapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.IconButton
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.material.primarySurface
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

@Composable
fun MoreOptionSheet(
    modifier: Modifier
) {
    Box(
        modifier = Modifier.height(200.dp).fillMaxWidth().background( MaterialTheme.colors.primarySurface)
    ) {
        Column(modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
            ) {
            Row {
                Icon(
                    painter = painterResource(id = R.drawable.baseline_delete_24),
                    contentDescription = "Delete",
                    modifier = Modifier.padding(8.dp),
                    tint = Color.Black
                )
                Text(
                    text = "Delete",
                    modifier = Modifier.padding(8.dp),
                    style = MaterialTheme.typography.body1
                )
            }
            Row {
                Icon(
                    painter = painterResource(id = R.drawable.baseline_share_24),
                    contentDescription = "Share",
                    modifier = Modifier.padding(8.dp),
                    tint = Color.Black
                )
                Text(
                    text = "Share",
                    modifier = Modifier.padding(8.dp),
                    style = MaterialTheme.typography.body1
                )
            }
            Row {
                Icon(
                    painter = painterResource(id = R.drawable.baseline_playlist_add_24),
                    contentDescription = "Add to Playlist",
                    modifier = Modifier.padding(8.dp),
                    tint = Color.Black
                )
                Text(
                    text = "Add to Playlist",
                    modifier = Modifier.padding(8.dp),
                    style = MaterialTheme.typography.body1
                )
            }
            Row(
            ) {
                IconButton(
                    onClick = { /* Handle cancel action */ },
                    //modifier = Modifier.fillMaxWidth(0.5f) // Adjust width as needed
                ) {
                Icon(
                    painter = painterResource(id = R.drawable.baseline_cancel_24),
                    contentDescription = "Cancel",
                    modifier = Modifier.padding(8.dp),
                    tint = Color.Black
                )
                }
                Text(
                    text = "Cancel",
                    modifier = Modifier.padding(8.dp),
                    style = MaterialTheme.typography.body1,
                    color = Color.Black
                )
            }
        }
    }
}