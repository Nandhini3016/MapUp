package com.example.mapup.service

import android.app.Service
import android.content.Intent
import android.location.Location
import android.os.IBinder
import android.util.Log
import com.example.mapup.MapUpApp
import com.example.mapup.data.local.entity.TrackPointEntity
import com.example.mapup.repository.TrackingRepository
import com.example.mapup.util.LocationUtils
import com.example.mapup.util.NotificationUtil
import com.google.android.gms.location.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

class LocationTrackingService : Service() {

    companion object {
        const val ACTION_START = "ACTION_START_TRACKING"
        const val ACTION_STOP = "ACTION_STOP_TRACKING"
        private const val NOTIFICATION_ID = 1001
        private const val TAG = "LocationService"
    }

    private lateinit var fusedLocationClient: FusedLocationProviderClient
    private lateinit var locationCallback: LocationCallback

    @Inject
    lateinit var repository: TrackingRepository

    private var currentSessionId: Long = -1L

    override fun onCreate() {
        super.onCreate()

        // 🔥 Inject dependencies
        (application as MapUpApp).appComponent.inject(this)

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)

        locationCallback = object : LocationCallback() {
            override fun onLocationResult(result: LocationResult) {
                super.onLocationResult(result)
                for (location in result.locations) {
                    onNewLocation(location)
                }
            }
        }
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            ACTION_START -> startTracking()
            ACTION_STOP -> stopTracking()
        }
        return START_STICKY
    }

    override fun onBind(intent: Intent?): IBinder? = null

    private fun startTracking() {
        Log.d(TAG, "startTracking called")

        NotificationUtil.createNotificationChannel(this)
        val notification = NotificationUtil.buildTrackingNotification(this)
        startForeground(NOTIFICATION_ID, notification)

        CoroutineScope(Dispatchers.IO).launch {
            currentSessionId = repository.startNewSession()
            Log.d(TAG, "New session started with id = $currentSessionId")
        }

        val request = LocationUtils.createLocationRequest()

        try {
            fusedLocationClient.requestLocationUpdates(
                request,
                locationCallback,
                mainLooper
            )
        } catch (e: SecurityException) {
            Log.e(TAG, "Location permission missing!", e)
        }
    }

    private fun stopTracking() {
        Log.d(TAG, "stopTracking called")

        fusedLocationClient.removeLocationUpdates(locationCallback)

        if (currentSessionId > 0) {
            val sessionIdToClose = currentSessionId
            CoroutineScope(Dispatchers.IO).launch {
                val session = repository.getSessionById(sessionIdToClose)
                if (session != null) {
                    val updatedSession = session.copy(
                        endTime = System.currentTimeMillis()
                    )
                    repository.endSession(updatedSession)
                }
            }
        }

        currentSessionId = -1L
        stopForeground(true)
        stopSelf()
    }

    private fun onNewLocation(location: Location) {
        Log.d(TAG, "New location: ${location.latitude}, ${location.longitude}")

        if (currentSessionId <= 0) return

        val point = TrackPointEntity(
            sessionId = currentSessionId,
            latitude = location.latitude,
            longitude = location.longitude,
            timestamp = System.currentTimeMillis()
        )

        CoroutineScope(Dispatchers.IO).launch {
            repository.insertTrackPoint(point)
        }
    }
}
