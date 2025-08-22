package com.example.alarmapp.model

import java.time.*
import java.util.*

data class Alarm(
    val id: String = UUID.randomUUID().toString(),
    val label: String = "",
    val time: LocalTime,
    val enabled: Boolean = true,
    val recurringDays: Set<DayOfWeek> = emptySet(), // empty => one-shot
    val snoozeMinutes: Int = 9,                     // per-alarm snooze duration
    val autoClearMinutes: Int = 60,                 // per-alarm autoclear duration
    val snoozedUntil: Instant? = null,
    val lastFiredAt: Instant? = null
)
