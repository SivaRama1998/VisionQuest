package com.visionquest.core.util

import org.junit.Test
import kotlin.test.assertEquals

/**
 * Unit tests for DateTimeUtils
 */
class DateTimeUtilsTest {
    
    @Test
    fun testFormatDuration_Seconds() {
        val duration = 30000L // 30 seconds
        val formatted = DateTimeUtils.formatDuration(duration)
        assertEquals(formatted, "30s")
    }
    
    @Test
    fun testFormatDuration_Minutes() {
        val duration = 150000L // 2 minutes 30 seconds
        val formatted = DateTimeUtils.formatDuration(duration)
        assertEquals(formatted.contains("m"), true)
    }
    
    @Test
    fun testFormatDuration_Hours() {
        val duration = 3661000L // 1 hour 1 minute 1 second
        val formatted = DateTimeUtils.formatDuration(duration)
        assertEquals(formatted.contains("h"), true)
    }
    
    @Test
    fun testGetDaysDifference_Today() {
        val daysDiff = DateTimeUtils.getDaysDifference(System.currentTimeMillis())
        assertEquals(daysDiff, 0)
    }
    
    @Test
    fun testIsToday() {
        val isToday = DateTimeUtils.isToday(System.currentTimeMillis())
        assertEquals(isToday, true)
    }
}
