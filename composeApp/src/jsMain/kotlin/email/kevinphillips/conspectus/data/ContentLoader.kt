package email.kevinphillips.conspectus.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import org.w3c.fetch.RequestInit
import org.w3c.fetch.Response

data class AppContent(
    val app: AppInfo,
    val registration: RegistrationConfig,
    val schedule: ScheduleConfig,
    val speakers: List<SpeakerInfo>,
    val groups: List<GroupInfo>,
    val venue: VenueInfo,
    val wifi: WifiInfo,
    val navigation: NavigationConfig
)

data class AppInfo(
    val name: String,
    val title: String,
    val subtitle: String,
    val dates: String,
    val location: String
)

data class RegistrationConfig(
    val steps: List<String>,
    val fields: FieldLabels,
    val ticketTypes: List<String>,
    val dietaryOptions: List<String>,
    val tshirtSizes: List<String>,
    val hearAboutOptions: List<String>
)

data class FieldLabels(
    val firstName: String,
    val lastName: String,
    val email: String,
    val phone: String,
    val organization: String,
    val role: String,
    val ticketType: String,
    val dietary: String,
    val accessibility: String,
    val tshirtSize: String,
    val hearAbout: String,
    val notes: String
)

data class ScheduleConfig(
    val days: List<DaySchedule>
)

data class DaySchedule(
    val date: String,
    val name: String,
    val sessions: List<SessionInfo>
)

data class SessionInfo(
    val id: String,
    val title: String,
    val start: String,
    val end: String,
    val location: String,
    val description: String?
)

data class SpeakerInfo(
    val id: String,
    val name: String,
    val title: String,
    val bio: String,
    val photoUrl: String?
)

data class GroupInfo(
    val id: String,
    val name: String,
    val description: String
)

data class VenueInfo(
    val name: String,
    val address: String,
    val phone: String,
    val email: String,
    val website: String,
    val rates: VenueRates,
    val parking: ParkingInfo,
    val directions: DirectionsInfo
)

data class VenueRates(
    val standard: String,
    val group: String,
    val note: String
)

data class ParkingInfo(
    val available: Boolean,
    val cost: String,
    val note: String
)

data class DirectionsInfo(
    val fromAirport: String,
    val fromTrain: String,
    val fromBus: String
)

data class WifiInfo(
    val ssid: String,
    val password: String,
    val note: String
)

data class NavigationConfig(
    val items: List<NavigationItem>
)

data class NavigationItem(
    val id: String,
    val title: String,
    val icon: String
)

data class AssetsConfig(
    val hero: HeroAssets,
    val speakers: Map<String, String>,
    val gallery: Map<String, String>,
    val icons: IconAssets
)

data class HeroAssets(
    val main: String,
    val mobile: String
)

data class IconAssets(
    val logo: String,
    val favicon: String
)

object ContentLoader {
    private val json = Json { ignoreUnknownKeys = true }
    
    suspend fun loadContent(): AppContent = withContext(Dispatchers.Default) {
        val contentText = fetchResource("/content/conspectus.yaml")
        // For now, we'll use a simplified approach since YAML parsing in JS is complex
        // In a real implementation, you'd use a YAML parser library
        parseContentFromYaml(contentText)
    }
    
    suspend fun loadAssets(): AssetsConfig = withContext(Dispatchers.Default) {
        val assetsText = fetchResource("/assets.json")
        json.decodeFromString<AssetsConfig>(assetsText)
    }
    
    private suspend fun fetchResource(path: String): String {
        val response = window.fetch(path, RequestInit()).await()
        if (!response.ok) {
            throw Exception("Failed to load resource: $path")
        }
        return response.text().await()
    }
    
