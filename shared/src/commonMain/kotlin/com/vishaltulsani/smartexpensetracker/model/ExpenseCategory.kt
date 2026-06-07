package com.vishaltulsani.smartexpensetracker.model

enum class ExpenseCategory(val label: String) {
    FOOD("Food"),
    TRANSPORT("Transport"),
    SHOPPING("Shopping"),
    ENTERTAINMENT("Entertainment"),
    BILLS("Bills"),
    HEALTH("Health"),
    TRAVEL("Travel"),
    OTHER("Other");

    companion object {
        fun fromLabel(label: String): ExpenseCategory {
            val normalized = label.trim().lowercase()
            return entries.firstOrNull { category ->
                category.label.lowercase() == normalized ||
                    category.name.lowercase().replace('_', ' ') == normalized
            } ?: OTHER
        }
    }
}
