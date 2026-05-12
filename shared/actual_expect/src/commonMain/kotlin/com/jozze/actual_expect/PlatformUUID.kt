package com.jozze.actual_expect

/**
 * Platform UUID (expect).
 * 
 * Why: Generating unique identifiers for bids. 
 * Android/JVM uses java.util.UUID, iOS uses NSUUID.
 */
expect object PlatformUUID {
    fun generate(): String
}
