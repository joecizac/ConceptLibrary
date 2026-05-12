package com.jozze.kotlin_basic

import java.util.Locale

/**
 * Live Sports Bidding Tracker - Extension Functions
 *
 * Extension functions allow adding new functionality to existing classes
 * without inheriting from them.
 */

// A simple domain model
data class SportsMatch(val teamA: String, val teamB: String, val scoreA: Int, val scoreB: Int)

/**
 * Extension function on SportsMatch to format the score line.
 * Why: Keeps the data class clean and encapsulates formatting logic separately.
 */
fun SportsMatch.formatScore(): String {
    return "$teamA $scoreA - $scoreB $teamB"
}

/**
 * Extension function on Double to format it as a currency string.
 * Why: Provides a convenient way to represent financial data across the app.
 */
fun Double.toCurrency(currencyCode: String = "USD"): String {
    return String.format(Locale.US, "%.2f %s", this, currencyCode)
}

/**
 * Extension property on String to check if it's a valid ID format.
 * Why: Enhances the String class with domain-specific validation.
 */
val String.isValidId: Boolean
    get() = this.startsWith("ID_") && this.length > 5

fun main() {
    val match = SportsMatch("Lakers", "Celtics", 102, 98)
    println("Current Score: ${match.formatScore()}")

    val bidAmount = 250.75
    println("Bid Amount: ${bidAmount.toCurrency()}")
    println("Bid Amount (EUR): ${bidAmount.toCurrency("EUR")}")

    val eventId = "ID_MATCH_999"
    if (eventId.isValidId) {
        println("Event ID is valid.")
    } else {
        println("Invalid Event ID.")
    }
}
