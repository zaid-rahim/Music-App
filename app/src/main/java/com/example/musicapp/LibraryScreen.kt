package com.example.musicapp

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.Colors
import androidx.compose.material.Divider
import androidx.compose.material.IconButton
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material3.Icon

@Composable
fun LibraryScreen() {

    LazyColumn  (
        // Modifier can be added here if needed
         modifier = Modifier.fillMaxSize()
    ){
      items(libraryData){ LibraryItem ->
          libraryItems(LibraryItem)
      }
    }
}
@Composable
fun libraryItems(
    LibraryItem: LibraryData,
){
    Row(
        modifier = Modifier.fillMaxWidth().padding(8.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row {
            Icon(painter = painterResource(id = LibraryItem.icon),
                contentDescription = "Library Item Icon",
                tint = MaterialTheme.colors.primary,)
            Text(LibraryItem.title,
                modifier = Modifier.padding(start = 8.dp))
        }
        IconButton(
            onClick = { /* Handle item click */ },
            //modifier = Modifier.padding(8.dp)
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = "Library Item Action",
                tint = MaterialTheme.colors.primary,
            )
        }
    }
    Divider(color = Color.Gray)
}