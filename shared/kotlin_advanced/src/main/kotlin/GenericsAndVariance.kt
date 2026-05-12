package com.jozze.kotlin_advanced

/**
 * Live Sports Bidding Tracker - Generics and Variance
 *
 * Generics allow for reusable code that works with different types.
 * Variance (in/out) defines how generic types relate to each other
 * based on their type parameters.
 */

open class Sport
class Football : Sport()
class Basketball : Sport()

/**
 * Covariance: Producer<out T>
 * We can only read T from the producer.
 * Why: Allows us to use a Producer<Football> where a Producer<Sport> is expected.
 */
interface EventProducer<out T : Sport> {
    fun getFeaturedEvent(): T
}

class FootballProducer : EventProducer<Football> {
    override fun getFeaturedEvent(): Football = Football()
}

/**
 * Contravariance: Consumer<in T>
 * We can only pass T into the consumer.
 * Why: Allows us to use a Consumer<Sport> where a Consumer<Football> is expected.
 */
interface EventLogger<in T : Sport> {
    fun logEvent(event: T)
}

class GeneralSportLogger : EventLogger<Sport> {
    override fun logEvent(event: Sport) {
        println("Logging sports event of type: ${event.javaClass.simpleName}")
    }
}

class VarianceDemo {
    fun demonstrate() {
        // Covariance Demo
        val footballProducer: EventProducer<Football> = FootballProducer()
        val generalProducer: EventProducer<Sport> = footballProducer // Valid because of 'out'
        println("Produced: ${generalProducer.getFeaturedEvent()}")

        // Contravariance Demo
        val sportLogger: EventLogger<Sport> = GeneralSportLogger()
        val footballLogger: EventLogger<Football> = sportLogger // Valid because of 'in'
        footballLogger.logEvent(Football())
    }
}

/**
 * Reified Type Parameters
 * Allows accessing the type of T at runtime.
 */
inline fun <reified T> filterBySportType(events: List<Sport>): List<T> {
    return events.filterIsInstance<T>()
}

fun main() {
    VarianceDemo().demonstrate()

    val eventList = listOf(Football(), Basketball(), Football())
    val onlyFootball = filterBySportType<Football>(eventList)
    println("Filtered list has ${onlyFootball.size} football events.")
}
