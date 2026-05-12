package com.jozze.kotlin_advanced

/**
 * Live Sports Bidding Tracker - Higher-Order Functions
 *
 * A higher-order function is a function that takes functions as parameters,
 * or returns a function.
 */

data class SportsEvent(val name: String, val currentScore: String)

class LiveTracker {

    /**
     * Higher-order function that executes a task with logging.
     * 'inline' keyword is used to reduce the memory overhead of lambdas
     * by copying the code of the function to the call site.
     */
    inline fun <T> traceEvent(eventName: String, action: () -> T): T {
        println("[START TRACE] $eventName")
        val startTime = System.currentTimeMillis()
        val result = action()
        val duration = System.currentTimeMillis() - startTime
        println("[END TRACE] $eventName completed in ${duration}ms")
        return result
    }

    /**
     * Lambda with receiver: (SportsEvent.() -> Unit)
     * This allows the lambda to access 'this' of SportsEvent.
     */
    fun monitorMatch(matchName: String, updateLogic: SportsEvent.() -> Unit) {
        val match = SportsEvent(matchName, "0-0")
        match.updateLogic()
    }
}

fun main() {
    val tracker = LiveTracker()

    // Using higher-order function with trailing lambda syntax
    val matchData = tracker.traceEvent("Fetch Live Score") {
        // Mocking network delay
        Thread.sleep(100)
        "Lakers vs Celtics: 102-98"
    }
    println("Fetched Data: $matchData")

    // Using lambda with receiver
    tracker.monitorMatch("Real Madrid vs Barcelona") {
        // We are in the context of SportsEvent here
        println("Match Status: $name current score is $currentScore")
        // Logic to simulate an update could go here
    }
}
