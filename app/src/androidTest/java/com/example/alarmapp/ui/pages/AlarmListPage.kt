package com.example.alarmapp.ui.pages

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.ComposeContentTestRule

class AlarmListPage(private val rule: ComposeContentTestRule) {
    fun triggerTestAlarm() {
        rule.onNodeWithTag("test-trigger").performClick()
    }
    fun tapSnooze() {
        rule.onNodeWithTag("btn-snooze").performClick()
    }
    fun assertBannerGone() {
        rule.onNodeWithTag("alarm-banner").assertDoesNotExist()
    }
    fun assertBannerVisible() {
        rule.onNodeWithTag("alarm-banner").assertIsDisplayed()
    }
}
