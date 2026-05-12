package com.jozze.di

/**
 * Dependency Scopes.
 * 
 * Why: Understanding the difference between Singleton and Factory (Transient)
 * lifecycles is crucial for memory management and state consistency.
 */
class ScopedDependencyContainer {

    // Singleton storage
    private val singletons = mutableMapOf<String, Any>()
    
    // Factory storage (functions that create new instances)
    private val factories = mutableMapOf<String, () -> Any>()

    /**
     * Singleton: Only one instance exists for the lifetime of the container.
     * Ideal for: Repositories, Database drivers, Analytics trackers.
     */
    fun <T : Any> singleton(clazz: Class<T>, provider: () -> T) {
        singletons[clazz.name] = provider()
    }

    /**
     * Factory (Transient): A new instance is created every time it's requested.
     * Ideal for: ViewModels, Interactors, specific Screen states.
     */
    fun <T : Any> factory(clazz: Class<T>, provider: () -> T) {
        factories[clazz.name] = provider
    }

    @Suppress("UNCHECKED_CAST")
    fun <T : Any> get(clazz: Class<T>): T {
        // Try to get from singletons first
        singletons[clazz.name]?.let { return it as T }
        
        // Then try factories
        factories[clazz.name]?.let { return it() as T }
        
        throw RuntimeException("No provider registered for ${clazz.name}")
    }
}

// Live Sports Bidding Tracker Scopes
val SportsAppScopes = ScopedDependencyContainer().apply {
    // Shared bid history repository (Singleton)
    singleton(BiddingRepository::class.java) { BiddingRepositoryImpl() }
    
    // Each bid attempt might need a fresh validator (Factory)
    factory(BidValidator::class.java) { BidValidator() }
}

class BidValidator {
    fun isValid(amount: Double): Boolean = amount > 0
}
