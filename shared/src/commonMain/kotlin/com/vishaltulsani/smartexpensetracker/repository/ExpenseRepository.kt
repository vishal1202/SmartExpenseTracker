package com.vishaltulsani.smartexpensetracker.repository

import com.vishaltulsani.smartexpensetracker.model.Expense
import com.vishaltulsani.smartexpensetracker.model.ExpenseCategory
import kotlinx.coroutines.flow.StateFlow
import kotlinx.datetime.Instant

interface ExpenseRepository {
    val expenses: StateFlow<List<Expense>>

    suspend fun addExpense(
        amount: Double,
        category: ExpenseCategory,
        merchant: String,
        description: String,
        createdAt: Instant,
    ): Expense

    suspend fun deleteExpense(id: String)

    fun getTotalSpent(): Double

    fun getSpentByCategory(): Map<ExpenseCategory, Double>
}
