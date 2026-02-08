package com.example.mapup.util

import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.Priority

object LocationUtils {

    fun createLocationRequest(): LocationRequest {
        return LocationRequest.Builder(
            Priority.PRIORITY_HIGH_ACCURACY, 5000L // 5
        )
            .setMinUpdateDistanceMeters(5f) // 5 meters
            .build()
    }
}