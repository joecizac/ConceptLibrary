package com.jozze.actual_expect

import platform.Foundation.NSUUID

/**
 * Platform UUID (actual - iOS).
 * 
 * Why: Uses Apple's NSUUID for generating unique identifiers.
 */
actual object PlatformUUID {
    actual fun generate(): String = NSUUID().UUIDString()
}
