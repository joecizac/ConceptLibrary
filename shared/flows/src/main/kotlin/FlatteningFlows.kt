package com.jozze.flows

import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

/**
 * Flattening Flows in Live Sports Bidding Tracker.
 * 
 * Demonstrates flatMapLatest for search scenarios.
 */

data class SearchResult(val query: String, val players: List<String>)

// Mock API for searching players
suspend fun searchPlayersApi(query: String): SearchResult {
    println("API: Searching for '$query'...")
    delay(1000) // Simulate network latency
    val allPlayers = listOf("Messi", "Ronaldo", "Mbappe", "Neymar", "Haaland", "Kane")
    val matches = allPlayers.filter { it.contains(query, ignoreCase = true) }
    return SearchResult(query, matches)
}

fun main() = runBlocking {
    
    // Simulating user typing in a search bar
    val searchQuery = MutableStateFlow("")

    /**
     * flatMapLatest: When the source flow (searchQuery) emits a new value, 
     * the previous search operation is CANCELLED and a new one starts.
     * 
     * Why: If a user types "Mes" and then quickly "Messi", we don't care about 
     * the result for "Mes" anymore. This prevents "race conditions" where an 
     * older search result might arrive AFTER a newer one and overwrite the UI.
     */
    val searchResultsFlow = searchQuery
        .debounce(300) // Wait for user to stop typing for 300ms
        .filter { it.length >= 2 } // Only search if query is at least 2 chars
        .flatMapLatest { query ->
            // Convert the suspend API call into a Flow
            flow {
                emit(searchPlayersApi(query))
            }
        }

    launch {
        searchResultsFlow.collect { result ->
            println("UI: Displaying results for '${result.query}': ${result.players}")
        }
    }

    // Simulate user typing "Mess"
    println("User types: 'M'")
    searchQuery.value = "M"
    delay(100)
    println("User types: 'Me'")
    searchQuery.value = "Me"
    delay(100)
    println("User types: 'Mes'")
    searchQuery.value = "Mes"
    delay(100)
    println("User types: 'Messi'")
    searchQuery.value = "Messi"
    
    delay(2000) // Wait for results
    
    // Simulate another search
    println("\nUser clears and types: 'Ron'")
    searchQuery.value = "Ron"
    
    delay(2000)
}
