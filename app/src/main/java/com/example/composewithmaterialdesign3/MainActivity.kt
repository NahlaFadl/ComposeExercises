package com.example.composewithmaterialdesign3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.composewithmaterialdesign3.lcExample.A

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            A()
        }
    }
}

@Composable
fun Sample(){
    Column (modifier = Modifier.fillMaxSize().padding(16.dp)){
        Button(
            onClick = {}
        ) {
            Text("I am just button")
        }

        FloatingActionButton(
            onClick = {}
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_launcher_foreground),
                contentDescription = "FAB"
            )
        }
    }

}

@Preview(showBackground = true)
@Composable
fun SamplePreview(){
    Sample()
}
