package com.jozze.kotlin_basic

/**
 * Live Sports Bidding Tracker - Scope Functions
 *
 * Scope functions (let, run, with, apply, also) provide a concise way to
 * execute a block of code within the context of an object.
 */

data class UserProfile(
    var username: String,
    var balance: Double,
    var status: String = "Active"
)

class ScopeFunctionDemo {

    fun demoScopeFunctions() {
        val user: UserProfile? = UserProfile("Jozze", 1000.0)

        /**
         * 'let' is often used for executing a code block only with a non-null object.
         * Context object is 'it'. Returns the result of the lambda.
         */
        user?.let {
            println("User found: ${it.username}")
            // Perform some operation and return a result
            it.balance > 500
        }

        /**
         * 'apply' is used for object configuration.
         * Context object is 'this'. Returns the object itself.
         */
        val newUser = UserProfile("Default", 0.0).apply {
            username = "SuperFan_1"
            balance = 50.0
            status = "Premium"
        }
        println("Created new user via 'apply': $newUser")

        /**
         * 'also' is used for additional effects that don't modify the object.
         * Context object is 'it'. Returns the object itself.
         */
        newUser.also {
            println("Logging: User ${it.username} was initialized with balance ${it.balance}")
        }

        /**
         * 'run' is useful when you want to compute some value or group several operations.
         * Context object is 'this'. Returns the result of the lambda.
         */
        val canAffordExpensiveBid = newUser.run {
            println("Calculating affordability for $username...")
            balance > 100.0
        }
        println("Can afford expensive bid? $canAffordExpensiveBid")

        /**
         * 'with' is similar to 'run' but takes the receiver as an argument.
         * Recommended for calling multiple methods on an object without repeating its name.
         */
        with(newUser) {
            println("Checking status for $username: $status")
            // No need to prefix with 'newUser.'
        }
    }
}

fun main() {
    ScopeFunctionDemo().demoScopeFunctions()
}
