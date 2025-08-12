package email.kevinphillips.conspectus.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import email.kevinphillips.conspectus.dto.RegistrationRecord
import email.kevinphillips.conspectus.data.ApiClient
import kotlinx.coroutines.launch

@Composable
fun TicketScreen(
    modifier: Modifier = Modifier
) {
    var registrationRecord by remember { mutableStateOf<RegistrationRecord?>(null) }
    var isLoading by remember { mutableStateOf(true) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    
    val scope = rememberCoroutineScope()
    
    // Check for session_id in URL parameters
    LaunchedEffect(Unit) {
        val urlParams = window.location.search.substring(1).split("&")
            .associate { param ->
                val (key, value) = param.split("=")
                key to value
            }
        
        val sessionId = urlParams["session_id"]
        
        if (sessionId != null) {
            try {
                registrationRecord = ApiClient.getRegistrationStatus(sessionId)
            } catch (e: Exception) {
                errorMessage = "Failed to load ticket information: ${e.message}"
            } finally {
                isLoading = false
            }
        } else {
            isLoading = false
        }
    }
    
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
                    text = "Your Ticket",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                when {
                    isLoading -> {
                        Box(
                            modifier = Modifier.fillMaxWidth(),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator()
                        }
                    }
                    
                    errorMessage != null -> {
                        Text(
                            text = errorMessage!!,
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                    
                    registrationRecord != null -> {
                        TicketDetails(registrationRecord!!)
                    }
                    
                    else -> {
                        Text(
                            text = "No ticket information found. Please complete your registration to view your ticket.",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun TicketDetails(record: RegistrationRecord) {
    Column {
        // Status
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Status",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            
            Chip(
                onClick = { },
                colors = ChipDefaults.chipColors(
                    containerColor = when (record.status) {
                        "paid" -> MaterialTheme.colorScheme.primary
                        "pending" -> MaterialTheme.colorScheme.secondary
                        else -> MaterialTheme.colorScheme.error
                    }
                )
            ) {
                Text(
                    text = record.status.uppercase(),
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Registration details
        Text(
            text = "Registration Details",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        DetailRow("Name", "${record.request.firstName} ${record.request.lastName}")
        DetailRow("Email", record.request.email)
        DetailRow("Phone", record.request.phone)
        DetailRow("Ticket Type", record.request.ticketType)
        
        if (record.request.organization?.isNotBlank() == true) {
            DetailRow("Organization", record.request.organization)
        }
        
        if (record.request.role?.isNotBlank() == true) {
            DetailRow("Role", record.request.role)
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Receipt information
        if (record.status == "paid") {
            Text(
                text = "Receipt Information",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            DetailRow("Registration ID", record.id)
            DetailRow("Date", record.createdAt)
            
            if (record.stripeSessionId != null) {
                DetailRow("Stripe Session", record.stripeSessionId)
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Button(
                onClick = { /* Download receipt */ },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Download Receipt")
            }
        }
    }
}

@Composable
private fun DetailRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 2.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Medium
        )
    }
}
