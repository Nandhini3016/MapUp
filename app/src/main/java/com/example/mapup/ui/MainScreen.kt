package com.example.mapup.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    sessionHistoryViewModel: SessionHistoryViewModel,
    onStartTracking: () -> Unit,
    onStopTracking: () -> Unit
) {
    var selectedTab by remember { mutableStateOf(0) }

    val tabs = listOf("Track", "History")

    Scaffold(
        topBar = {
            Column {
                TopAppBar(
                    title = { Text("MapUp GPS Tracker") }
                )
                TabRow(selectedTabIndex = selectedTab) {
                    tabs.forEachIndexed { index, title ->
                        Tab(
                            selected = selectedTab == index,
                            onClick = { selectedTab = index },
                            text = { Text(title) }
                        )
                    }
                }
            }
        }
    ) { padding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            when (selectedTab) {
                0 -> TrackingScreen(
                    onStartClick = onStartTracking,
                    onStopClick = onStopTracking
                )

                1 -> SessionHistoryScreen(
                    viewModel = sessionHistoryViewModel,
                    onSessionClick = { sessionId ->
                        // TODO: Navigate to Session Details screen
                    }
                )
            }
        }
    }
}
