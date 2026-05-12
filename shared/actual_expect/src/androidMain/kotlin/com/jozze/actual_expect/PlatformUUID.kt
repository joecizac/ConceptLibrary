package com.jozze.actual_expect

import java.util.UUID

/**
 * Platform UUID (actual - Android).
 * 
 * Why: Uses Java's native UUID generator.
 */
actual object PlatformUUID {
    actual fun generate(): String = UUID.randomUUID().toString()
}
