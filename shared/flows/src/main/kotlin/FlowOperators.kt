package com.jozze.flows

import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

/**
 * Flow Operators in Live Sports Bidding Tracker.
 * 
 * Demonstrates combining different data streams to create a rich UI model.
 */

data class Player(val id: String, val name: String, val performanceScore: Int)
data class Bid(val playerId: String, val amount: Int)

fun main() = runBlocking {
    
    // Stream 1: Real-time Player Stats updates
    val playersFlow = flow {
        val players = listOf(
            Player("1", "Lionel Messi", 98),
            Player("2", "Cristiano Ronaldo", 95)
        )
        while(true) {
            emit(players)
            delay(2000) // Update every 2 seconds
        }
    }

    // Stream 2: Real-time Bids for these players
    val bidsFlow = flow {
        var messiBid = 1000
        var ronaldoBid = 900
        while(true) {
            messiBid += (10..50).random()
            ronaldoBid += (10..50).random()
            emit(mapOf("1" to messiBid, "2" to ronaldoBid))
            delay(800) // Bids come in faster than stat updates
        }
    }

    /**
     * combine: Merges flows and emits a new value whenever ANY of the flows emit.
     * 
     * Why: We want the UI to update if the player's score changes OR if a new bid arrives.
     * This ensures the user always sees the most recent data from both sources.
     */
    println("--- Testing 'combine' ---")
    val dashboardFlow = playersFlow.combine(bidsFlow) { players, bids ->
        players.map { player ->
            "${player.name} (Score: ${player.performanceScore}) -> Current Bid: $${bids[player.id]}"
        }
    }

    val dashboardJob = launch {
        dashboardFlow.take(5).collect { dashboard ->
            println("Dashboard Update: $dashboard")
        }
    }
    dashboardJob.join()

    /**
     * zip: Pairs values from two flows. It waits for both flows to emit a value before producing a pair.
     * 
     * Why: Useful when you need a 1-to-1 mapping, like matching a specific system 
     * event with a specific user confirmation event.
     */
    println("\n--- Testing 'zip' ---")
    val eventFlow = flowOf("Goal Scored", "Yellow Card", "Match End")
    val timestampFlow = flowOf("10:01", "10:15", "10:45")
    
    eventFlow.zip(timestampFlow) { event, time ->
        "[$time] Event: $event"
    }.collect {
        println(it)
    }
}
