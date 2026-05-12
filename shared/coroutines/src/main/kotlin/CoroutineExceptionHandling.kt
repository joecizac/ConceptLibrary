package com.jozze.coroutines

import kotlinx.coroutines.*

/**
 * Live Sports Bidding Tracker - Coroutine Exception Handling
 *
 * Handling exceptions in coroutines depends on whether the coroutine
 * was started with 'launch' or 'async'.
 */

class NetworkBiddingService {

    /**
     * Why: 'supervisorScope' ensures that a failure in one child coroutine
     * does not cancel the other siblings or the parent.
     * Perfect for multiple independent network requests.
     */
    suspend fun fetchIndependentData() = supervisorScope {
        val job1 = launch {
            println("Fetching user profile...")
            delay(500)
            println("User profile fetched.")
        }

        val job2 = launch {
            println("Fetching critical odds (this will fail)...")
            delay(300)
            throw RuntimeException("Network Error fetching odds!")
        }

        val job3 = launch {
            println("Fetching global news...")
            delay(700)
            println("Global news fetched.")
        }

        joinAll(job1, job2, job3)
    }

    /**
     * Why: CoroutineExceptionHandler is used for global/top-level exception
     * handling for 'launch' coroutines that aren't caught otherwise.
     */
    val exceptionHandler = CoroutineExceptionHandler { _, exception ->
        println("Caught globally: ${exception.message}")
    }

    fun startRiskyProcess() = CoroutineScope(Dispatchers.Default + exceptionHandler).launch {
        println("Starting risky background process...")
        delay(200)
        throw IllegalStateException("Unexpected state in bidding engine!")
    }
}

fun main() = runBlocking {
    val service = NetworkBiddingService()

    println("--- SupervisorScope Demo ---")
    try {
        service.fetchIndependentData()
    } catch (e: Exception) {
        println("Caught in main: ${e.message}")
    }
    
    delay(1000)

    println("\n--- CoroutineExceptionHandler Demo ---")
    service.startRiskyProcess().join()
    
    println("Main finished gracefully.")
}
