package email.kevinphillips.conspectus

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import email.kevinphillips.conspectus.router.rememberRouter
import email.kevinphillips.conspectus.router.RouterState
import email.kevinphillips.conspectus.router.Screen
import email.kevinphillips.conspectus.ui.NavBar
import email.kevinphillips.conspectus.ui.screens.*
import email.kevinphillips.conspectus.ui.practice.StatePracticeScreen
import email.kevinphillips.conspectus.data.ContentLoader
import email.kevinphillips.conspectus.data.AppContent
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun App() {
    MaterialTheme {
        val routerState = rememberRouter()
        var appContent by remember { mutableStateOf<AppContent?>(null) }
        var isLoading by remember { mutableStateOf(true) }
        var errorMessage by remember { mutableStateOf<String?>(null) }
        
        val scope = rememberCoroutineScope()
        
        // Load content on startup
        LaunchedEffect(Unit) {
            try {
                appContent = ContentLoader.loadContent()
            } catch (e: Exception) {
                errorMessage = "Failed to load content: ${e.message}"
            } finally {
                isLoading = false
            }
        }
        
        Scaffold(
            topBar = {
                TopNavBar(
                    routerState = routerState,
                    appTitle = appContent?.app?.name ?: "Conspectus"
                )
            },
            bottomBar = {
                if (appContent != null) {
                    BottomNavBar(
                        routerState = routerState,
                        navigationItems = appContent.navigation.items
                    )
                }
            }
        ) { paddingValues ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {
                when {
                    isLoading -> {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator()
                        }
                    }
                    
                    errorMessage != null -> {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = errorMessage!!,
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                    
                    appContent != null -> {
                        when (routerState.currentScreen) {
                            Screen.Home -> HomeScreen(
                                appInfo = appContent!!.app,
                                routerState = routerState
                            )
                            Screen.Register -> RegisterScreen(
                                registrationConfig = appContent!!.registration
                            )
                            Screen.Schedule -> ScheduleScreen(
                                scheduleConfig = appContent!!.schedule
                            )
                            Screen.Speakers -> SpeakersScreen(
                                speakers = appContent!!.speakers
                            )
                            Screen.Venue -> VenueScreen(
                                venueInfo = appContent!!.venue
                            )
                            Screen.Wifi -> WifiScreen(
                                wifiInfo = appContent!!.wifi
                            )
                            Screen.Groups -> GroupsScreen(
                                groups = appContent!!.groups
                            )
                            Screen.Ticket -> TicketScreen()
                            Screen.Feedback -> FeedbackScreen()
                            Screen.Practice -> PracticeScreen(routerState)
                        }
                    }
                }
            }
        }
    }
}







