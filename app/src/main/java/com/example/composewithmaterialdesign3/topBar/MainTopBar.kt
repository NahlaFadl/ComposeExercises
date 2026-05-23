package com.example.composewithmaterialdesign3.topBar

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LargeTopAppBar
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import com.example.composewithmaterialdesign3.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainTopBar(){
    LargeTopAppBar(
        title = { Text("Home screen") },
        navigationIcon = {
            IconButton(onClick = {}) {
                Icon(
                    painter = painterResource(R.drawable.ic_arrow_back),
                    contentDescription = "back icon"
                )
            }
        },
        actions = {
            IconButton(onClick = {}) {
                Icon(
                    painter = painterResource(R.drawable.ic_notifications),
                    contentDescription = "notification icon"
                )
            }

            IconButton(onClick = {}) {
                Icon(
                    painter = painterResource(R.drawable.ic_account_circle),
                    contentDescription = "profile icon"
                )
            }
        }
    )
}