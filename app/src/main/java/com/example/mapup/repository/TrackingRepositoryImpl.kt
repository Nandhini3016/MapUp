package com.example.mapup.repository

import com.example.mapup.data.local.dao.TrackingDao
import com.example.mapup.data.local.entity.TrackPointEntity
import com.example.mapup.data.local.entity.TrackingSessionEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class TrackingRepositoryImpl @Inject constructor(
    private val dao: TrackingDao
) : TrackingRepository {

    override suspend fun startNewSession(): Long {
        val session = TrackingSessionEntity(
            startTime = System.currentTimeMillis()
        )
        return dao.insertSession(session)
    }

    override suspend fun endSession(session: TrackingSessionEntity) {
        dao.updateSession(session)
    }

    override suspend fun insertTrackPoint(point: TrackPointEntity) {
        dao.insertTrackPoint(point)
    }

    override fun getAllSessions(): Flow<List<TrackingSessionEntity>> {
        return dao.getAllSessions()
    }

    override suspend fun getSessionById(id: Long): TrackingSessionEntity? {
        return dao.getSessionById(id)
    }

    override fun getTrackPoints(sessionId: Long): Flow<List<TrackPointEntity>> {
        return dao.getTrackPointsForSession(sessionId)
    }
}
