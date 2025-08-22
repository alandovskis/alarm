package com.example.alarmapp

import com.example.alarmapp.data.InMemoryAlarmRepository
import com.example.alarmapp.model.Alarm
import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.runBlocking
import org.junit.Test
import java.time.*

class RepositoryTest {
    @Test
    fun snooze_setsSnoozedUntil() = runBlocking {
        val repo = InMemoryAlarmRepository()
        val a = Alarm(label = "Test", time = LocalTime.of(7,30), snoozeMinutes = 10)
        repo.upsert(a)
        val now = Instant.parse("2025-01-01T00:00:00Z")
        repo.snooze(a.id, now)
        val updated = repo.get(a.id)!!
        assertThat(updated.snoozedUntil).isEqualTo(now.plusSeconds(600))
    }
}
