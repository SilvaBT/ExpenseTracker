package com.example.expensetracker.util

object Personal {
    const val N = 2013
    const val K = 1 + (N % 6)    // 4 months  (Exercise 2.1)
    const val D = 1 + (N % 28)   // 26 days   (Exercise 2.2)
    const val W = 3 + (N % 6)    // 6 seconds (Exercise 2.3)
}