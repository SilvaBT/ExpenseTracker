package com.example.expensetracker.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.expensetracker.data.Expense
import com.example.expensetracker.data.ExpenseRepository
import com.example.expensetracker.util.Personal
import com.example.expensetracker.util.endOfDayMillis
import com.example.expensetracker.util.lastMonthsRange
import com.example.expensetracker.util.startOfCurrentMonthMillis
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate

enum class RangePreset { LAST_K_MONTHS, THIS_MONTH, ALL_TIME }

@OptIn(ExperimentalCoroutinesApi::class)
class ExpenseViewModel(private val repo: ExpenseRepository) : ViewModel() {

    // Exercise 2.1: app launches filtered to the last K months (K = 4 for N = 2013)
    private val defaultRange = lastMonthsRange(Personal.K)

    private val _category = MutableStateFlow<String?>(null)
    private val _range = MutableStateFlow(defaultRange)

    private val inRange = _range.flatMapLatest { (from, to) ->
        repo.observeBetween(from, to)
    }

    val state: StateFlow<ExpenseUiState> =
        combine(_category, _range, inRange, repo.observeAll()) { cat, range, rangeItems, all ->
            val filtered =
                if (cat == null) rangeItems else rangeItems.filter { it.category == cat }
            val monthStart = startOfCurrentMonthMillis()
            val monthTotal = all
                .filter { (cat == null || it.category == cat) && it.dateMillis >= monthStart }
                .sumOf { it.amount }
            ExpenseUiState(
                items = filtered,
                totalForMonth = monthTotal,
                filteredTotal = filtered.sumOf { it.amount },
                filterCategory = cat,
                dateFrom = range.first,
                dateTo = range.second,
                isLoading = false
            )
        }.stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5_000),
            ExpenseUiState(dateFrom = defaultRange.first, dateTo = defaultRange.second)
        )

    fun setFilter(category: String?) { _category.value = category }

    fun setDateRange(from: Long, until: Long) { _range.value = from to until }

    fun applyPreset(preset: RangePreset) {
        when (preset) {
            RangePreset.LAST_K_MONTHS -> _range.value = lastMonthsRange(Personal.K)
            RangePreset.THIS_MONTH -> _range.value =
                startOfCurrentMonthMillis() to endOfDayMillis(LocalDate.now())
            RangePreset.ALL_TIME -> _range.value = 0L to Long.MAX_VALUE
        }
    }

    suspend fun get(id: Long): Expense? = repo.get(id)
    fun save(expense: Expense) = viewModelScope.launch { repo.save(expense) }
    fun delete(expense: Expense) = viewModelScope.launch { repo.delete(expense) }
}
