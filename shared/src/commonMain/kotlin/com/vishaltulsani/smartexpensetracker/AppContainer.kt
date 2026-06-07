package com.vishaltulsani.smartexpensetracker

import com.vishaltulsani.smartexpensetracker.network.OpenAIService
import com.vishaltulsani.smartexpensetracker.repository.ExpenseRepository
import com.vishaltulsani.smartexpensetracker.repository.InMemoryExpenseRepository
import com.vishaltulsani.smartexpensetracker.viewmodel.ExpenseViewModel
import kotlinx.coroutines.CoroutineScope

class AppContainer(
    openAiApiKey: String,
    coroutineScope: CoroutineScope,
) {
    private val expenseRepository: ExpenseRepository = InMemoryExpenseRepository()
    private val openAIService = OpenAIService(apiKey = openAiApiKey)

    val expenseViewModel: ExpenseViewModel = ExpenseViewModel(
        repository = expenseRepository,
        openAIService = openAIService,
        scope = coroutineScope,
    )

    fun close() {
        expenseViewModel.close()
    }
}
