package com.example.restapi.ui.state

import com.example.restapi.model.Task


sealed class TaskListUiState {
    object Loading : TaskListUiState()
    data class Success(val tasks: List<Task>) : TaskListUiState()
    data class Error(val message: String) : TaskListUiState()
}

data class TaskFormState(
    val title: String = "",
    val description: String = "",
    val priority: String = "Low",
    val category: String = "Work",
    val isUrgent: Boolean = false,
    val progress: Float = 0.0f,
    val selectedLabels: Set<String> = emptySet(),
    val isSaving: Boolean = false,
    val error: String? = null
)