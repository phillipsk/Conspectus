package email.kevinphillips.conspectus.data

import email.kevinphillips.conspectus.dto.CheckoutResponse
import email.kevinphillips.conspectus.dto.RegistrationRequest
import email.kevinphillips.conspectus.dto.RegistrationRecord
import email.kevinphillips.conspectus.dto.Session
import email.kevinphillips.conspectus.dto.Speaker
import email.kevinphillips.conspectus.dto.Group
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import org.w3c.fetch.RequestInit
import org.w3c.fetch.Headers

object ApiClient {
    private const val BASE_URL = "http://localhost:9090"
    private val json = Json { ignoreUnknownKeys = true }
    
    suspend fun createCheckoutSession(request: RegistrationRequest): CheckoutResponse = withContext(Dispatchers.Default) {
        val response = window.fetch(
            "$BASE_URL/api/checkout",
            RequestInit(
                method = "POST",
                headers = Headers().apply {
                    append("Content-Type", "application/json")
                },
                body = json.encodeToString(RegistrationRequest.serializer(), request)
            )
        ).await()
        
        if (!response.ok) {
            throw Exception("Failed to create checkout session: ${response.status}")
        }
        
        val responseText = response.text().await()
        json.decodeFromString<CheckoutResponse>(responseText)
    }
    
    suspend fun getRegistrationStatus(sessionId: String): RegistrationRecord = withContext(Dispatchers.Default) {
        val response = window.fetch("$BASE_URL/api/registration/$sessionId").await()
        
        if (!response.ok) {
            throw Exception("Failed to get registration status: ${response.status}")
        }
        
        val responseText = response.text().await()
        json.decodeFromString<RegistrationRecord>(responseText)
    }
    
    suspend fun getSessions(): List<Session> = withContext(Dispatchers.Default) {
        val response = window.fetch("$BASE_URL/api/sessions").await()
        
        if (!response.ok) {
            throw Exception("Failed to get sessions: ${response.status}")
        }
        
        val responseText = response.text().await()
        json.decodeFromString<List<Session>>(responseText)
    }
    
    suspend fun getSpeakers(): List<Speaker> = withContext(Dispatchers.Default) {
        val response = window.fetch("$BASE_URL/api/speakers").await()
        
        if (!response.ok) {
            throw Exception("Failed to get speakers: ${response.status}")
        }
        
        val responseText = response.text().await()
        json.decodeFromString<List<Speaker>>(responseText)
    }
    
    suspend fun getGroups(): List<Group> = withContext(Dispatchers.Default) {
        val response = window.fetch("$BASE_URL/api/groups").await()
        
        if (!response.ok) {
            throw Exception("Failed to get groups: ${response.status}")
        }
        
        val responseText = response.text().await()
        json.decodeFromString<List<Group>>(responseText)
    }
    
    fun getIcsUrl(sessionId: String): String {
        return "$BASE_URL/ics/$sessionId"
    }
}
