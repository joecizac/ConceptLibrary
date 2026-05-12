package shared.mma

import kotlinx.coroutines.delay
import java.util.UUID

/**
 * Strict separation of Public Interfaces from Internal Implementations.
 *
 * This file demonstrates using the 'internal' modifier and factory methods
 * to hide implementation details from consumers of the module.
 *
 * Why: Encapsulation ensures that consumers only depend on the public API,
 * allowing the internal implementation to change without breaking client code.
 */

// --- Public API ---

/**
 * Public interface for the Bidding Service.
 */
interface BiddingService {
    suspend fun placeBid(amount: Double): String
    suspend fun getHighestBid(): Double

    companion object {
        /**
         * Factory method to create an instance of [BiddingService].
         * The actual implementation is hidden.
         */
        fun create(eventId: String): BiddingService {
            return BiddingServiceImpl(eventId)
        }
    }
}

// --- Internal Implementation ---

/**
 * Internal implementation of [BiddingService].
 * Marked as 'internal' so it's not accessible outside this module.
 */
internal class BiddingServiceImpl(private val eventId: String) : BiddingService {
    private var currentHighestBid: Double = 100.0 // Mock initial value

    override suspend fun placeBid(amount: Double): String {
        delay(200) // Mock network latency
        if (amount > currentHighestBid) {
            currentHighestBid = amount
            return "SUCCESS: Bid of $amount placed for event $eventId (BidID: ${UUID.randomUUID()})"
        }
        return "FAILURE: Bid too low"
    }

    override suspend fun getHighestBid(): Double {
        delay(100)
        return currentHighestBid
    }
}

/**
 * Another internal component used by the implementation.
 */
internal class BidValidator {
    fun isValid(amount: Double): Boolean = amount > 0
}
