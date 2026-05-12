package shared.mma

/**
 * Feature Router for Navigation Abstraction.
 *
 * This file demonstrates how to abstract navigation between different feature modules
 * using a centralized router interface.
 *
 * Why: Decouples feature modules from each other and from the specific navigation framework (e.g., Compose Navigation, FragmentManager).
 * This allows modules to be developed and tested in isolation.
 */

/**
 * Common destinations within the Live Sports Bidding Tracker.
 */
sealed class Destination {
    object Dashboard : Destination()
    data class EventDetail(val eventId: String) : Destination()
    data class UserBids(val userId: String) : Destination()
    object Settings : Destination()
}

/**
 * Interface for navigating between features.
 * Implementation will typically be in the :app module, which has knowledge of all features.
 */
interface FeatureRouter {
    fun navigateTo(destination: Destination)
    fun goBack()
}

/**
 * Example of a Feature Navigator within a specific module.
 * It uses the [FeatureRouter] to navigate to other parts of the app.
 */
class BiddingFeatureNavigator(private val router: FeatureRouter) {
    fun showEvent(eventId: String) {
        router.navigateTo(Destination.EventDetail(eventId))
    }

    fun showDashboard() {
        router.navigateTo(Destination.Dashboard)
    }

    fun exitFeature() {
        router.goBack()
    }
}
