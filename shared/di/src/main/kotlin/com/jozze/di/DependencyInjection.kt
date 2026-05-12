package com.jozze.di

/**
 * Dependency Injection (Service Locator pattern).
 * 
 * Why: For simple projects or concept demonstrations, a manual Service Locator
 * is easier to set up than full DI frameworks like Dagger/Hilt or Koin.
 * It provides a centralized place to manage object lifecycles and dependencies.
 */
class DependencyContainer {

    // Simple service locator map
    private val services = mutableMapOf<String, Any>()

    /**
     * Registers a singleton instance.
     */
    fun <T : Any> register(clazz: Class<T>, instance: T) {
        services[clazz.name] = instance
    }

    /**
     * Resolves a dependency.
     */
    @Suppress("UNCHECKED_CAST")
    fun <T : Any> resolve(clazz: Class<T>): T {
        return services[clazz.name] as? T 
            ?: throw RuntimeException("Service ${clazz.name} not registered")
    }
}

/**
 * Example domain classes for Live Sports Bidding Tracker.
 */
interface BiddingRepository {
    fun getActiveBids(): List<String>
}

class BiddingRepositoryImpl : BiddingRepository {
    override fun getActiveBids() = listOf("Bid 1: $100", "Bid 2: $150")
}

class BiddingService(private val repository: BiddingRepository) {
    fun printBids() {
        repository.getActiveBids().forEach { println(it) }
    }
}

// Global container instance
val AppContainer = DependencyContainer().apply {
    register(BiddingRepository::class.java, BiddingRepositoryImpl())
    // Note: Manual injection of dependencies
    register(BiddingService::class.java, BiddingService(resolve(BiddingRepository::class.java)))
}
