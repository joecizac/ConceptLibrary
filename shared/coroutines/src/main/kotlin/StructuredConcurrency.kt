package com.jozze.coroutines

import kotlinx.coroutines.*

/**
 * Live Sports Bidding Tracker - Structured Concurrency
 *
 * Structured concurrency ensures that new coroutines are launched in a specific
 * CoroutineScope which delimits the lifetime of the coroutine.
 */

class MatchUpdateService {

    /**
     * fetchMatchDetails demonstrates 'async' for parallel execution.
     * Why: We want to fetch both data points simultaneously to save time.
     */
    suspend fun fetchFullDashboard(matchId: String) = coroutineScope {
        println("Fetching dashboard for $matchId...")

        val scoreDeferred = async { fetchLiveScore(matchId) }
        val oddsDeferred = async { fetchCurrentOdds(matchId) }

        // await() pauses the coroutine until the result is available
        val score = scoreDeferred.await()
        val odds = oddsDeferred.await()

        println("Dashboard Ready: Score=$score, Odds=$odds")
    }

    private suspend fun fetchLiveScore(matchId: String): String {
        delay(1000) // Mocking network delay
        return "2-1"
    }

    private suspend fun fetchCurrentOdds(matchId: String): Double {
        delay(800) // Mocking network delay
        return 2.5
    }

    /**
     * processMultipleBids demonstrates 'launch' for fire-and-forget tasks.
     * Why: Placing bids can happen in the background without blocking the UI.
     */
    fun startBiddingProcess() = runBlocking {
        launch {
            println("Background Job 1: Updating live scores...")
            delay(500)
            println("Scores updated.")
        }

        launch {
            println("Background Job 2: Syncing user balance...")
            delay(300)
            println("Balance synced.")
        }

        println("Main coroutine continues...")
    }
}

fun main() = runBlocking {
    val service = MatchUpdateService()
    
    val startTime = System.currentTimeMillis()
    service.fetchFullDashboard("MATCH_001")
    val endTime = System.currentTimeMillis()
    
    println("Total time taken: ${endTime - startTime}ms (Expected ~1000ms due to parallel async)")
    
    service.startBiddingProcess()
}
