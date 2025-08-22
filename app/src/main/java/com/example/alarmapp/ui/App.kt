package com.example.alarmapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.alarmapp.model.Alarm

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AlarmApp(viewModel: AlarmViewModel) {
    val alarms by viewModel.alarms.collectAsState()
    val banner by viewModel.banner.collectAsState()

    Scaffold(
        topBar = { TopAppBar(title = { Text("AlarmApp") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = { viewModel.createSample() }) {
                Text("+")
            }
        }
    ) { padding ->
        Column(Modifier.padding(padding)) {

            if (banner.alarmId != null) {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("alarm-banner")
                ) {
                    Row(Modifier.padding(12.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(
                            banner.label,
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            modifier = Modifier.weight(1f)
                        )
                        TextButton(onClick = { viewModel.snooze() }, modifier = Modifier.testTag("btn-snooze")) {
                            Text("Snooze")
                        }
                        TextButton(onClick = { viewModel.dismiss() }, modifier = Modifier.testTag("btn-dismiss")) {
                            Text("Dismiss")
                        }
                    }
                }
                Spacer(Modifier.height(8.dp))
            }

            LazyColumn(Modifier.fillMaxSize()) {
                items(alarms) { alarm ->
                    AlarmRow(alarm)
                }
            }

            // Test hook: trigger first alarm
            Button(
                onClick = {
                    alarms.firstOrNull()?.let { viewModel.triggerBannerFor(it.id, it.label.ifEmpty { "Alarm" }) }
                },
                modifier = Modifier
                    .padding(16.dp)
                    .testTag("test-trigger")
            ) {
                Text("Trigger Test Alarm")
            }
        }
    }
}

@Composable
private fun AlarmRow(alarm: Alarm) {
    ListItem(
        headlineContent = { Text(alarm.label.ifEmpty { "Alarm" }) },
        supportingContent = { Text("${alarm.time} • snooze ${alarm.snoozeMinutes}m • autoclear ${alarm.autoClearMinutes}m") }
    )
    Divider()
}
