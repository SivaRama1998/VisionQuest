package com.visionquest.core.util

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Utility functions for date and time operations
 */
object DateTimeUtils {
    
    private val dateFormat = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
    private val timeFormat = SimpleDateFormat("HH:mm", Locale.getDefault())
    private val fullFormat = SimpleDateFormat("MMM dd, yyyy HH:mm", Locale.getDefault())
    
    fun formatDate(timeInMillis: Long): String {
        return dateFormat.format(Date(timeInMillis))
    }
    
    fun formatTime(timeInMillis: Long): String {
        return timeFormat.format(Date(timeInMillis))
    }
    
    fun formatDateTime(timeInMillis: Long): String {
        return fullFormat.format(Date(timeInMillis))
    }
    
    fun getDaysDifference(timeInMillis: Long): Int {
        val now = System.currentTimeMillis()
        val diff = now - timeInMillis
        return (diff / (1000 * 60 * 60 * 24)).toInt()
    }
    
    fun formatDuration(milliseconds: Long): String {
        val seconds = (milliseconds / 1000) % 60
        val minutes = (milliseconds / (1000 * 60)) % 60
        val hours = (milliseconds / (1000 * 60 * 60)) % 24
        
        return when {
            hours > 0 -> String.format("%dh %dm %ds", hours, minutes, seconds)
            minutes > 0 -> String.format("%dm %ds", minutes, seconds)
            else -> String.format("%ds", seconds)
        }
    }
    
    fun isToday(timeInMillis: Long): Boolean {
        return getDaysDifference(timeInMillis) == 0
    }
}
