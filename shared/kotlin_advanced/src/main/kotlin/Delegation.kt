package com.jozze.kotlin_advanced

import kotlin.properties.Delegates

/**
 * Live Sports Bidding Tracker - Delegation
 *
 * Delegation allows one object to delegate its responsibilities to another.
 * Kotlin supports both class delegation and property delegation.
 */

// --- Class Delegation ---

interface OddsProvider {
    fun fetchLatestOdds(eventId: String): Double
}

class ApiOddsProvider : OddsProvider {
    override fun fetchLatestOdds(eventId: String): Double {
        println("Fetching odds from Remote API for $eventId...")
        return 1.85
    }
}

/**
 * LiveBiddingSystem delegates its OddsProvider implementation to 'provider'.
 * Why: Allows composing behavior without deep inheritance hierarchies.
 */
class LiveBiddingSystem(provider: OddsProvider) : OddsProvider by provider {
    fun placeBid(eventId: String, amount: Double) {
        val currentOdds = fetchLatestOdds(eventId) // Calls the delegated provider
        println("Placing bid of $amount at odds $currentOdds on $eventId")
    }
}

// --- Property Delegation ---

class UserWallet {
    /**
     * Lazy delegation: Value is computed only upon first access.
     * Why: Useful for expensive initialization or resources that might not be used.
     */
    val encryptionKey: String by lazy {
        println("Generating complex encryption key...")
        "SECRET_KEY_${System.currentTimeMillis()}"
    }

    /**
     * Observable delegation: Executes a callback whenever the value changes.
     * Why: Perfect for UI updates or logging state transitions.
     */
    var balance: Double by Delegates.observable(0.0) { prop, old, new ->
        println("Wallet balance changed: ${prop.name} from $old to $new")
        if (new < 0) println("WARNING: Balance is negative!")
    }
}

fun main() {
    // Demo Class Delegation
    val remoteProvider = ApiOddsProvider()
    val biddingSystem = LiveBiddingSystem(remoteProvider)
    biddingSystem.placeBid("EVENT_A", 100.0)

    // Demo Property Delegation
    val wallet = UserWallet()
    println("Encryption key is not yet generated.")
    println("Accessing key: ${wallet.encryptionKey}")
    
    wallet.balance = 50.0
    wallet.balance = 150.0
    wallet.balance = -10.0
}
