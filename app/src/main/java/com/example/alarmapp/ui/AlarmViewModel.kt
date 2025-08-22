package com.example.alarmapp.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.alarmapp.di.ServiceLocator
import com.example.alarmapp.model.Alarm
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.time.*

data class BannerState(
    val alarmId: String? = null,
    val label: String = "",
    val firedAt: Instant? = null
)

class AlarmViewModel : ViewModel() {
    private val repo = ServiceLocator.repo
    val alarms = repo.alarms.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    private val _banner = MutableStateFlow(BannerState())
    val banner = _banner.asStateFlow()

    fun createSample(now: Instant = Instant.now()) {
        viewModelScope.launch {
            val alarm = Alarm(label = "Wake up", time = LocalTime.now().plusMinutes(1))
            ServiceLocator.repo.upsert(alarm)
        }
    }

    fun triggerBannerFor(id: String, label: String = "Alarm") {
        _banner.value = BannerState(alarmId = id, label = label, firedAt = Instant.now())
    }

    fun snooze() {
        val id = _banner.value.alarmId ?: return
        viewModelScope.launch {
            ServiceLocator.repo.snooze(id, now = Instant.now())
            _banner.value = BannerState() // autoclear after snooze
        }
    }

    fun dismiss() {
        val id = _banner.value.alarmId ?: return
        viewModelScope.launch {
            ServiceLocator.repo.dismiss(id)
            _banner.value = BannerState()
        }
    }
}
