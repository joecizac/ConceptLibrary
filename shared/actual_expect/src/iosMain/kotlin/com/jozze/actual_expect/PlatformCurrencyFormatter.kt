package com.jozze.actual_expect

import platform.Foundation.NSNumberFormatter
import platform.Foundation.NSNumberFormatterCurrencyStyle
import platform.Foundation.NSNumber
import platform.Foundation.NSLocale
import platform.Foundation.currentLocale

/**
 * Platform Currency Formatter (actual - iOS).
 * 
 * Why: Uses Apple's NSNumberFormatter to handle currency formatting according to iOS standards.
 */
actual class PlatformCurrencyFormatter actual constructor() {
    actual fun format(amount: Double, currencyCode: String): String {
        val formatter = NSNumberFormatter()
        formatter.numberStyle = NSNumberFormatterCurrencyStyle
        formatter.currencyCode = currencyCode
        // NSNumber is required as an argument for stringFromNumber
        return formatter.stringFromNumber(NSNumber(amount)) ?: ""
    }
}
