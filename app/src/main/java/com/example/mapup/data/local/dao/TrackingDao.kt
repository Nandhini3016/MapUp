package com.example.mapup.data.local.dao

import androidx.room.*
import com.example.mapup.data.local.entity.TrackPointEntity
import com.example.mapup.data.local.entity.TrackingSessionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TrackingDao {

    // Session
    @Insert
    suspend fun insertSession(session: TrackingSessionEntity): Long

    @Update
    suspend fun updateSession(session: TrackingSessionEntity)

    @Query("SELECT * FROM tracking_sessions ORDER BY startTime DESC")
    fun getAllSessions(): Flow<List<TrackingSessionEntity>>

    @Query("SELECT * FROM tracking_sessions WHERE id = :id")
    suspend fun getSessionById(id: Long): TrackingSessionEntity?

    // Track points
    @Insert
    suspend fun insertTrackPoint(point: TrackPointEntity)

    @Query("SELECT * FROM track_points WHERE sessionId = :sessionId ORDER BY timestamp ASC")
    fun getTrackPointsForSession(sessionId: Long): Flow<List<TrackPointEntity>>
}
