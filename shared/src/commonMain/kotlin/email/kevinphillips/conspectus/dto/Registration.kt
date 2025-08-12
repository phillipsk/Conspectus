package email.kevinphillips.conspectus.dto

import kotlinx.serialization.Serializable

@Serializable
data class RegistrationRequest(
    val firstName: String,
    val lastName: String,
    val email: String,
    val phone: String,
    val organization: String? = null,
    val role: String? = null,
    val ticketType: String,
    val dietary: String? = null,
    val accessibility: String? = null,
    val tshirtSize: String? = null,
    val hearAbout: String,
    val hearAboutOther: String? = null,
    val notes: String? = null
)

@Serializable
data class CheckoutResponse(val url: String)

@Serializable
data class RegistrationRecord(
    val id: String,
    val request: RegistrationRequest,
    val status: String, // pending | paid | cancelled
    val stripeSessionId: String? = null,
    val createdAt: String
)

@Serializable
data class Session(
    val id: String,
    val title: String,
    val trackOrGroup: String?,
    val start: String,
    val end: String,
    val location: String,
    val description: String? = null
)

@Serializable
data class Speaker(
    val id: String,
    val name: String,
    val title: String,
    val bio: String,
    val photoUrl: String? = null
)

@Serializable
data class Group(
    val id: String,
    val name: String,
    val description: String
)
