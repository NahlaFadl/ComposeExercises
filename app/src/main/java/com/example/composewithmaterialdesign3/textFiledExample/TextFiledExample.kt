package com.example.composewithmaterialdesign3.textFiledExample

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.composewithmaterialdesign3.R

@Composable
fun TextFiledExample() {
    var userName: String by remember { mutableStateOf("") }

    TextField(
        value = userName,
        onValueChange = { userName = it },
        label = { Text("User name") },
        leadingIcon = {
            Icon(
                painter = painterResource(R.drawable.ic_account_circle),
                contentDescription = "user icon"
            )
        },
        modifier = Modifier.padding(16.dp)
    )

    OutlinedTextField(
        value = userName,
        onValueChange = { userName = it },
        label = { Text("User name") },
        leadingIcon = {
            Icon(
                painter = painterResource(R.drawable.ic_account_circle),
                contentDescription = "user icon"
            )
        },
        modifier = Modifier.padding(16.dp)
    )
}