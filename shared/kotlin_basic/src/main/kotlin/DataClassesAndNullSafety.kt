package com.jozze.kotlin_basic

/**
 * Live Sports Bidding Tracker - Data Classes and Null Safety
 *
 * Data classes are used to hold data. The compiler automatically derives
 * equals(), hashCode(), toString(), and copy() functions.
 *
 * Kotlin's type system is aimed at eliminating NullPointerException.
 * Types are non-nullable by default.
 */

// Data class representing a sports event
data class SportEvent(
    val id: String,
    val name: String,
    val odds: Double?, // Nullable: Odds might not be available yet
    val status: EventStatus = EventStatus.UPCOMING
)

enum class EventStatus {
    UPCOMING, LIVE, FINISHED
}

// Data class representing a Bid
data class Bid(
    val bidId: String,
    val userId: String,
    val amount: Double,
    val eventId: String,
    val note: String? = null // Optional note from the user
)

class BiddingService {

    /**
     * Demonstrates null safety features:
     * - Safe call (?.)
     * - Elvis operator (?:)
     * - Not-null assertion (!!) -> Use sparingly!
     */
    fun processBid(event: SportEvent?, bid: Bid) {
        // Safe call: eventName will be null if event is null
        val eventName = event?.name
        println("Processing bid for event: ${eventName ?: "Unknown Event"}")

        // Elvis operator: provide a default value if odds are null
        val currentOdds = event?.odds ?: 1.0
        println("Current odds: $currentOdds")

        if (event != null && event.status == EventStatus.LIVE) {
            val payout = bid.amount * currentOdds
            println("Potential payout for user ${bid.userId}: $payout")
        } else {
            println("Event is not live. Bid queued.")
        }

        // Safe call for nullable note
        bid.note?.let {
            println("User note: $it")
        }
    }
}

fun main() {
    val service = BiddingService()

    val event1 = SportEvent("1", "Super Bowl LVIII", 1.5, EventStatus.LIVE)
    val bid1 = Bid("b1", "user_99", 100.0, "1", "Going big on this one!")

    service.processBid(event1, bid1)

    val event2 = SportEvent("2", "Wimbledon Final", null, EventStatus.UPCOMING)
    val bid2 = Bid("b2", "user_100", 50.0, "2")

    service.processBid(event2, bid2)

    // Demonstrating copy()
    val event3 = event1.copy(id = "3", name = "Updated Super Bowl")
    println("Copied event: $event3")
}
