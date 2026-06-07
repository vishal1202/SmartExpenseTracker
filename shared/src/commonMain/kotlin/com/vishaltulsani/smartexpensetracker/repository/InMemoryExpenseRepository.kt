package com.vishaltulsani.smartexpensetracker.repository

import com.vishaltulsani.smartexpensetracker.model.Expense
import com.vishaltulsani.smartexpensetracker.model.ExpenseCategory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.datetime.Clock
import kotlinx.datetime.Instant
import kotlin.random.Random

class InMemoryExpenseRepository : ExpenseRepository {
    private val mutex = Mutex()
    private val _expenses = MutableStateFlow<List<Expense>>(emptyList())
    override val expenses: StateFlow<List<Expense>> = _expenses.asStateFlow()

    override suspend fun addExpense(
        amount: Double,
        category: ExpenseCategory,
        merchant: String,
        description: String,
        createdAt: Instant,
    ): Expense = mutex.withLock {
        val expense = Expense(
            id = generateId(),
            amount = amount,
            category = category,
            merchant = merchant,
            description = description,
            createdAt = createdAt,
        )
        _expenses.update { current -> listOf(expense) + current }
        expense
    }

    override suspend fun deleteExpense(id: String) {
        mutex.withLock {
            _expenses.update { current -> current.filterNot { it.id == id } }
        }
    }

    override fun getTotalSpent(): Double = _expenses.value.sumOf { it.amount }

    override fun getSpentByCategory(): Map<ExpenseCategory, Double> =
        _expenses.value
            .groupBy { it.category }
            .mapValues { (_, items) -> items.sumOf { it.amount } }

    private fun generateId(): String =
        "${Clock.System.now().toEpochMilliseconds()}-${Random.nextInt(1000, 9999)}"
}
