package com.jozze.flows

import kotlinx.coroutines.*
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.*

/**
 * CallbackFlow Integration in Live Sports Bidding Tracker.
 * 
 * Many legacy or 3rd-party libraries use callbacks (e.g., WebSockets, Sensor APIs).
 * callbackFlow allows us to convert these into clean, reactive Kotlin Flows.
 */

// Simulation of a 3rd-party WebSocket library
interface LegacyWebSocketListener {
    fun onPriceUpdate(price: Double)
    fun onError(ex: Exception)
    fun onClosed()
}

class LegacyBiddingSocket {
    private var listener: LegacyWebSocketListener? = null

    fun connect(listener: LegacyWebSocketListener) {
        this.listener = listener
        println("WebSocket: Connected to sports data server.")
    }

    fun disconnect() {
        listener?.onClosed()
        listener = null
        println("WebSocket: Disconnected.")
    }

    // Simulate incoming data
    fun simulatePriceUpdate(price: Double) {
        listener?.onPriceUpdate(price)
    }
}

/**
 * Why: callbackFlow provides a thread-safe way to bridge non-coroutine code with Flows.
 * It handles the creation of a channel and ensures resources are cleaned up.
 */
fun getLivePriceFlow(socket: LegacyBiddingSocket): Flow<Double> = callbackFlow {
    val callback = object : LegacyWebSocketListener {
        override fun onPriceUpdate(price: Double) {
            // send() is thread-safe. Use trySend() to avoid suspending inside a callback.
            trySend(price)
        }

        override fun onError(ex: Exception) {
            close(ex) // Close the flow with an exception
        }

        override fun onClosed() {
            close() // Close the flow normally
        }
    }

    socket.connect(callback)

    /**
     * awaitClose is CRITICAL. It keeps the flow active and provides a block
     * that runs when the flow is cancelled or closed.
     */
    awaitClose {
        socket.disconnect()
    }
}

fun main() = runBlocking {
    val socket = LegacyBiddingSocket()
    
    val priceFlow = getLivePriceFlow(socket)

    val job = launch {
        priceFlow
            .catch { println("Flow caught error: $it") }
            .collect { price ->
                println("Live Price Received: $$price")
            }
    }

    // Simulate events
    delay(500)
    socket.simulatePriceUpdate(1050.0)
    delay(500)
    socket.simulatePriceUpdate(1100.0)
    
    delay(1000)
    job.cancel() // This triggers awaitClose and disconnects the socket
    println("Main: Simulation finished.")
}
