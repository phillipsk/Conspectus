package email.kevinphillips.conspectus.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import email.kevinphillips.conspectus.data.*
import email.kevinphillips.conspectus.dto.RegistrationRequest
import email.kevinphillips.conspectus.data.ApiClient
import kotlinx.coroutines.launch

@Composable
fun RegisterScreen(
    registrationConfig: RegistrationConfig,
    modifier: Modifier = Modifier
) {
    var currentStep by remember { mutableStateOf(0) }
    var formData by remember { mutableStateOf(RegistrationFormData()) }
    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    
    val scope = rememberCoroutineScope()
    
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            RegistrationHeader(currentStep, registrationConfig.steps)
        }
        
        item {
            when (currentStep) {
                0 -> AttendeeInfoStep(
                    formData = formData,
                    onFormDataChange = { formData = it },
                    fields = registrationConfig.fields
                )
                1 -> TicketSelectionStep(
                    formData = formData,
                    onFormDataChange = { formData = it },
                    ticketTypes = registrationConfig.ticketTypes
                )
                2 -> AddonsStep(
                    formData = formData,
                    onFormDataChange = { formData = it },
                    dietaryOptions = registrationConfig.dietaryOptions,
                    tshirtSizes = registrationConfig.tshirtSizes
                )
                3 -> SurveyStep(
                    formData = formData,
                    onFormDataChange = { formData = it },
                    hearAboutOptions = registrationConfig.hearAboutOptions,
                    fields = registrationConfig.fields
                )
                4 -> ReviewStep(formData, registrationConfig.fields)
                5 -> PaymentStep(
                    formData = formData,
                    isLoading = isLoading,
                    errorMessage = errorMessage,
                    onPayment = {
                        scope.launch {
                            isLoading = true
                            errorMessage = null
                            try {
                                val request = RegistrationRequest(
                                    firstName = formData.firstName,
                                    lastName = formData.lastName,
                                    email = formData.email,
                                    phone = formData.phone,
                                    organization = formData.organization.takeIf { it.isNotBlank() },
                                    role = formData.role.takeIf { it.isNotBlank() },
                                    ticketType = formData.ticketType,
                                    dietary = formData.dietary.takeIf { it.isNotBlank() },
                                    accessibility = formData.accessibility.takeIf { it.isNotBlank() },
                                    tshirtSize = formData.tshirtSize.takeIf { it.isNotBlank() },
                                    hearAbout = formData.hearAbout,
                                    hearAboutOther = formData.hearAboutOther.takeIf { it.isNotBlank() },
                                    notes = formData.notes.takeIf { it.isNotBlank() }
                                )
                                
                                val response = ApiClient.createCheckoutSession(request)
                                window.location.href = response.url
                            } catch (e: Exception) {
                                errorMessage = "Payment failed: ${e.message}"
                            } finally {
                                isLoading = false
                            }
                        }
                    }
                )
            }
        }
        
        item {
            NavigationButtons(
                currentStep = currentStep,
                totalSteps = registrationConfig.steps.size,
                canProceed = canProceedToNextStep(currentStep, formData),
                onNext = { currentStep++ },
                onPrevious = { currentStep-- }
            )
        }
    }
}

