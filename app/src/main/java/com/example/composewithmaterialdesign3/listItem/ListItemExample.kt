package com.example.composewithmaterialdesign3.listItem

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.composewithmaterialdesign3.R

@Composable
fun ListItemExample (){
    ListItem(
        headlineContent = {
            Text("Chair")
        },
        leadingContent = {
            Image(
                modifier = Modifier.size(72.dp).clip(RoundedCornerShape(10.dp)),
                painter = painterResource(R.drawable.chair),
                contentDescription = "Chair image",
                contentScale = ContentScale.FillBounds
            )
        },
        trailingContent = {
            IconButton(onClick = {}) {
                Icon(
                    painter = painterResource(R.drawable.ic_add),
                    contentDescription = "add icon"
                )
            }
        },
        supportingContent = {
            Text("Available in stock")
        },
        overlineContent = {
            Text("Sale 5%")
        }
    )
}