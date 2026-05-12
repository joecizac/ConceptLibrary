package com.jozze.actual_expect

import java.text.NumberFormat
import java.util.Currency
import java.util.Locale

/**
 * Platform Currency Formatter (actual - Android).
 */
actual class PlatformCurrencyFormatter {
    actual fun format(amount: Double, currencyCode: String): String {
        val format = NumberFormat.getCurrencyInstance(Locale.getDefault())
        format.currency = Currency.getInstance(currencyCode)
        return format.format(amount)
    }
}
