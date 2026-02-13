package com.example.fitpro.utils

import android.util.Log
import java.text.SimpleDateFormat
import java.util.*

object Logger {
    private const val TAG = "InstaMeds"

    data class EventLog(
        val eventType: String,
        val traceId: String,
        val timestamp: String,
        val status: String,
        val metadata: Map<String, Any> = emptyMap()
    )

    fun logEvent(
        eventType: String,
        status: String = "SUCCESS",
        metadata: Map<String, Any> = emptyMap()
    ) {
        val traceId = UUID.randomUUID().toString()
        val timestamp = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.getDefault()).format(Date())

        val event = EventLog(
            eventType = eventType,
            traceId = traceId,
            timestamp = timestamp,
            status = status,
            metadata = metadata
        )

        // Log to console (in production, send to analytics/backend)
        Log.d(TAG, "Event: ${event.eventType}, TraceID: ${event.traceId}, Status: ${event.status}")

        // In production, this would be sent to:
        // - customer_event_log table
        // - Analytics service
        // - Backend logging system
    }

    fun logError(error: String, throwable: Throwable? = null) {
        Log.e(TAG, error, throwable)
    }

    fun logInfo(message: String) {
        Log.i(TAG, message)
    }

    fun logDebug(message: String) {
        Log.d(TAG, message)
    }
}