@Composable
private fun RegistrationHeader(currentStep: Int, steps: List<String>) {
    Card {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Registration",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            LinearProgressIndicator(
                progress = (currentStep + 1) / steps.size.toFloat(),
                modifier = Modifier.fillMaxWidth()
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = "Step ${currentStep + 1} of ${steps.size}: ${steps[currentStep]}",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Composable
private fun AttendeeInfoStep(
    formData: RegistrationFormData,
    onFormDataChange: (RegistrationFormData) -> Unit,
    fields: FieldLabels
) {
    Card {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Personal Information",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            
            OutlinedTextField(
                value = formData.firstName,
                onValueChange = { onFormDataChange(formData.copy(firstName = it)) },
                label = { Text(fields.firstName) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            
            OutlinedTextField(
                value = formData.lastName,
                onValueChange = { onFormDataChange(formData.copy(lastName = it)) },
                label = { Text(fields.lastName) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            
            OutlinedTextField(
                value = formData.email,
                onValueChange = { onFormDataChange(formData.copy(email = it)) },
                label = { Text(fields.email) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            
            OutlinedTextField(
                value = formData.phone,
                onValueChange = { onFormDataChange(formData.copy(phone = it)) },
                label = { Text(fields.phone) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            
            OutlinedTextField(
                value = formData.organization,
                onValueChange = { onFormDataChange(formData.copy(organization = it)) },
                label = { Text(fields.organization) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            
            OutlinedTextField(
                value = formData.role,
                onValueChange = { onFormDataChange(formData.copy(role = it)) },
                label = { Text(fields.role) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
        }
    }
}

@Composable
private fun TicketSelectionStep(
    formData: RegistrationFormData,
    onFormDataChange: (RegistrationFormData) -> Unit,
    ticketTypes: List<String>
) {
    Card {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Select Ticket Type",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            
            ticketTypes.forEach { ticketType ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = formData.ticketType == ticketType,
                        onClick = { onFormDataChange(formData.copy(ticketType = ticketType)) }
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(ticketType)
                }
            }
        }
    }
}

@Composable
private fun AddonsStep(
    formData: RegistrationFormData,
    onFormDataChange: (RegistrationFormData) -> Unit,
    dietaryOptions: List<String>,
    tshirtSizes: List<String>
) {
    Card {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Additional Information",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            
            // Dietary restrictions
            Text(
                text = "Dietary Restrictions",
                style = MaterialTheme.typography.titleMedium
            )
            
            var expandedDietary by remember { mutableStateOf(false) }
            ExposedDropdownMenuBox(
                expanded = expandedDietary,
                onExpandedChange = { expandedDietary = it }
            ) {
                OutlinedTextField(
                    value = formData.dietary,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Select dietary preference") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedDietary) },
                    modifier = Modifier.fillMaxWidth()
                )
                
                ExposedDropdownMenu(
                    expanded = expandedDietary,
                    onDismissRequest = { expandedDietary = false }
                ) {
                    dietaryOptions.forEach { option ->
                        DropdownMenuItem(
                            text = { Text(option) },
                            onClick = {
                                onFormDataChange(formData.copy(dietary = option))
                                expandedDietary = false
                            }
                        )
                    }
                }
            }
            
            // T-shirt size
            Text(
                text = "T-Shirt Size",
                style = MaterialTheme.typography.titleMedium
            )
            
            var expandedTshirt by remember { mutableStateOf(false) }
            ExposedDropdownMenuBox(
                expanded = expandedTshirt,
                onExpandedChange = { expandedTshirt = it }
            ) {
                OutlinedTextField(
                    value = formData.tshirtSize,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Select t-shirt size") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedTshirt) },
                    modifier = Modifier.fillMaxWidth()
                )
                
                ExposedDropdownMenu(
                    expanded = expandedTshirt,
                    onDismissRequest = { expandedTshirt = false }
                ) {
                    tshirtSizes.forEach { size ->
                        DropdownMenuItem(
                            text = { Text(size) },
                            onClick = {
                                onFormDataChange(formData.copy(tshirtSize = size))
                                expandedTshirt = false
                            }
                        )
                    }
                }
            }
            
            // Accessibility needs
            OutlinedTextField(
                value = formData.accessibility,
                onValueChange = { onFormDataChange(formData.copy(accessibility = it)) },
                label = { Text("Accessibility Needs") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 2
            )
        }
    }
}

@Composable
private fun SurveyStep(
    formData: RegistrationFormData,
    onFormDataChange: (RegistrationFormData) -> Unit,
    hearAboutOptions: List<String>,
    fields: FieldLabels
) {
    Card {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Survey",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            
            Text(
                text = fields.hearAbout,
                style = MaterialTheme.typography.titleMedium
            )
            
            hearAboutOptions.forEach { option ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = formData.hearAbout == option,
                        onClick = { onFormDataChange(formData.copy(hearAbout = option)) }
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(option)
                }
            }
            
            if (formData.hearAbout == "Other") {
                OutlinedTextField(
                    value = formData.hearAboutOther ?: "",
                    onValueChange = { onFormDataChange(formData.copy(hearAboutOther = it)) },
                    label = { Text("Please specify") },
                    modifier = Modifier.fillMaxWidth()
                )
            }
            
            OutlinedTextField(
                value = formData.notes,
                onValueChange = { onFormDataChange(formData.copy(notes = it)) },
                label = { Text(fields.notes) },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3
            )
        }
    }
}

@Composable
private fun ReviewStep(
    formData: RegistrationFormData,
    fields: FieldLabels
) {
    Card {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Review Your Information",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            
            ReviewSection("Personal Information", listOf(
                "${fields.firstName}: ${formData.firstName}",
                "${fields.lastName}: ${formData.lastName}",
                "${fields.email}: ${formData.email}",
                "${fields.phone}: ${formData.phone}",
                "${fields.organization}: ${formData.organization.ifBlank { "N/A" }}",
                "${fields.role}: ${formData.role.ifBlank { "N/A" }}"
            ))
            
            ReviewSection("Ticket Information", listOf(
                "${fields.ticketType}: ${formData.ticketType}",
                "${fields.dietary}: ${formData.dietary.ifBlank { "None" }}",
                "${fields.tshirtSize}: ${formData.tshirtSize.ifBlank { "N/A" }}",
                "${fields.accessibility}: ${formData.accessibility.ifBlank { "None" }}"
            ))
            
            ReviewSection("Survey", listOf(
                "${fields.hearAbout}: ${formData.hearAbout}${if (formData.hearAboutOther?.isNotBlank() == true) " - ${formData.hearAboutOther}" else ""}",
                "${fields.notes}: ${formData.notes.ifBlank { "None" }}"
            ))
        }
    }
}

@Composable
private fun ReviewSection(title: String, items: List<String>) {
    Column {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        items.forEach { item ->
            Text(
                text = item,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(start = 16.dp, bottom = 4.dp)
            )
        }
    }
}

@Composable
private fun PaymentStep(
    formData: RegistrationFormData,
    isLoading: Boolean,
    errorMessage: String?,
    onPayment: () -> Unit
) {
    Card {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Payment",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            
            Text(
                text = "You will be redirected to Stripe to complete your payment securely. " +
                       "Your registration will be confirmed once payment is completed.",
                style = MaterialTheme.typography.bodyMedium
            )
            
            if (errorMessage != null) {
                Text(
                    text = errorMessage,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            
            Button(
                onClick = onPayment,
                modifier = Modifier.fillMaxWidth(),
                enabled = !isLoading
            ) {
                if (isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(16.dp),
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                }
                Text(if (isLoading) "Processing..." else "Proceed to Payment")
            }
        }
    }
}

@Composable
private fun NavigationButtons(
    currentStep: Int,
    totalSteps: Int,
    canProceed: Boolean,
    onNext: () -> Unit,
    onPrevious: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        if (currentStep > 0) {
            OutlinedButton(onClick = onPrevious) {
                Text("Previous")
            }
        } else {
            Spacer(modifier = Modifier.width(80.dp))
        }
        
        if (currentStep < totalSteps - 1) {
            Button(
                onClick = onNext,
                enabled = canProceed
            ) {
                Text("Next")
            }
        }
    }
}

private fun canProceedToNextStep(step: Int, formData: RegistrationFormData): Boolean {
    return when (step) {
        0 -> formData.firstName.isNotBlank() && 
              formData.lastName.isNotBlank() && 
              formData.email.isNotBlank() && 
              formData.phone.isNotBlank()
        1 -> formData.ticketType.isNotBlank()
        2 -> true // Add-ons are optional
        3 -> formData.hearAbout.isNotBlank() &&
              (formData.hearAbout != "Other" || formData.hearAboutOther?.isNotBlank() == true)
        4 -> true // Review step
        else -> true
    }
}

data class RegistrationFormData(
    val firstName: String = "",
    val lastName: String = "",
    val email: String = "",
    val phone: String = "",
    val organization: String = "",
    val role: String = "",
    val ticketType: String = "",
    val dietary: String = "",
    val accessibility: String = "",
    val tshirtSize: String = "",
    val hearAbout: String = "",
    val hearAboutOther: String? = null,
    val notes: String = ""
)
