package email.kevinphillips.conspectus.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import email.kevinphillips.conspectus.data.NavigationItem
import email.kevinphillips.conspectus.router.RouterState
import email.kevinphillips.conspectus.router.Screen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopNavBar(
    routerState: RouterState,
    appTitle: String,
    modifier: Modifier = Modifier
) {
    TopAppBar(
        title = { 
            Text(
                text = appTitle,
                fontWeight = FontWeight.Bold
            )
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primary,
            titleContentColor = MaterialTheme.colorScheme.onPrimary
        ),
        modifier = modifier
    )
}

@Composable
fun BottomNavBar(
    routerState: RouterState,
    navigationItems: List<NavigationItem>,
    modifier: Modifier = Modifier
) {
    NavigationBar(
        modifier = modifier
    ) {
        navigationItems.forEach { item ->
            val screen = when (item.id) {
                "home" -> Screen.Home
                "register" -> Screen.Register
                "schedule" -> Screen.Schedule
                "speakers" -> Screen.Speakers
                "venue" -> Screen.Venue
                "wifi" -> Screen.Wifi
                "groups" -> Screen.Groups
                "ticket" -> Screen.Ticket
                "feedback" -> Screen.Feedback
                "practice" -> Screen.Practice
                else -> Screen.Home
            }
            
            NavigationBarItem(
                icon = { Text(item.icon) },
                label = { Text(item.title) },
                selected = routerState.currentScreen == screen,
                onClick = { routerState.navigate(screen) }
            )
        }
    }
}

@Composable
fun SideNavBar(
    routerState: RouterState,
    navigationItems: List<NavigationItem>,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxHeight()
            .width(200.dp)
            .background(MaterialTheme.colorScheme.surface),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        navigationItems.forEach { item ->
            val screen = when (item.id) {
                "home" -> Screen.Home
                "register" -> Screen.Register
                "schedule" -> Screen.Schedule
                "speakers" -> Screen.Speakers
                "venue" -> Screen.Venue
                "wifi" -> Screen.Wifi
                "groups" -> Screen.Groups
                "ticket" -> Screen.Ticket
                "feedback" -> Screen.Feedback
                "practice" -> Screen.Practice
                else -> Screen.Home
            }
            
            val isSelected = routerState.currentScreen == screen
            
            NavigationDrawerItem(
                icon = { Text(item.icon) },
                label = { Text(item.title) },
                selected = isSelected,
                onClick = { routerState.navigate(screen) },
                modifier = Modifier.fillMaxWidth(),
                colors = NavigationDrawerItemDefaults.colors(
                    selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                    selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    selectedTextColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    }
}
