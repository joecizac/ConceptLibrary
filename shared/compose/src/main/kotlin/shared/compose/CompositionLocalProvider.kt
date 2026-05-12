package shared.compose

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.ReadOnlyComposable

/**
 * Live Sports Bidding Tracker - Theme & Session Management
 * 
 * Why: CompositionLocal allows us to pass data implicitly through the UI tree
 * without "prop-drilling" (passing the same parameter through every level of components).
 * This is ideal for global state like the current user's session or a theme configuration
 * that many components need to access.
 */

data class UserSession(
    val userId: String,
    val username: String,
    val balance: Double
)

data class BiddingTheme(
    val primaryColor: String = "#00FF00", // "Sports Green"
    val isDarkMode: Boolean = true
)

/**
 * LocalUserSession - Holds the current user's bidding session.
 * Why: We use compositionLocalOf to create a provider. If the value changes, 
 * only the components that read this Local will re-compose.
 */
val LocalUserSession = compositionLocalOf<UserSession> {
    error("No UserSession provided! Ensure you wrap your UI in TrackerCompositionProvider.")
}

/**
 * LocalBiddingTheme - Holds visual styling preferences.
 */
val LocalBiddingTheme = compositionLocalOf { BiddingTheme() }

/**
 * Accessor object for easier usage in UI components.
 * Usage: TrackerTheme.session.username
 */
object TrackerTheme {
    val session: UserSession
        @Composable
        @ReadOnlyComposable
        get() = LocalUserSession.current

    val theme: BiddingTheme
        @Composable
        @ReadOnlyComposable
        get() = LocalBiddingTheme.current
}

/**
 * TrackerCompositionProvider - Root wrapper for the Sports Bidding App.
 * 
 * Why: We wrap the content with our providers. Any Composable inside 'content'
 * can now access LocalUserSession.current and LocalBiddingTheme.current.
 */
@Composable
fun TrackerCompositionProvider(
    session: UserSession,
    theme: BiddingTheme = BiddingTheme(),
    content: @Composable () -> Unit
) {
    CompositionLocalProvider(
        LocalUserSession provides session,
        LocalBiddingTheme provides theme
    ) {
        content()
    }
}
