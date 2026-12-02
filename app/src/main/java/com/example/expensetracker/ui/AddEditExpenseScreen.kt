package com.example.expensetracker.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.expensetracker.data.Expense
import com.example.expensetracker.util.defaultPickerDateMillis
import com.example.expensetracker.util.toDisplayDate

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditExpenseScreen(
    existing: Expense?,
    onSave: (Expense) -> Unit,
    onBack: () -> Unit
) {
    var amount by rememberSaveable { mutableStateOf(existing?.amount?.toString() ?: "") }
    var category by rememberSaveable { mutableStateOf(existing?.category ?: "Food") }
    var note by rememberSaveable { mutableStateOf(existing?.note ?: "") }
    var dateMillis by rememberSaveable {
        mutableStateOf(existing?.dateMillis ?: defaultPickerDateMillis())
    }
    var showPicker by rememberSaveable { mutableStateOf(false) }
    var error by remember { mutableStateOf<String?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text(if (existing == null) "Add expense" else "Edit expense") })
        }
    ) { padding ->
        Column(
            Modifier.padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = amount,
                onValueChange = { amount = it },
                label = { Text("Amount") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                singleLine = true,
                isError = error != null,
                modifier = Modifier.fillMaxWidth()
            )
            if (error != null) Text(error!!, color = MaterialTheme.colorScheme.error)

            CategoryDropdown(selected = category, onSelect = { category = it })

            OutlinedButton(onClick = { showPicker = true }) {
                Text("Date: ${dateMillis.toDisplayDate()}")
            }

            OutlinedTextField(
                value = note,
                onValueChange = { note = it },
                label = { Text("Note") },
                modifier = Modifier.fillMaxWidth()
            )

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                TextButton(onClick = onBack) { Text("Cancel") }
                Button(onClick = {
                    val value = amount.toDoubleOrNull()
                    if (value == null || value <= 0.0) {
                        error = "Enter a positive number"
                    } else {
                        onSave(
                            Expense(
                                id = existing?.id ?: 0L,
                                amount = value,
                                category = category,
                                dateMillis = dateMillis,
                                note = note
                            )
                        )
                    }
                }) { Text("Save") }
            }
        }
    }

    if (showPicker) {
        val pickerState = rememberDatePickerState(initialSelectedDateMillis = dateMillis)
        DatePickerDialog(
            onDismissRequest = { showPicker = false },
            confirmButton = {
                TextButton(onClick = {
                    pickerState.selectedDateMillis?.let { dateMillis = it }
                    showPicker = false
                }) { Text("OK") }
            },
            dismissButton = {
                TextButton(onClick = { showPicker = false }) { Text("Cancel") }
            }
        ) {
            DatePicker(state = pickerState)
        }
    }
}