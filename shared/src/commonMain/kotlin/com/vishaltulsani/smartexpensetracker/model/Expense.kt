package com.vishaltulsani.smartexpensetracker.model

import kotlinx.datetime.Instant
import kotlinx.serialization.Serializable

@Serializable
data class Expense(
    val id: String,
    val amount: Double,
    val category: ExpenseCategory,
    val merchant: String,
    val description: String,
    val createdAt: Instant,
)
