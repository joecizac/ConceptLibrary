package shared.compose

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

/**
 * Declarative UI and Lifecycle in Compose.
 *
 * This file demonstrates a stateful screen that manages its own state and
 * reacts to lifecycle changes (implicitly through composition).
 *
 * Why: Compose is declarative; you describe WHAT the UI should look like for a given state.
 * When the state changes, Compose automatically re-executes the affected functions (Recomposition).
 */

@Composable
fun LiveAuctionScreen(eventId: String) {
    // Internal state of the screen
    var currentBid by remember { mutableStateOf(100.0) }
    var eventName by remember { mutableStateOf("Loading...") }

    // Simulating fetching data on initial composition
    LaunchedEffect(eventId) {
        // This block runs when eventId changes or on first composition
        delay(1000) // Mock network delay
        eventName = "NBA Finals: Lakers vs Celtics"
        currentBid = 250.0
    }

    Column(modifier = Modifier.padding(16.dp)) {
        Text(
            text = "Event: $eventName",
            style = MaterialTheme.typography.headlineMedium
        )
        Text(
            text = "Current Highest Bid: $$currentBid",
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(vertical = 8.dp)
        )

        // Using the stateless BidButton component (State Hoisting)
        BidButton(
            bidAmount = currentBid + 10.0,
            onBidClick = {
                // Updating state triggers recomposition
                currentBid += 10.0
            }
        )
    }
}
