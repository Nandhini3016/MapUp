package com.example.mapup.repository


import com.example.mapup.data.local.entity.TrackPointEntity
import com.example.mapup.data.local.entity.TrackingSessionEntity
import kotlinx.coroutines.flow.Flow

interface TrackingRepository {

    suspend fun startNewSession(): Long

    suspend fun endSession(session: TrackingSessionEntity)

    suspend fun insertTrackPoint(point: TrackPointEntity)

    fun getAllSessions(): Flow<List<TrackingSessionEntity>>

    suspend fun getSessionById(id: Long): TrackingSessionEntity?

    fun getTrackPoints(sessionId: Long): Flow<List<TrackPointEntity>>
}
