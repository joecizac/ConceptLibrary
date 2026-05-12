package shared.mvi_vs_mvvm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Live Sports Bidding Tracker - Modern MVI Implementation
 * 
 * Why: MVI (Model-View-Intent) enforces a Unidirectional Data Flow (UDF).
 * A single "State" data class represents the entire UI. "Intents" (actions) are
 * the only way to trigger changes, making the state machine predictable and easier to debug.
 */

/**
 * BiddingState - Single source of truth for the UI.
 * Why: Having one data class prevents "Partial States" (e.g., showing data and error at once).
 */
data class BiddingState(
    val bids: List<String> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

/**
 * BiddingIntent - Explicit intents representing user actions.
 * Why: This decouples "What the user wants" from "How it is implemented".
 */
sealed class BiddingIntent {
    object RefreshBids : BiddingIntent()
    data class PlaceBid(val match: String, val amount: Int) : BiddingIntent()
}

class ModernMviViewModel : ViewModel() {

    // Why: A single StateFlow reduces the chance of illegal state combinations.
    private val _state = MutableStateFlow(BiddingState())
    val state: StateFlow<BiddingState> = _state.asStateFlow()

    init {
        handleIntent(BiddingIntent.RefreshBids)
    }

    /**
     * handleIntent - The single entry point for all user interactions.
     * Why: This centralizes logic and makes it easy to log or audit user actions.
     */
    fun handleIntent(intent: BiddingIntent) {
        when (intent) {
            is BiddingIntent.RefreshBids -> loadBids()
            is BiddingIntent.PlaceBid -> addBid(intent.match, intent.amount)
        }
    }

    private fun loadBids() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }
            
            // Mock network delay for sports bidding tracker
            delay(1500) 
            
            _state.update { 
                it.copy(
                    isLoading = false,
                    bids = listOf(
                        "Real Madrid vs Barca: $200", 
                        "Warriors vs Suns: $80"
                    )
                ) 
            }
        }
    }

    private fun addBid(match: String, amount: Int) {
        _state.update { 
            it.copy(bids = it.bids + "$match: $$amount (Confirmed)") 
        }
    }
}
