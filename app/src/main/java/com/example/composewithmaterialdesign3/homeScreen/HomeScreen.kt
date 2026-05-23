package com.example.composewithmaterialdesign3.homeScreen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.composewithmaterialdesign3.R
import com.example.composewithmaterialdesign3.topBar.MainTopBar
import com.example.composewithmaterialdesign3.ui.theme.ComposeWithMaterialDesign3Theme

@Composable
fun HomeScreen() {
    Scaffold(
        topBar = {
            MainTopBar()
        },
        bottomBar = {
            Text("Bottom bar")
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {}) {
                Icon(
                    painter = painterResource(R.drawable.ic_add),
                    contentDescription = "add icon"
                )
            }
        }
    ) { scaffoldPadding ->

        Column(
            modifier = Modifier
                .padding(scaffoldPadding)
                .fillMaxSize()
                .background(Color.Magenta)
        ) {

        }

    }
}


@Preview
@Composable
fun HomeScreenPreview() {
    ComposeWithMaterialDesign3Theme {
        HomeScreen()
    }
}