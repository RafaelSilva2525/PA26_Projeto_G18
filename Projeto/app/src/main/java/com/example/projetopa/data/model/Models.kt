package com.example.projetopa.data.model

import androidx.compose.ui.graphics.vector.ImageVector

data class PatientProfile(
    val id: String = "1",
    val name: String = "Maria",
    val initial: String = "M",
    val greetingName: String = "Maria",
    val currentDateText: String = "Domingo, 13 de dezembro"
)

data class MedicationItem(
    val id: String,
    val name: String,
    val timeText: String,
    val dosage: String,
    val notes: String,
    val isConfirmed: Boolean = false
)

data class ScheduleItem(
    val id: String,
    val time: String,
    val title: String,
    val category: String,
    val isCompleted: Boolean = false,
    val isCurrentOrNext: Boolean = false
)

data class CareItem(
    val id: String,
    val title: String,
    val description: String,
    val status: String,
    val isCompleted: Boolean = false
)

data class HealthMetric(
    val id: String,
    val title: String,
    val value: String,
    val statusText: String,
    val isNormal: Boolean = true
)

data class ChatMessage(
    val id: String,
    val text: String,
    val isUser: Boolean,
    val timestamp: String
)

data class CaregiverContact(
    val id: String,
    val name: String,
    val role: String,
    val phone: String,
    val isPrimary: Boolean = false
)
