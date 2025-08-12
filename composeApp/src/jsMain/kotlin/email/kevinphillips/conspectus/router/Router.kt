package email.kevinphillips.conspectus.router

import androidx.compose.runtime.*
import kotlinx.browser.window
import kotlinx.coroutines.delay

sealed class Screen(val route: String, val title: String) {
    object Home : Screen("#/", "Home")
    object Register : Screen("#/register", "Register")
    object Schedule : Screen("#/schedule", "Schedule")
    object Speakers : Screen("#/speakers", "Speakers")
    object Venue : Screen("#/venue", "Venue & Travel")
    object Wifi : Screen("#/wifi", "Wi-Fi")
    object Groups : Screen("#/groups", "Groups")
    object Ticket : Screen("#/ticket", "My Ticket")
    object Feedback : Screen("#/feedback", "Feedback")
    object Practice : Screen("#/practice", "Practice Lab")
    
    companion object {
        fun fromRoute(route: String): Screen {
            return when (route) {
                "#/" -> Home
                "#/register" -> Register
                "#/schedule" -> Schedule
                "#/speakers" -> Speakers
                "#/venue" -> Venue
                "#/wifi" -> Wifi
                "#/groups" -> Groups
                "#/ticket" -> Ticket
                "#/feedback" -> Feedback
                "#/practice" -> Practice
                else -> Home
            }
        }
    }
}

@Composable
fun rememberRouter(): RouterState {
    var currentScreen by remember { mutableStateOf(Screen.fromRoute(window.location.hash.ifEmpty { "#/" })) }
    
    val navigate = remember { { screen: Screen ->
        currentScreen = screen
        window.location.hash = screen.route
    } }
    
    val navigateToRoute = remember { { route: String ->
        val screen = Screen.fromRoute(route)
        currentScreen = screen
        window.location.hash = screen.route
    } }
    
    // Listen for hash changes
    LaunchedEffect(Unit) {
        val handleHashChange = {
            currentScreen = Screen.fromRoute(window.location.hash.ifEmpty { "#/" })
        }
        
        window.addEventListener("hashchange", { handleHashChange() })
        
        // Initial setup
        if (window.location.hash.isEmpty()) {
            window.location.hash = "#/"
        }
    }
    
    return remember(currentScreen) {
        RouterState(
            currentScreen = currentScreen,
            navigate = navigate,
            navigateToRoute = navigateToRoute
        )
    }
}

data class RouterState(
    val currentScreen: Screen,
    val navigate: (Screen) -> Unit,
    val navigateToRoute: (String) -> Unit
)
