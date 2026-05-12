package com.jozze.kotlin_basic

/**
 * Live Sports Bidding Tracker - Collections and Sequences
 *
 * Kotlin provides a rich set of collection types and functional operators.
 * Sequences are used for lazy evaluation of large datasets.
 */

data class Bet(val id: Int, val amount: Double, val type: String)

fun main() {
    val bets = listOf(
        Bet(1, 10.0, "SINGLE"),
        Bet(2, 100.0, "COMBO"),
        Bet(3, 50.0, "SINGLE"),
        Bet(4, 250.0, "LIVE"),
        Bet(5, 15.0, "SINGLE")
    )

    /**
     * Standard Collection Processing (Eager)
     * Each step creates a new intermediate list.
     */
    println("--- Eager Processing ---")
    val largeSingleBets = bets
        .filter { it.type == "SINGLE" }
        .filter { it.amount > 20 }
        .map { it.amount * 1.1 } // Apply 10% bonus
    
    println("Calculated bonus payouts: $largeSingleBets")

    /**
     * Sequence Processing (Lazy)
     * No intermediate collections are created. Better for large datasets or chains of operations.
     */
    println("\n--- Lazy Processing (Sequences) ---")
    val processedBetsSequence = bets.asSequence()
        .filter { 
            println("Filtering by type: $it")
            it.type == "SINGLE" 
        }
        .map { 
            println("Mapping amount: $it")
            it.amount * 1.1 
        }
    
    println("Sequence created, but not yet evaluated.")
    
    // Evaluation happens here
    val result = processedBetsSequence.toList()
    println("Final result from sequence: $result")

    /**
     * Maps for quick lookup
     */
    val betMap = bets.associateBy { it.id }
    val bet2 = betMap[2]
    println("\nLooked up bet #2: $bet2")

    /**
     * Grouping
     */
    val betsByType = bets.groupBy { it.type }
    println("\nBets grouped by type: $betsByType")
}
