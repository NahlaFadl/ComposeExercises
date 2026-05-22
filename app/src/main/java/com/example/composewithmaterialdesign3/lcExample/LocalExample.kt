package com.example.composewithmaterialdesign3.lcExample

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun A() {
    var someChange: Int by remember { mutableIntStateOf(0) }
    CompositionLocalProvider(
        localNumber provides someChange
    ) {
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            B()
            C{someChange++}
        }
    }
}

@Composable
fun B() {
    Column(modifier = Modifier.padding(16.dp)) {
        D()
        E()
    }

}

@Composable
fun C(
    onClickButton: () -> Unit
) {
    Button(
        onClick = onClickButton
    ) {
        Text("Click me")
    }
}

@Composable
fun D() {
    Text("D")
}

@Composable
fun E() {
    Text("E the value is ${localNumber.current}")
}