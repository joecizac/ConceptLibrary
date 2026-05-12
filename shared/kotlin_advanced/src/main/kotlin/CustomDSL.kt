package com.jozze.kotlin_advanced

/**
 * Live Sports Bidding Tracker - Custom DSL
 *
 * DSLs provide a declarative way to configure or build complex objects.
 * They leverage lambdas with receivers and builder patterns.
 */

data class BetConfiguration(
    var eventId: String = "",
    var amount: Double = 0.0,
    var type: String = "SINGLE",
    var tags: MutableList<String> = mutableListOf()
)

class BetBuilder {
    private var eventId: String = ""
    private var amount: Double = 0.0
    private var type: String = "SINGLE"
    private val tags = mutableListOf<String>()

    /**
     * Why: Builder pattern methods for DSL syntax.
     */
    fun event(id: String) { this.eventId = id }
    fun stake(value: Double) { this.amount = value }
    fun category(name: String) { this.type = name }
    
    /**
     * Nested DSL element
     */
    fun addTag(tag: String) {
        tags.add(tag)
    }

    fun build(): BetConfiguration {
        return BetConfiguration(eventId, amount, type, tags)
    }
}

/**
 * Entry point for the DSL.
 * Why: Allows users to write readable, declarative code.
 */
fun createBet(initializer: BetBuilder.() -> Unit): BetConfiguration {
    val builder = BetBuilder()
    builder.initializer()
    return builder.build()
}

fun main() {
    /**
     * Using our custom DSL to configure a bet.
     * Looks like a configuration block rather than standard object instantiation.
     */
    val myBet = createBet {
        event("SUPERBOWL_2024")
        stake(500.0)
        category("COMBO")
        addTag("high-stakes")
        addTag("live")
    }

    println("Bet Configured via DSL: $myBet")
}
