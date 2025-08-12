package email.kevinphillips.conspectus.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import email.kevinphillips.conspectus.data.VenueInfo

@Composable
fun VenueScreen(
    venueInfo: VenueInfo,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            VenueInfoCard(venueInfo)
        }
        
        item {
            AccommodationCard(venueInfo)
        }
        
        item {
            TravelDirectionsCard(venueInfo)
        }
        
        item {
            ParkingCard(venueInfo)
        }
    }
}

@Composable
private fun VenueInfoCard(venueInfo: VenueInfo) {
    Card {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Venue & Travel",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("📍", fontSize = MaterialTheme.typography.titleMedium.fontSize)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = venueInfo.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = venueInfo.address,
                style = MaterialTheme.typography.bodyMedium
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = "Phone: ${venueInfo.phone}",
                style = MaterialTheme.typography.bodyMedium
            )
            
            Text(
                text = "Email: ${venueInfo.email}",
                style = MaterialTheme.typography.bodyMedium
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Button(
                onClick = { window.open(venueInfo.website, "_blank") },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Visit Website")
            }
        }
    }
}

@Composable
private fun AccommodationCard(venueInfo: VenueInfo) {
    Card {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Accommodation",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = "Standard Rate",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                    )
                    Text(
                        text = venueInfo.rates.standard,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Medium
                    )
                }
                
                Column {
                    Text(
                        text = "Group Rate",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                    )
                    Text(
                        text = venueInfo.rates.group,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = venueInfo.rates.note,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
private fun TravelDirectionsCard(venueInfo: VenueInfo) {
    Card {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Getting There",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            listOf(
                "✈️ Airport: ${venueInfo.directions.fromAirport}",
                "🚂 Train: ${venueInfo.directions.fromTrain}",
                "🚌 Bus: ${venueInfo.directions.fromBus}"
            ).forEach { info ->
                Row(
                    modifier = Modifier.padding(vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = info,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }
    }
}

@Composable
private fun ParkingCard(venueInfo: VenueInfo) {
    Card {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Parking",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("🅿️", fontSize = MaterialTheme.typography.titleMedium.fontSize)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = venueInfo.parking.cost,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Medium
                )
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = venueInfo.parking.note,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}
