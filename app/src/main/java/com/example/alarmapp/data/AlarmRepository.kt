package com.example.alarmapp.data

import com.example.alarmapp.model.Alarm
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.time.*

interface AlarmRepository {
    val alarms: Flow<List<Alarm>>
    suspend fun upsert(alarm: Alarm)
    suspend fun remove(id: String)
    suspend fun snooze(id: String, now: Instant = Instant.now())
    suspend fun dismiss(id: String)
    fun get(id: String): Alarm?
}

class InMemoryAlarmRepository : AlarmRepository {
    private val state = MutableStateFlow<List<Alarm>>(emptyList())

    override val alarms: Flow<List<Alarm>> = state.asStateFlow()

    override suspend fun upsert(alarm: Alarm) {
        val list = state.value.toMutableList()
        val idx = list.indexOfFirst { it.id == alarm.id }
        if (idx >= 0) list[idx] = alarm else list += alarm
        state.value = list
    }

    override suspend fun remove(id: String) {
        state.value = state.value.filterNot { it.id == id }
    }

    override suspend fun snooze(id: String, now: Instant) {
        val current = get(id) ?: return
        val until = now.plusSeconds((current.snoozeMinutes * 60).toLong())
        upsert(current.copy(snoozedUntil = until, lastFiredAt = now))
    }

    override suspend fun dismiss(id: String) {
        val current = get(id) ?: return
        upsert(current.copy(snoozedUntil = null, lastFiredAt = null))
    }

    override fun get(id: String): Alarm? = state.value.firstOrNull { it.id == id }
}
