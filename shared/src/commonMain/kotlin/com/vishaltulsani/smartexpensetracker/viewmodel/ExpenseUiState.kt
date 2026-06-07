package com.vishaltulsani.smartexpensetracker.viewmodel

import com.vishaltulsani.smartexpensetracker.model.Expense
import com.vishaltulsani.smartexpensetracker.model.ExpenseCategory

data class ExpenseUiState(
    val expenses: List<Expense> = emptyList(),
    val totalSpent: Double = 0.0,
    val spentByCategory: Map<ExpenseCategory, Double> = emptyMap(),
    val inputText: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val successMessage: String? = null,
)
