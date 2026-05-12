package shared.mma

import kotlinx.coroutines.delay

/**
 * Clean Architecture Layers for the Live Sports Bidding Tracker.
 *
 * This file demonstrates the separation of concerns by defining Domain entities,
 * Repository interfaces, and Interactors (Use Cases).
 *
 * Why: Separation of concerns allows the business logic to remain independent of
 * external frameworks (like DB or UI), making the code testable and maintainable.
 */

// --- Domain Layer (Entities) ---

data class Bid(
    val id: String,
    val userId: String,
    val amount: Double,
    val timestamp: Long
)

data class SportEvent(
    val id: String,
    val name: String,
    val currentHighestBid: Double,
    val status: EventStatus
)

enum class EventStatus {
    OPEN, CLOSED, PENDING
}

// --- Domain Layer (Repository Interfaces) ---

/**
 * Interface defining how to interact with Bid data.
 * Implementation will be in the Data layer.
 */
interface BidRepository {
    suspend fun placeBid(eventId: String, userId: String, amount: Double): Result<Bid>
    suspend fun getBidsForEvent(eventId: String): List<Bid>
}

/**
 * Interface defining how to interact with Event data.
 */
interface EventRepository {
    suspend fun getEvent(eventId: String): SportEvent?
    suspend fun updateEventStatus(eventId: String, status: EventStatus)
}

// --- Use Case Layer (Interactors) ---

/**
 * Interactor for placing a bid on a sports event.
 * Contains business rules (e.g., checking if the bid is higher than current).
 */
class PlaceBidInteractor(
    private val bidRepository: BidRepository,
    private val eventRepository: EventRepository
) {
    suspend fun execute(eventId: String, userId: String, amount: Double): Result<Bid> {
        // Mocking some processing time
        delay(500)

        val event = eventRepository.getEvent(eventId) ?: return Result.failure(Exception("Event not found"))

        if (event.status != EventStatus.OPEN) {
            return Result.failure(Exception("Bidding is closed for this event"))
        }

        if (amount <= event.currentHighestBid) {
            return Result.failure(Exception("Bid must be higher than current highest bid"))
        }

        return bidRepository.placeBid(eventId, userId, amount)
    }
}

/**
 * Interactor for retrieving the status of an event.
 */
class GetEventStatusInteractor(
    private val eventRepository: EventRepository
) {
    suspend fun execute(eventId: String): SportEvent? {
        delay(300) // Mocking network/DB delay
        return eventRepository.getEvent(eventId)
    }
}
