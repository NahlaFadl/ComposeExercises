package com.example.composewithmaterialdesign3.homeScreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Menu
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DatePicker
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.composewithmaterialdesign3.R
import com.example.composewithmaterialdesign3.bottomBar.Tab
import com.example.composewithmaterialdesign3.cardExample.CardExample
import com.example.composewithmaterialdesign3.checkboxAndRadiobutton.CheckboxAndRadiobuttonExample
import com.example.composewithmaterialdesign3.chipExample.ChipExample
import com.example.composewithmaterialdesign3.datePickerExample.DatePickerExample
import com.example.composewithmaterialdesign3.listItem.ListItemExample
import com.example.composewithmaterialdesign3.textFiledExample.TextFiledExample
import com.example.composewithmaterialdesign3.topBar.MainTopBar
import com.example.composewithmaterialdesign3.ui.theme.ComposeWithMaterialDesign3Theme

val tabs = listOf(
    Tab("Home", Icons.Outlined.Home),
    Tab("Star", Icons.Outlined.Star),
    Tab("Menu", Icons.Outlined.Menu),
    Tab("Settings", Icons.Outlined.Settings)
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen() {
    var selectedTabIndex: Int by remember { mutableIntStateOf(0) }

    Scaffold(
        topBar = {
            MainTopBar()
        },
        bottomBar = {
            NavigationBar {
                tabs.forEachIndexed { index, tab ->
                    NavigationBarItem(
                        selected = index == selectedTabIndex,
                        onClick = { selectedTabIndex = index },
                        icon = {
                            Icon(
                                imageVector = tab.icon,
                                contentDescription = "${tab.name} icon"
                            )
                        },
                        label = { Text(tab.name) },
                        alwaysShowLabel = false
                    )
                }
            }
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
        ) {
//            ListItemExample()
//            TextFiledExample()
//            CardExample()
//            CheckboxAndRadiobuttonExample()
//            ChipExample()
            DatePickerExample()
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