package com.jozze.kotlin_advanced

/**
 * Live Sports Bidding Tracker - Sealed Classes and Exhaustive When
 *
 * Sealed classes represent restricted class hierarchies that provide
 * more control over inheritance. Combined with 'when', they allow
 * for exhaustive compile-time checks.
 */

sealed class BidResult {
    data class Success(val transactionId: String, val amount: Double) : BidResult()
    data class Error(val message: String, val errorCode: Int) : BidResult()
    object InsufficientFunds : BidResult()
    object EventClosed : BidResult()
}

class BidProcessor {

    /**
     * Why: Using a sealed class ensures that we handle ALL possible outcomes.
     * The compiler will complain if a case is missing, preventing bugs.
     */
    fun handleResult(result: BidResult) {
        when (result) {
            is BidResult.Success -> {
                println("Bid placed successfully! ID: ${result.transactionId}, Amount: ${result.amount}")
            }
            is BidResult.Error -> {
                println("Critical Error: ${result.message} (Code: ${result.errorCode})")
            }
            BidResult.InsufficientFunds -> {
                println("User has insufficient funds. Prompt for top-up.")
            }
            BidResult.EventClosed -> {
                println("The betting window for this event is closed.")
            }
            // No 'else' branch needed because BidResult is sealed!
        }
    }
}

fun main() {
    val processor = BidProcessor()

    val results = listOf(
        BidResult.Success("TXN_101", 50.0),
        BidResult.InsufficientFunds,
        BidResult.EventClosed,
        BidResult.Error("Network Timeout", 503)
    )

    results.forEach { processor.handleResult(it) }
}
