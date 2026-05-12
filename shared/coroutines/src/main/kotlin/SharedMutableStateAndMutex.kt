package com.jozze.coroutines

import kotlinx.coroutines.*
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import java.util.concurrent.atomic.AtomicInteger

/**
 * Shared Mutable State and Mutex in Live Sports Bidding Tracker.
 * 
 * In a high-concurrency bidding system, multiple coroutines might try to update the same 
 * state (e.g., the current highest bid or total bid count) simultaneously.
 * This demonstrates how to handle shared mutable state safely.
 */

// A simple counter for total bids received across all matches.
// AtomicInteger is thread-safe for simple operations but doesn't handle complex logic.
val totalBidsReceived = AtomicInteger(0)

class AuctionState(val itemName: String) {
    private var currentHighestBid = 0
    private val mutex = Mutex()

    /**
     * Mutex (Mutual Exclusion) ensures that only one coroutine can execute the 
     * protected block of code at a time. This is "cooperative" multitasking.
     * 
     * Why: If two users bid $100 and $105 at the exact same microsecond, 
     * without synchronization, the $100 bid might overwrite the $105 bid if 
     * the read/write operations interleave.
     */
    suspend fun placeBid(amount: Int, bidder: String) {
        mutex.withLock {
            if (amount > currentHighestBid) {
                println("Auction '$itemName': $bidder placed a bid of $$amount (previous: $$currentHighestBid)")
                currentHighestBid = amount
            } else {
                println("Auction '$itemName': Bid from $bidder ($$amount) rejected. Too low.")
            }
        }
        totalBidsReceived.incrementAndGet()
    }

    fun getHighestBid() = currentHighestBid
}

suspend fun runBiddingSimulation() = coroutineScope {
    val auction = AuctionState("Signed Messi Jersey")
    
    // Simulate 1000 fast-paced bids from different coroutines
    val bidders = listOf("Alice", "Bob", "Charlie", "Dave", "Eve")
    
    val jobs = List(100) { i ->
        launch(Dispatchers.Default) {
            val bidder = bidders.random()
            val amount = (i * 10) + (1..10).random()
            auction.placeBid(amount, bidder)
        }
    }
    
    jobs.joinAll()
    println("Final Highest Bid: $${auction.getHighestBid()}")
    println("Total Bids Tracked: ${totalBidsReceived.get()}")
}

fun main() = runBlocking {
    runBiddingSimulation()
}
