package com.example.expensetracker.util

import java.time.Instant
import java.time.LocalDate
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter
import java.text.NumberFormat
import java.util.Locale

private val dateFormatter =
    DateTimeFormatter.ofPattern("dd MMM yyyy")

fun LocalDate.toUtcMillis(): Long =
    atStartOfDay(ZoneOffset.UTC)
        .toInstant()
        .toEpochMilli()

fun Long.toDisplayDate(): String =
    Instant.ofEpochMilli(this)
        .atZone(ZoneOffset.UTC)
        .toLocalDate()
        .format(dateFormatter)

fun Double.money(): String =
    NumberFormat.getCurrencyInstance(Locale("en", "NG")).format(this)

fun startOfCurrentMonthMillis(): Long =
    LocalDate.now(ZoneOffset.UTC)
        .withDayOfMonth(1)
        .toUtcMillis()

fun endOfDayMillis(day: LocalDate): Long =
    day.plusDays(1)
        .toUtcMillis() - 1

fun lastMonthsRange(months: Int): Pair<Long, Long> {
    val today = LocalDate.now(ZoneOffset.UTC)

    return today.minusMonths(months.toLong()).toUtcMillis() to
            endOfDayMillis(today)

}

fun defaultPickerDateMillis(): Long =
    LocalDate.now(ZoneOffset.UTC)
        .minusDays(Personal.D.toLong())
        .toUtcMillis()