package shared.compose

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

/**
 * State Hoisting in Compose.
 *
 * This file demonstrates the pattern of hoisting state out of a component to make it stateless.
 *
 * Why: Stateless components are easier to test, reuse, and reason about. The caller
 * manages the state, and the component just displays it and notifies of events.
 */

/**
 * A stateless Bid Button.
 *
 * @param bidAmount The current amount to display on the button.
 * @param onBidClick Callback when the button is clicked.
 * @param modifier Modifier to be applied to the button.
 * @param enabled Whether the button is clickable.
 */
@Composable
fun BidButton(
    bidAmount: Double,
    onBidClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    // This component is "stateless" because it doesn't hold its own internal state
    // for bidAmount or enabled status. It receives them as parameters.
    Button(
        onClick = onBidClick,
        modifier = modifier,
        enabled = enabled
    ) {
        Text(text = "Place Bid: $$bidAmount")
    }
}
