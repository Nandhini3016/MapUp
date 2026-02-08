package com.example.mapup.ui


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mapup.data.local.entity.TrackingSessionEntity
import com.example.mapup.repository.TrackingRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

class SessionHistoryViewModel @Inject constructor(
    repository: TrackingRepository
) : ViewModel() {

    val sessions: StateFlow<List<TrackingSessionEntity>> =
        repository.getAllSessions()
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = emptyList()
            )
}
