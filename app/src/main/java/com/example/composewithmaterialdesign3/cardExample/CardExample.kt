package com.example.composewithmaterialdesign3.cardExample

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CardExample() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(148.dp)
            .padding(6.dp)
    ) {
        Text(
            "First card",
            modifier = Modifier.padding(16.dp)
        )
    }

    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .height(148.dp)
            .padding(6.dp)
    ) {
        Text(
            "Second card",
            modifier = Modifier.padding(16.dp)
        )
    }

    OutlinedCard(
        modifier = Modifier
            .fillMaxWidth()
            .height(148.dp)
            .padding(6.dp)
    ) {
        Text(
            "Third card",
            modifier = Modifier.padding(16.dp)
        )
    }
}