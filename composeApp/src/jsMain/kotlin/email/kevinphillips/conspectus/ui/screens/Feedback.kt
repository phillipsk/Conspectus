package email.kevinphillips.conspectus.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun FeedbackScreen(
    modifier: Modifier = Modifier
) {
    var feedback by remember { mutableStateOf("") }
    var rating by remember { mutableStateOf(0) }
    var isSubmitted by remember { mutableStateOf(false) }
    
    Column(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Card {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "Event Feedback",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                if (isSubmitted) {
                    FeedbackSubmitted()
                } else {
                    FeedbackForm(
                        feedback = feedback,
                        rating = rating,
                        onFeedbackChange = { feedback = it },
                        onRatingChange = { rating = it },
                        onSubmit = {
                            // In a real app, you'd submit to the backend
                            isSubmitted = true
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun FeedbackForm(
    feedback: String,
    rating: Int,
    onFeedbackChange: (String) -> Unit,
    onRatingChange: (Int) -> Unit,
    onSubmit: () -> Unit
) {
    Column {
        Text(
            text = "How would you rate your overall experience?",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            (1..5).forEach { star ->
                IconButton(
                    onClick = { onRatingChange(star) }
                ) {
                    Text(
                        text = if (star <= rating) "⭐" else "☆",
                        fontSize = MaterialTheme.typography.titleLarge.fontSize
                    )
                }
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Text(
            text = "Share your feedback",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        OutlinedTextField(
            value = feedback,
            onValueChange = onFeedbackChange,
            label = { Text("Tell us about your experience") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 4,
            maxLines = 8
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Button(
            onClick = onSubmit,
            modifier = Modifier.fillMaxWidth(),
            enabled = rating > 0 && feedback.isNotBlank()
        ) {
            Text("Submit Feedback")
        }
    }
}

@Composable
private fun FeedbackSubmitted() {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "✅",
            fontSize = MaterialTheme.typography.displaySmall.fontSize
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Text(
            text = "Thank You!",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        Text(
            text = "Your feedback has been submitted successfully. " +
                   "We appreciate your input and will use it to improve future events.",
            style = MaterialTheme.typography.bodyMedium,
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
        )
    }
}
