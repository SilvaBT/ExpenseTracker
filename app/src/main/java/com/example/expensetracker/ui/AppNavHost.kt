package com.example.expensetracker.ui

import androidx.compose.runtime.*
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.expensetracker.data.Expense

@Composable
fun AppNavHost(vm: ExpenseViewModel) {
    val nav = rememberNavController()
    val state by vm.state.collectAsStateWithLifecycle()

    NavHost(navController = nav, startDestination = "list") {
        composable("list") {
            ExpenseListScreen(
                state = state,
                onAdd = { nav.navigate("edit/0") },
                onEdit = { nav.navigate("edit/${it.id}") },
                onDelete = { vm.delete(it) },
                onUndoDelete = { vm.save(it) },
                onFilter = { vm.setFilter(it) },
                onPreset = { vm.applyPreset(it) }
            )
        }
        composable("edit/{id}") { entry ->
            val id = entry.arguments?.getString("id")?.toLongOrNull() ?: 0L
            var existing by remember { mutableStateOf<Expense?>(null) }
            var loaded by remember { mutableStateOf(id == 0L) }

            LaunchedEffect(id) {
                if (id != 0L) existing = vm.get(id)
                loaded = true
            }

            if (loaded) {
                AddEditExpenseScreen(
                    existing = existing,
                    onSave = { vm.save(it); nav.popBackStack() },
                    onBack = { nav.popBackStack() }
                )
            }
        }
    }
}