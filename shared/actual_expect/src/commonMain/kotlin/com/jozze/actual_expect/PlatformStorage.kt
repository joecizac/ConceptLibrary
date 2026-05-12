package com.jozze.actual_expect

/**
 * Platform Storage (expect).
 * 
 * Why: Simple key-value storage for user preferences (e.g., "Notification Enabled").
 * Android uses SharedPreferences, iOS uses NSUserDefaults.
 */
expect class PlatformStorage() {
    fun putString(key: String, value: String)
    fun getString(key: String): String?
}
