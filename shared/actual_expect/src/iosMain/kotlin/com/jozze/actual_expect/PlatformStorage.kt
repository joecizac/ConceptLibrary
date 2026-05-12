package com.jozze.actual_expect

import platform.Foundation.NSUserDefaults

/**
 * Platform Storage (actual - iOS).
 * 
 * Why: Uses NSUserDefaults, which is the standard way to store small 
 * amounts of data (like user preferences) on iOS.
 */
actual class PlatformStorage actual constructor() {
    private val userDefaults = NSUserDefaults.standardUserDefaults

    actual fun putString(key: String, value: String) {
        userDefaults.setObject(value, key)
    }

    actual fun getString(key: String): String? {
        return userDefaults.stringForKey(key) as? String
    }
}
