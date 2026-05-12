package com.jozze.actual_expect

/**
 * Platform Storage (actual - Android).
 * 
 * Why: In a real Android application, this would use `SharedPreferences`.
 * However, since accessing `SharedPreferences` requires an Android `Context`, 
 * and this module focuses on the 'expect/actual' mechanism, we use a simple
 * in-memory storage for demonstration.
 * 
 * In a production KMP app, you might pass the Context via a DI container
 * or use a library like `multiplatform-settings`.
 */
actual class PlatformStorage actual constructor() {
    private val mockPrefs = mutableMapOf<String, String>()

    actual fun putString(key: String, value: String) {
        mockPrefs[key] = value
    }

    actual fun getString(key: String): String? {
        return mockPrefs[key]
    }
}
