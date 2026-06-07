package com.vishaltulsani.smartexpensetracker.ai

import com.vishaltulsani.smartexpensetracker.model.ExpenseCategory
import kotlinx.serialization.Serializable

@Serializable
data class ParsedExpense(
    val amount: Double,
    val category: String,
    val merchant: String,
    val description: String = "",
) {
    fun toCategory(): ExpenseCategory = ExpenseCategory.fromLabel(category)
}
