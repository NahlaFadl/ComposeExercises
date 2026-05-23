package com.example.composewithmaterialdesign3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.composewithmaterialdesign3.homeScreen.HomeScreen
import com.example.composewithmaterialdesign3.lcExample.A
import com.example.composewithmaterialdesign3.ui.theme.ComposeWithMaterialDesign3Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeWithMaterialDesign3Theme {
//                A()
                HomeScreen()
            }
        }
    }
}

@Composable
fun Sample() {
    Column(modifier = Modifier
        .fillMaxWidth()
        .padding(16.dp)) {
        Button(
            onClick = {}
        ) {
            Text(
                "I am just button"
//                ,color = MaterialTheme.colorScheme.secondary
            )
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
fun SamplePreview() {
    Column {
        Sample()
        ComposeWithMaterialDesign3Theme {
            Sample()
        }
    }
}
