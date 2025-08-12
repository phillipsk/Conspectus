package email.kevinphillips.conspectus.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import email.kevinphillips.conspectus.router.RouterState

@Composable
fun PracticeScreen(
    routerState: RouterState,
    modifier: Modifier = Modifier
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(practiceExercises) { exercise ->
            PracticeCard(
                exercise = exercise,
                onClick = { routerState.navigateToRoute(exercise.route) }
            )
        }
    }
}

@Composable
private fun PracticeCard(
    exercise: PracticeExercise,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = exercise.icon,
                fontSize = MaterialTheme.typography.headlineMedium.fontSize
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = exercise.title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
            
            Spacer(modifier = Modifier.height(4.dp))
            
            Text(
                text = exercise.description,
                style = MaterialTheme.typography.bodySmall,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
            )
        }
    }
}

data class PracticeExercise(
    val title: String,
    val description: String,
    val icon: String,
    val route: String
)

val practiceExercises = listOf(
    PracticeExercise(
        title = "State & Saveable",
        description = "Counter with state hoisting + rememberSaveable",
        icon = "🔢",
        route = "#/practice/state"
    ),
    PracticeExercise(
        title = "Lists & Keys",
        description = "Editable Todo list with LazyColumn and stable keys",
        icon = "📝",
        route = "#/practice/lists"
    ),
    PracticeExercise(
        title = "Effects & Debounce",
        description = "Search field with debounced input",
        icon = "🔍",
        route = "#/practice/effects"
    ),
    PracticeExercise(
        title = "Custom Layout",
        description = "FlowRow with session chips",
        icon = "🎯",
        route = "#/practice/layout"
    ),
    PracticeExercise(
        title = "Animation",
        description = "Animated gauge and progress indicators",
        icon = "✨",
        route = "#/practice/animation"
    ),
    PracticeExercise(
        title = "Navigation & Restoration",
        description = "Sub-router with state preservation",
        icon = "🧭",
        route = "#/practice/navigation"
    ),
    PracticeExercise(
        title = "Theming/Slots",
        description = "Reusable AppCard component",
        icon = "🎨",
        route = "#/practice/theming"
    ),
    PracticeExercise(
        title = "Interop (Web)",
        description = "Embed iframe/video with cleanup",
        icon = "🌐",
        route = "#/practice/interop"
    ),
    PracticeExercise(
        title = "Performance",
        description = "DerivedStateOf and stable models",
        icon = "⚡",
        route = "#/practice/performance"
    ),
    PracticeExercise(
        title = "Accessibility",
        description = "Semantics and keyboard navigation",
        icon = "♿",
        route = "#/practice/accessibility"
    ),
    PracticeExercise(
        title = "SnapshotFlow Bridge",
        description = "Convert UI state to Flow",
        icon = "🌊",
        route = "#/practice/snapshotflow"
    ),
    PracticeExercise(
        title = "UI Test Hooks",
        description = "Data-test-id attributes for testing",
        icon = "🧪",
        route = "#/practice/testing"
    )
)
