package com.visionquest.core.util

import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/**
 * Unit tests for ValidationUtils
 */
class ValidationUtilsTest {
    
    @Test
    fun testIsValidEmail_ValidEmail() {
        assertTrue(ValidationUtils.isValidEmail("test@example.com"))
    }
    
    @Test
    fun testIsValidEmail_InvalidEmail() {
        assertEquals(ValidationUtils.isValidEmail("invalid_email"), false)
    }
    
    @Test
    fun testIsValidName_ValidName() {
        assertTrue(ValidationUtils.isValidName("John Doe"))
    }
    
    @Test
    fun testIsValidName_ShortName() {
        assertEquals(ValidationUtils.isValidName("A"), false)
    }
    
    @Test
    fun testIsValidScore_ValidScore() {
        assertTrue(ValidationUtils.isValidScore(500))
    }
    
    @Test
    fun testIsValidScore_InvalidScore() {
        assertEquals(ValidationUtils.isValidScore(1001), false)
    }
    
    @Test
    fun testIsValidAccuracy_ValidAccuracy() {
        assertTrue(ValidationUtils.isValidAccuracy(85.5))
    }
    
    @Test
    fun testIsValidAccuracy_InvalidAccuracy() {
        assertEquals(ValidationUtils.isValidAccuracy(150.0), false)
    }
    
    @Test
    fun testIsValidLevel_ValidLevel() {
        assertTrue(ValidationUtils.isValidLevel(5))
    }
    
    @Test
    fun testIsValidLevel_InvalidLevel() {
        assertEquals(ValidationUtils.isValidLevel(0), false)
    }
}