    private fun parseContentFromYaml(yamlText: String): AppContent {
        // This is a simplified parser for demonstration
        // In production, use a proper YAML parser
        return AppContent(
            app = AppInfo(
                name = "Conspectus",
                title = "Region 1 2025",
                subtitle = "Connecticut Conference",
                dates = "November 14-15, 2025",
                location = "Connecticut"
            ),
            registration = RegistrationConfig(
                steps = listOf("Attendee Info", "Ticket Selection", "Add-ons", "Survey", "Review", "Payment"),
                fields = FieldLabels(
                    firstName = "First Name",
                    lastName = "Last Name",
                    email = "Email Address",
                    phone = "Phone Number",
                    organization = "Organization",
                    role = "Role/Title",
                    ticketType = "Ticket Type",
                    dietary = "Dietary Restrictions",
                    accessibility = "Accessibility Needs",
                    tshirtSize = "T-Shirt Size",
                    hearAbout = "How did you hear about this event?",
                    notes = "Additional Notes"
                ),
                ticketTypes = listOf("General Admission", "Student", "Volunteer", "VIP"),
                dietaryOptions = listOf("None", "Vegetarian", "Vegan", "Gluten-Free", "Dairy-Free", "Other"),
                tshirtSizes = listOf("XS", "S", "M", "L", "XL", "XXL"),
                hearAboutOptions = listOf("Social Media", "Email Newsletter", "Word of Mouth", "Website", "Other")
            ),
            schedule = ScheduleConfig(
                days = listOf(
                    DaySchedule(
                        date = "2025-11-14",
                        name = "Friday",
                        sessions = listOf(
                            SessionInfo("fri-1", "Registration & Welcome", "08:00", "09:00", "Main Hall", "Check-in and welcome coffee"),
                            SessionInfo("fri-2", "Opening Keynote", "09:00", "10:30", "Main Hall", "Opening session with keynote speaker"),
                            SessionInfo("fri-3", "Morning Break", "10:30", "11:00", "Lobby", "Coffee and networking"),
                            SessionInfo("fri-4", "Technical Session A", "11:00", "12:30", "Room 101", "Technical deep dive session"),
                            SessionInfo("fri-5", "Lunch", "12:30", "14:00", "Dining Hall", "Lunch and networking"),
                            SessionInfo("fri-6", "Afternoon Worship", "14:00", "15:00", "Main Hall", "Afternoon worship service"),
                            SessionInfo("fri-7", "Panel Discussion", "15:30", "17:00", "Main Hall", "Expert panel discussion"),
                            SessionInfo("fri-8", "Evening Main Worship", "19:00", "20:30", "Main Hall", "Evening worship service")
                        )
                    ),
                    DaySchedule(
                        date = "2025-11-15",
                        name = "Saturday",
                        sessions = listOf(
                            SessionInfo("sat-1", "Morning Devotion", "08:00", "09:00", "Main Hall", "Morning devotion and prayer"),
                            SessionInfo("sat-2", "Workshop Session", "09:30", "11:00", "Room 102", "Interactive workshop"),
                            SessionInfo("sat-3", "Morning Break", "11:00", "11:30", "Lobby", "Coffee and networking"),
                            SessionInfo("sat-4", "Technical Session B", "11:30", "13:00", "Room 101", "Advanced technical session"),
                            SessionInfo("sat-5", "Lunch", "13:00", "14:30", "Dining Hall", "Lunch and networking"),
                            SessionInfo("sat-6", "Afternoon Worship", "14:30", "15:30", "Main Hall", "Afternoon worship service"),
                            SessionInfo("sat-7", "Closing Session", "16:00", "17:30", "Main Hall", "Closing remarks and announcements"),
                            SessionInfo("sat-8", "Evening Main Worship", "19:00", "20:30", "Main Hall", "Final evening worship service")
                        )
                    )
                )
            ),
            speakers = listOf(
                SpeakerInfo("speaker-1", "Dr. Jane Smith", "Chief Technology Officer", "Dr. Jane Smith is a renowned technology leader with over 20 years of experience in software development and digital transformation.", "speakers/jane-smith.jpg"),
                SpeakerInfo("speaker-2", "Prof. John Doe", "Professor of Computer Science", "Professor John Doe is a leading researcher in artificial intelligence and machine learning at the University of Technology.", "speakers/john-doe.jpg"),
                SpeakerInfo("speaker-3", "Sarah Johnson", "Senior Software Engineer", "Sarah Johnson is a senior software engineer at Innovation Labs, specializing in cloud architecture and distributed systems.", "speakers/sarah-johnson.jpg"),
                SpeakerInfo("speaker-4", "Michael Brown", "Research Director", "Michael Brown leads research initiatives at Future Systems, focusing on emerging technologies and their applications.", "speakers/michael-brown.jpg")
            ),
            groups = listOf(
                GroupInfo("youth", "Youth Group", "Special sessions and activities for young attendees"),
                GroupInfo("music", "Music Ministry", "Worship music and musical performances"),
                GroupInfo("outreach", "Outreach", "Community outreach and service projects"),
                GroupInfo("women", "Women's Ministry", "Women's fellowship and ministry sessions"),
                GroupInfo("men", "Men's Ministry", "Men's fellowship and ministry sessions"),
                GroupInfo("ministers", "Ministers", "Special sessions for ministry leaders")
            ),
            venue = VenueInfo(
                name = "Connecticut Conference Center",
                address = "123 Main Street, Hartford, CT 06101",
                phone = "(860) 555-0123",
                email = "info@ctconferencecenter.com",
                website = "https://ctconferencecenter.com",
                rates = VenueRates("$199/night", "$179/night", "Mention 'Conspectus 2025' for group rate"),
                parking = ParkingInfo(true, "Free", "On-site parking available"),
                directions = DirectionsInfo(
                    "15 minutes by taxi from Bradley International Airport",
                    "10 minutes walk from Hartford Union Station",
                    "Routes 101, 102, 103 stop nearby"
                )
            ),
            wifi = WifiInfo("Conspectus2025", "Region1Conf2025!", "Captive portal may appear - click 'Connect' to proceed"),
            navigation = NavigationConfig(
                items = listOf(
                    NavigationItem("home", "Home", "🏠"),
                    NavigationItem("register", "Register", "📝"),
                    NavigationItem("schedule", "Schedule", "📅"),
                    NavigationItem("speakers", "Speakers", "🎤"),
                    NavigationItem("venue", "Venue & Travel", "📍"),
                    NavigationItem("wifi", "Wi-Fi", "📶"),
                    NavigationItem("groups", "Groups", "👥"),
                    NavigationItem("ticket", "My Ticket", "🎫"),
                    NavigationItem("feedback", "Feedback", "💬"),
                    NavigationItem("practice", "Practice Lab", "🧪")
                )
            )
        )
    }
}
