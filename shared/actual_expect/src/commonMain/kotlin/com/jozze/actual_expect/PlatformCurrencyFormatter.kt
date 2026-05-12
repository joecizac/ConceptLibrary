package com.jozze.actual_expect

/**
 * Platform Currency Formatter (expect).
 * 
 * Why: Currency formatting is highly platform-dependent. 
 * Android/JVM uses java.text.NumberFormat, while iOS uses NSNumberFormatter.
 * 'expect' allows us to define a common interface for platform-specific logic.
 */
expect class PlatformCurrencyFormatter() {
    fun format(amount: Double, currencyCode: String): String
}
