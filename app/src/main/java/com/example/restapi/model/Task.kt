package com.example.restapi.model

import com.google.gson.annotations.SerializedName

data class Task(
    val id: Int = 0,
    val title: String = "",
    val description: String = "",
    val priority: String = "Low",
    val category: String = "Work",
    val isUrgent: Boolean = false,
    val progress: Float = 0.0f,
    val labels: List<String> = emptyList()
)