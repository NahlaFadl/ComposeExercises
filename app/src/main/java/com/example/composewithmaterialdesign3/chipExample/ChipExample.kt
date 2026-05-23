package com.example.composewithmaterialdesign3.chipExample

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material3.AssistChip
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

@Composable
fun ChipExample() {
    var selected by remember { mutableStateOf(false) }

    FilterChip(
        selected = selected,
        onClick = { selected = !selected },
        label = { Text("Filter chip") },
    )

    AssistChip(
        onClick = {},
        label = {Text("Assist chip")}
    )

    SuggestionChip(
        onClick = {},
        label = { Text("Suggestion chip") },
        icon = { Icon(Icons.Outlined.Home, contentDescription = null) }
    )

}