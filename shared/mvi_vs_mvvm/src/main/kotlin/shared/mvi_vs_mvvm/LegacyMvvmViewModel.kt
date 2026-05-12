package shared.mvi_vs_mvvm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * Live Sports Bidding Tracker - Legacy MVVM Implementation
 * 
 * Why: Traditional MVVM often uses multiple independent streams (StateFlows or LiveData)
 * to manage different parts of the UI state. While flexible, this can lead to "state inconsistency"
 * where the loading state and data state might not align perfectly during rapid transitions.
 */
class LegacyMvvmViewModel : ViewModel() {

    /**
     * Why: Multiple StateFlows require the UI to observe each one separately.
     * This "Granular State" approach is common in simple apps but can scale poorly.
     */
    private val _bids = MutableStateFlow<List<String>>(emptyList())
    val bids: StateFlow<List<String>> = _bids.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    init {
        loadBids()
    }

    fun loadBids() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                // Mock network delay for the sports bidding data
                delay(1500)
                _bids.value = listOf(
                    "Lakers vs Celtics: $50", 
                    "Yankees vs Red Sox: $120", 
                    "Chiefs vs Eagles: $300"
                )
            } catch (e: Exception) {
                _error.value = "Failed to fetch bids"
            } finally {
                _isLoading.value = false
            }
        }
    }

    /**
     * Why: In MVVM, functions are typically called directly from the UI (e.g., onClick).
     */
    fun placeBid(match: String, amount: Int) {
        viewModelScope.launch {
            // Business logic mixed with state updates
            _bids.value = _bids.value + "$match: $$amount (New!)"
        }
    }
}
