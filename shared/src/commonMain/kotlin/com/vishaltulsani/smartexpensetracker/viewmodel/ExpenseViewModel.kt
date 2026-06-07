package com.vishaltulsani.smartexpensetracker.viewmodel

import com.vishaltulsani.smartexpensetracker.network.OpenAIService
import com.vishaltulsani.smartexpensetracker.repository.ExpenseRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.math.round
import kotlinx.datetime.Clock

class ExpenseViewModel(
    private val repository: ExpenseRepository,
    private val openAIService: OpenAIService,
    private val scope: CoroutineScope,
) {
    private val _uiState = MutableStateFlow(ExpenseUiState())
    val uiState: StateFlow<ExpenseUiState> = _uiState.asStateFlow()

    init {
        scope.launch {
            repository.expenses.collect { expenses ->
                _uiState.update { current ->
                    current.copy(
                        expenses = expenses,
                        totalSpent = repository.getTotalSpent(),
                        spentByCategory = repository.getSpentByCategory(),
                    )
                }
            }
        }
    }

    fun onInputChanged(value: String) {
        _uiState.update { it.copy(inputText = value, errorMessage = null, successMessage = null) }
    }

    fun clearMessages() {
        _uiState.update { it.copy(errorMessage = null, successMessage = null) }
    }

    fun addExpenseFromInput() {
        val input = _uiState.value.inputText.trim()
        if (input.isBlank()) {
            _uiState.update { it.copy(errorMessage = "Describe your expense first.") }
            return
        }

        scope.launch {
            _uiState.update {
                it.copy(isLoading = true, errorMessage = null, successMessage = null)
            }

            runCatching {
                val parsed = openAIService.parseExpenseInput(input)
                require(parsed.amount > 0) { "Amount must be greater than zero." }

                repository.addExpense(
                    amount = parsed.amount,
                    category = parsed.toCategory(),
                    merchant = parsed.merchant.ifBlank { "Unknown" },
                    description = parsed.description.ifBlank { input },
                    createdAt = Clock.System.now(),
                )
            }.onSuccess { expense ->
                _uiState.update {
                    it.copy(
                        inputText = "",
                        isLoading = false,
                        successMessage = "Added ₹${formatAmount(expense.amount)} at ${expense.merchant}",
                    )
                }
            }.onFailure { error ->
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = error.message ?: "Failed to parse expense.",
                    )
                }
            }
        }
    }

    fun deleteExpense(id: String) {
        scope.launch {
            repository.deleteExpense(id)
        }
    }

    fun close() {
        openAIService.close()
    }

    private fun formatAmount(amount: Double): String {
        val rounded = round(amount * 100) / 100
        return if (rounded % 1.0 == 0.0) rounded.toInt().toString() else rounded.toString()
    }
}
