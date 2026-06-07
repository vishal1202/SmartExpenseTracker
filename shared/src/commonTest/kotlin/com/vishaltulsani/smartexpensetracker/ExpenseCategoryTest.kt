package com.vishaltulsani.smartexpensetracker

import com.vishaltulsani.smartexpensetracker.model.ExpenseCategory
import kotlin.test.Test
import kotlin.test.assertEquals

class ExpenseCategoryTest {
    @Test
    fun mapsKnownCategoryLabels() {
        assertEquals(ExpenseCategory.FOOD, ExpenseCategory.fromLabel("Food"))
        assertEquals(ExpenseCategory.TRANSPORT, ExpenseCategory.fromLabel("transport"))
    }

    @Test
    fun fallsBackToOtherForUnknownCategory() {
        assertEquals(ExpenseCategory.OTHER, ExpenseCategory.fromLabel("subscriptions"))
    }
}
