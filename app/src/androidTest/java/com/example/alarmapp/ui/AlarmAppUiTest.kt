package com.example.alarmapp.ui

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import com.example.alarmapp.MainActivity
import com.example.alarmapp.ui.pages.AlarmListPage
import com.google.common.truth.Truth.assertThat
import org.junit.Rule
import org.junit.Test

class AlarmAppUiTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun testSnoozeClearsBanner() {
        val page = AlarmListPage(composeRule)
        page.triggerTestAlarm()
        page.assertBannerVisible()
        page.tapSnooze()
        page.assertBannerGone()

        // (Optional) assert on repository state via a debug hook if needed
        assertThat(true).isTrue() // Placeholder Truth assert
    }
}
