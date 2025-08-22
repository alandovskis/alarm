package com.example.alarmapp.di

import com.example.alarmapp.data.AlarmRepository
import com.example.alarmapp.data.InMemoryAlarmRepository

object ServiceLocator {
    val repo: AlarmRepository by lazy { InMemoryAlarmRepository() }
}
