package com.jozze.flows

import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

/**
 * StateFlow vs SharedFlow in Live Sports Bidding Tracker.
 * 
 * - StateFlow: Represents a state (e.g., "Current Highest Bid"). 
 *   Always has a value, and new subscribers immediately get the latest value.
 * - SharedFlow: Represents an event (e.g., "Outbid Alert"). 
 *   Doesn't hold state, useful for broadcasting actions/notifications to multiple subscribers.
 */

class BiddingViewModel(private val scope: CoroutineScope) {
    
    // StateFlow: The current state of the bid. 
    // Why: When a user opens the app, they need to see the current price immediately.
    private val _currentBid = MutableStateFlow(0)
    val currentBid: StateFlow<Int> = _currentBid.asStateFlow()

    // SharedFlow: Alert when someone is outbid.
    // Why: This is a one-time notification. If the user joins later, they don't 
    // need to see an old outbid alert from 5 minutes ago.
    private val _outbidAlerts = MutableSharedFlow<String>(replay = 0)
    val outbidAlerts: SharedFlow<String> = _outbidAlerts.asSharedFlow()

    fun placeBid(newAmount: Int, user: String) {
        if (newAmount > _currentBid.value) {
            val oldBid = _currentBid.value
            _currentBid.value = newAmount
            
            // Broadcast that the previous highest bidder was outbid
            scope.launch {
                _outbidAlerts.emit("User $user just outbid the previous price of $$oldBid!")
            }
        }
    }
}

fun main() = runBlocking {
    val viewModel = BiddingViewModel(this)

    // Subscriber 1: UI updates (StateFlow)
    launch {
        viewModel.currentBid.collect { bid ->
            println("[UI] Current Bid Display: $$bid")
        }
    }

    // Subscriber 2: Push Notifications (SharedFlow)
    launch {
        viewModel.outbidAlerts.collect { alert ->
            println("[NOTIFICATION] $alert")
        }
    }

    delay(100)
    viewModel.placeBid(100, "Alice")
    delay(100)
    viewModel.placeBid(150, "Bob")
    
    // New subscriber joins late
    println("\n[SYSTEM] Charlie joined the auction late...")
    viewModel.currentBid.take(1).collect { bid ->
        println("[UI Charlie] Charlie sees current bid: $$bid")
    }
    
    delay(100)
    viewModel.placeBid(200, "Charlie")
    
    cancel() // Stop the simulation
}
