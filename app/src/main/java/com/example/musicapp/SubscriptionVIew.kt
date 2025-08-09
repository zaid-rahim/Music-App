package com.example.musicapp

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Card
import androidx.compose.material.Divider
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.primarySurface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SubscriptionView() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()) // Make content scrollable
            .padding(16.dp)
    ) {
        Card(
            modifier = Modifier.fillMaxWidth().padding(16.dp).clickable { /* Handle click */ },
            elevation = 4.dp,
            shape = RoundedCornerShape(4.dp),
            backgroundColor = MaterialTheme.colors.primarySurface,
            // border = BorderStroke(1.dp, Color.DarkGray
        ) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(16.dp)

            ) {
                Text(
                    "Manage your subscriptions",
                    modifier = Modifier.padding(bottom = 16.dp),
                    style = MaterialTheme.typography.h6
                )
                Row(
                    modifier = Modifier.fillMaxWidth().padding(8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(
                            "Musical",
                            style = MaterialTheme.typography.subtitle1
                        )
                        Text(
                            "Free Tier",
                            style = MaterialTheme.typography.subtitle1
                        )
                        Text(
                            "Active until 2024-12-31",
                            style = MaterialTheme.typography.body2
                        )
                    }
                    Row(
                        verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
                    ) {
                        Text(
                            "Manage",
                            style = MaterialTheme.typography.button,
                            color = MaterialTheme.colors.primary
                        )
                        IconButton(onClick = {}) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                                contentDescription = "Manage Subscription"
                            )
                        }
                    }

                }
            }
        }
        //Divider(color = Color.Black)
        Card(
            modifier = Modifier.fillMaxWidth().padding(top=2.dp, start = 16.dp, end = 16.dp).clickable { /* Handle click */ },
            elevation = 4.dp,
            shape = RoundedCornerShape(4.dp),
            backgroundColor = MaterialTheme.colors.primarySurface,

            ) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(16.dp)
            ) {

                Row(
                    modifier = Modifier.fillMaxWidth().padding(8.dp),
                    horizontalArrangement = Arrangement.Start
                ) {
                    androidx.compose.material3.Icon(
                        painter = painterResource(id = R.drawable.baseline_subscriptions_24),
                        contentDescription = "Subscriptions Icon",
                        tint = MaterialTheme.colors.secondary,
                        modifier = Modifier.size(32.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = "View Subscriptions",
                        fontWeight = FontWeight.Medium,
                        fontSize = 16.sp,
                        color = MaterialTheme.colors.onSurface
                    )
                }
            }
        }
    }
}