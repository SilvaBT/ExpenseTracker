package com.example.expensetracker.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.expensetracker.data.Expense
import com.example.expensetracker.util.Personal
import com.example.expensetracker.util.money
import com.example.expensetracker.util.toDisplayDate
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeoutOrNull

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExpenseListScreen(
    state: ExpenseUiState,
    onAdd: () -> Unit,
    onEdit: (Expense) -> Unit,
    onDelete: suspend (Expense) -> Unit,
    onUndoDelete: (Expense) -> Unit,
    onFilter: (String?) -> Unit,
    onPreset: (RangePreset) -> Unit
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    val rangeText =
        if (state.dateFrom == 0L) {
            "All time"
        } else {
            "${state.dateFrom.toDisplayDate()} - ${state.dateTo.toDisplayDate()}"
        }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Expenses") }
            )
        },

        snackbarHost = {
            SnackbarHost(snackbarHostState)
        },

        floatingActionButton = {
            FloatingActionButton(
                onClick = onAdd
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add expense"
                )
            }
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {

            // Monthly expense total
            Text(
                text = "This month: ${state.totalForMonth.money()}",
                style = MaterialTheme.typography.headlineSmall
            )

            Spacer(modifier = Modifier.height(4.dp))

            // Currently selected date range
            Text(text = "Range: $rangeText")

            Spacer(modifier = Modifier.height(4.dp))

            // Total for the currently filtered expenses
            Text(
                text = "Filtered total: ${state.filteredTotal.money()}"
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Date-range presets
            Row(
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                TextButton(
                    onClick = {
                        onPreset(RangePreset.LAST_K_MONTHS)
                    }
                ) {
                    Text("Last ${Personal.K} months")
                }

                TextButton(
                    onClick = {
                        onPreset(RangePreset.THIS_MONTH)
                    }
                ) {
                    Text("This month")
                }

                TextButton(
                    onClick = {
                        onPreset(RangePreset.ALL_TIME)
                    }
                ) {
                    Text("All")
                }
            }

            // Category filters
            CategoryChips(
                selected = state.filterCategory,
                onSelect = onFilter
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Expense list
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(
                    items = state.items,
                    key = { expense -> expense.id }
                ) { expense ->

                    ExpenseRow(
                        expense = expense,

                        onEdit = {
                            onEdit(expense)
                        },

                        onDelete = {
                            scope.launch {

                                // Dismiss any previously displayed Snackbar
                                snackbarHostState.currentSnackbarData?.dismiss()

                                // Delete the expense before starting the Undo timer
                                onDelete(expense)

                                // Display the Undo Snackbar for W seconds
                                val result = withTimeoutOrNull(
                                    Personal.W * 1000L
                                ) {
                                    snackbarHostState.showSnackbar(
                                        message = "Deleted. Undo (${Personal.W}s)",
                                        actionLabel = "Undo",
                                        duration = SnackbarDuration.Indefinite
                                    )
                                }

                                // Restore the expense if Undo is selected
                                if (result == SnackbarResult.ActionPerformed) {
                                    onUndoDelete(expense)
                                }
                            }
                        }
                    )
                }
            }
        }
    }
}