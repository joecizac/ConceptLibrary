package shared.compose

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import android.util.Log

/**
 * Advanced Side Effects in Compose.
 *
 * This file demonstrates using DisposableEffect to manage the lifecycle of
 * external resources like a WebSocket connection.
 *
 * Why: Some effects need to be cleaned up when the Composable leaves the composition
 * (e.g., closing a socket, unregistering a listener).
 */

class MockWebSocket(val eventId: String) {
    fun connect() {
        Log.d("MockWebSocket", "Connected to event: $eventId")
    }
    fun disconnect() {
        Log.d("MockWebSocket", "Disconnected from event: $eventId")
    }
}

@Composable
fun BiddingSocketManager(eventId: String, onUpdate: (Double) -> Unit) {
    // rememberUpdatedState ensures the effect uses the latest version of the callback
    // without restarting the effect itself.
    val currentOnUpdate by rememberUpdatedState(onUpdate)

    DisposableEffect(eventId) {
        // --- On Active ---
        val socket = MockWebSocket(eventId)
        socket.connect()

        // Simulating receiving updates (real world would involve a listener)
        Log.d("BiddingSocketManager", "Starting listener for $eventId")

        onDispose {
            // --- On Inactive ---
            // This block runs when eventId changes or the Composable is removed.
            socket.disconnect()
            Log.d("BiddingSocketManager", "Cleaned up listener for $eventId")
        }
    }
}
