package shared.compose

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.Stable

/**
 * Performance and Stability in Compose.
 *
 * This file demonstrates the use of stability annotations to optimize recomposition.
 *
 * Why: Compose uses smart recomposition to only update parts of the UI that changed.
 * Annotating data classes helps the compiler understand when an object is "stable",
 * preventing unnecessary updates in lists or deep trees.
 */

/**
 * @Immutable indicates that all public properties will not change after the object is constructed.
 * This allows Compose to skip recomposition if the object reference is the same.
 */
@Immutable
data class BidHistoryItem(
    val id: String,
    val userNickname: String,
    val amount: Double,
    val timeAgo: String
)

/**
 * @Stable indicates a type is changeable, but Compose will be notified when changes occur,
 * and equality checks are reliable.
 */
@Stable
class AuctionState(
    val initialAmount: Double
)

@Composable
fun BidHistoryList(bids: List<BidHistoryItem>) {
    // Because BidHistoryItem is @Immutable, Compose can safely skip
    // recomposing individual items if the list content hasn't changed.
    LazyColumn {
        items(bids, key = { it.id }) { bid ->
            BidRow(bid)
        }
    }
}

@Composable
fun BidRow(bid: BidHistoryItem) {
    Text(text = "${bid.userNickname} bid $${bid.amount} (${bid.timeAgo})")
}
