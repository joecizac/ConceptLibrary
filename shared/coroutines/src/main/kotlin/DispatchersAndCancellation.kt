package com.jozze.coroutines

import kotlinx.coroutines.*

/**
 * Live Sports Bidding Tracker - Dispatchers and Cancellation
 *
 * Dispatchers determine which thread the coroutine runs on.
 * Cancellation is cooperative in Kotlin Coroutines.
 */

class DataSyncManager {

    /**
     * Why: Using withContext(Dispatchers.IO) ensures that blocking network/DB
     * operations don't freeze the main/UI thread.
     */
    suspend fun downloadLatestStats() = withContext(Dispatchers.IO) {
        println("Downloading stats on thread: ${Thread.currentThread().name}")
        delay(1500)
        println("Download complete.")
    }

    /**
     * Why: Coroutines must check for cancellation frequently (cooperative cancellation).
     * If a user leaves the screen, we should stop long-running calculations.
     */
    suspend fun performHeavyCalculation() = withContext(Dispatchers.Default) {
        println("Starting heavy calculation on: ${Thread.currentThread().name}")
        var i = 0
        while (i < 5 && isActive) { // Checking isActive for cancellation
            println("Calculating part $i...")
            delay(500)
            i++
        }
        if (!isActive) {
            println("Calculation was cancelled!")
        } else {
            println("Calculation finished.")
        }
    }
}

fun main() = runBlocking {
    val manager = DataSyncManager()

    // 1. Dispatchers Demo
    manager.downloadLatestStats()

    // 2. Cancellation Demo
    println("\nStarting calculation that will be cancelled...")
    val job = launch {
        manager.performHeavyCalculation()
    }
    
    delay(1200) // Let it run for a bit
    println("User navigated away. Cancelling job...")
    job.cancelAndJoin()
    println("Main finished.")
}
