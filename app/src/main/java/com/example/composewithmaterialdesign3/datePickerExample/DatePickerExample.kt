package com.example.composewithmaterialdesign3.datePickerExample

import androidx.compose.material3.DatePicker
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DatePickerExample() {
    val datePickerSelected= rememberDatePickerState()
    DatePicker(datePickerSelected)
    Text(text = datePickerSelected.selectedDateMillis.toString())
}