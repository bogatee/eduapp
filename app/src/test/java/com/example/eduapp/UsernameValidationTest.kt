package com.example.eduapp

import org.junit.Assert.*
import org.junit.Test

class UsernameValidationTest {

    @Test
    fun testValidUsername() {
        // This function checks if username is valid
        fun isValidUsername(name: String): Boolean {
            return name.isNotBlank() && name.length >= 3
        }

        // Test valid usernames (should return TRUE)
        assertTrue(isValidUsername("John"))
        assertTrue(isValidUsername("Alice"))
        assertTrue(isValidUsername("Bob"))

        // Test invalid usernames (should return FALSE)
        assertFalse(isValidUsername(""))      // Empty string
        assertFalse(isValidUsername("   "))   // Only spaces
        assertFalse(isValidUsername("Jo"))    // Too short (less than 3 characters)
        assertFalse(isValidUsername("A"))     // Single character
    }

    @Test
    fun testUsernameCannotBeBlank() {
        fun isNotBlank(name: String): Boolean {
            return name.isNotBlank()
        }

        assertTrue(isNotBlank("John"))
        assertFalse(isNotBlank(""))
        assertFalse(isNotBlank("   "))
    }

    @Test
    fun testUsernameMinimumLength() {
        fun hasMinimumLength(name: String): Boolean {
            return name.length >= 3
        }

        assertTrue(hasMinimumLength("abc"))
        assertTrue(hasMinimumLength("John123"))
        assertFalse(hasMinimumLength("ab"))
        assertFalse(hasMinimumLength(""))
    }
}