package email.kevinphillips.conspectus

import com.stripe.Stripe
import com.stripe.model.checkout.Session
import com.stripe.param.checkout.SessionCreateParams
import email.kevinphillips.conspectus.dto.*
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.plugins.cors.routing.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.plugins.contentnegotiation.*
import kotlinx.serialization.json.Json

import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.*
import io.ktor.server.application.log

fun main(args: Array<String>) {
    EngineMain.main(args)
}

fun Application.module() {
    // Configure Stripe
    val stripeSecretKey = environment.config.propertyOrNull("stripe.secretKey")?.getString() ?: "sk_test_placeholder"
    Stripe.apiKey = stripeSecretKey
    
    // Log configuration for debugging
    log.info("Starting Conspectus server on port ${environment.config.propertyOrNull("ktor.deployment.port")?.getString() ?: "9090"}")
    
    // Configure CORS
    install(CORS) {
        allowMethod(HttpMethod.Get)
        allowMethod(HttpMethod.Post)
        allowMethod(HttpMethod.Put)
        allowMethod(HttpMethod.Delete)
        allowHeader(HttpHeaders.Authorization)
        allowHeader(HttpHeaders.ContentType)
        anyHost()
    }
    
    // Configure content negotiation
    install(ContentNegotiation) {
        json(Json {
            ignoreUnknownKeys = true
            prettyPrint = true
        })
    }
    
    // Configure routing
    routing {
        // Health check
        get("/health") {
            call.respondText("OK", ContentType.Text.Plain)
        }
        
        // API routes
        route("/api") {
            // Checkout endpoint
            post("/checkout") {
                try {
                    val request = call.receive<RegistrationRequest>()
                    
                    // Create Stripe checkout session
                    val sessionParams = SessionCreateParams.builder()
                        .setMode(SessionCreateParams.Mode.PAYMENT)
                        .setSuccessUrl(environment.config.property("stripe.successUrl").getString())
                        .setCancelUrl(environment.config.property("stripe.cancelUrl").getString())
                        .addLineItem(
                            SessionCreateParams.LineItem.builder()
                                .setPrice(getStripePriceId(request.ticketType))
                                .setQuantity(1L)
                                .build()
                        )
                        .putMetadata("email", request.email)
                        .putMetadata("firstName", request.firstName)
                        .putMetadata("lastName", request.lastName)
                        .build()
                    
                    val session = Session.create(sessionParams)
                    
                    // Store registration in database (simplified for demo)
                    val registration = RegistrationRecord(
                        id = UUID.randomUUID().toString(),
                        request = request,
                        status = "pending",
                        stripeSessionId = session.id,
                        createdAt = LocalDateTime.now().toString()
                    )
                    
                    // In a real app, you'd save to database here
                    
                    call.respond(CheckoutResponse(session.url))
                } catch (e: Exception) {
                    call.respond(HttpStatusCode.BadRequest, mapOf("error" to e.message))
                }
            }
            
            // Get registration status
            get("/registration/{sessionId}") {
                val sessionId = call.parameters["sessionId"]
                if (sessionId != null) {
                    // In a real app, you'd query the database here
                    // For demo purposes, return a mock response
                    val mockRegistration = RegistrationRecord(
                        id = UUID.randomUUID().toString(),
                        request = RegistrationRequest(
                            firstName = "John",
                            lastName = "Doe",
                            email = "john@example.com",
                            phone = "555-0123",
                            ticketType = "General Admission",
                            hearAbout = "Social Media"
                        ),
                        status = "paid",
                        stripeSessionId = sessionId,
                        createdAt = LocalDateTime.now().toString()
                    )
                    call.respond(mockRegistration)
                } else {
                    call.respond(HttpStatusCode.BadRequest, mapOf("error" to "Session ID required"))
                }
            }
            
            // Get sessions
            get("/sessions") {
                val sessions = listOf(
                    email.kevinphillips.conspectus.dto.Session(
                        id = "fri-1",
                        title = "Registration & Welcome",
                        trackOrGroup = null,
                        start = "2025-11-14T08:00:00",
                        end = "2025-11-14T09:00:00",
                        location = "Main Hall",
                        description = "Check-in and welcome coffee"
                    ),
                    email.kevinphillips.conspectus.dto.Session(
                        id = "fri-2",
                        title = "Opening Keynote",
                        trackOrGroup = null,
                        start = "2025-11-14T09:00:00",
                        end = "2025-11-14T10:30:00",
                        location = "Main Hall",
                        description = "Opening session with keynote speaker"
                    )
                )
                call.respond(sessions)
            }
            
            // Get speakers
            get("/speakers") {
                val speakers = listOf(
                    Speaker(
                        id = "speaker-1",
                        name = "Dr. Jane Smith",
                        title = "Chief Technology Officer",
                        bio = "Dr. Jane Smith is a renowned technology leader with over 20 years of experience in software development and digital transformation.",
                        photoUrl = "speakers/jane-smith.jpg"
                    ),
                    Speaker(
                        id = "speaker-2",
                        name = "Prof. John Doe",
                        title = "Professor of Computer Science",
                        bio = "Professor John Doe is a leading researcher in artificial intelligence and machine learning at the University of Technology.",
                        photoUrl = "speakers/john-doe.jpg"
                    )
                )
                call.respond(speakers)
            }
            
            // Get groups
            get("/groups") {
                val groups = listOf(
                    Group(
                        id = "youth",
                        name = "Youth Group",
                        description = "Special sessions and activities for young attendees"
                    ),
                    Group(
                        id = "music",
                        name = "Music Ministry",
                        description = "Worship music and musical performances"
                    )
                )
                call.respond(groups)
            }
        }
        
        // Stripe webhook
        post("/stripe/webhook") {
            try {
                val payload = call.receiveText()
                val signature = call.request.header("Stripe-Signature")
                
                // In a real app, you'd verify the webhook signature here
                // For demo purposes, we'll just log the event
                println("Received webhook: $payload")
                
                // Update registration status to paid
                // In a real app, you'd parse the webhook and update the database
                
                call.respond(HttpStatusCode.OK)
            } catch (e: Exception) {
                call.respond(HttpStatusCode.BadRequest, mapOf("error" to e.message))
            }
        }
        
        // ICS calendar generation
        get("/ics/{sessionId}") {
            val sessionId = call.parameters["sessionId"]
            if (sessionId != null) {
                // In a real app, you'd look up the session from database
                // For demo purposes, create a mock session
                val session = email.kevinphillips.conspectus.dto.Session(
                    id = sessionId,
                    title = "Conference Session",
                    trackOrGroup = null,
                    start = "2025-11-14T09:00:00",
                    end = "2025-11-14T10:30:00",
                    location = "Main Hall",
                    description = "Conference session description"
                )
                
                val icsContent = generateSimpleIcsContent(session)
                
                call.response.header(HttpHeaders.ContentType, "text/calendar")
                call.response.header(HttpHeaders.ContentDisposition, "attachment; filename=\"session-$sessionId.ics\"")
                call.respondText(icsContent, ContentType.Text.Plain)
            } else {
                call.respond(HttpStatusCode.BadRequest, mapOf("error" to "Session ID required"))
            }
        }
    }
}

private fun getStripePriceId(ticketType: String): String {
    return when (ticketType) {
        "General Admission" -> "price_general_placeholder"
        "Student" -> "price_student_placeholder"
        "Volunteer" -> "price_volunteer_placeholder"
        "VIP" -> "price_vip_placeholder"
        else -> "price_general_placeholder"
    }
}

private fun generateSimpleIcsContent(session: email.kevinphillips.conspectus.dto.Session): String {
    val formatter = DateTimeFormatter.ofPattern("yyyyMMdd'T'HHmmss")
    val startTime = LocalDateTime.parse(session.start, DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"))
    val endTime = LocalDateTime.parse(session.end, DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"))
    
    return """
        BEGIN:VCALENDAR
        VERSION:2.0
        PRODID:-//Conspectus//Conference Session//EN
        BEGIN:VEVENT
        UID:${session.id}@conspectus.com
        DTSTART:${startTime.format(formatter)}Z
        DTEND:${endTime.format(formatter)}Z
        SUMMARY:${session.title}
        DESCRIPTION:${session.description ?: ""}
        LOCATION:${session.location}
        END:VEVENT
        END:VCALENDAR
    """.trimIndent()
}