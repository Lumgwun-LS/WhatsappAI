package com.whatsappai.platform.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.whatsappai.platform.auth.*

@Composable
fun AuthScreen(
    onAuthenticated: (ClerkProfile) -> Unit
) {
    val clerkAuthHandler = rememberClerkAuthHandler()
    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    
    // Persistent Login Preference & Biometric Capability
    val lastAuthMethod by remember { mutableStateOf(clerkAuthHandler.getLastAuthMethod()) }
    val isBiometricAvailable by remember { mutableStateOf(clerkAuthHandler.isBiometricAvailable()) }
    
    // Onboarding State
    var onboardingState by remember { mutableStateOf<OnboardingState?>(null) }

    // Persistent Active Session Auto-Login Check (User never logged out)
    LaunchedEffect(Unit) {
        val existingProfile = clerkAuthHandler.getCurrentProfile()
        if (existingProfile != null && existingProfile.isOnboardingComplete && !existingProfile.organizationName.isNullOrBlank()) {
            onAuthenticated(existingProfile)
        }
    }

    // If in Onboarding flow, render step completion with pre-filled Clerk profile
    onboardingState?.let { state ->
        OnboardingFlowScreen(
            state = state,
            onComplete = { finalProfile ->
                onAuthenticated(finalProfile)
            }
        )
        return
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier
                .width(460.dp)
                .padding(24.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(28.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Login Recency Indicator Badge
                if (lastAuthMethod == AuthMethodPreference.AWAJIMAA_CLERK || lastAuthMethod == AuthMethodPreference.BIOMETRIC) {
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.8f),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 20.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("💡", style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(end = 8.dp))
                            Text(
                                text = "You last logged in with Awajimaa. Tap below to sign in instantly with your single Awajimaa account.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }

                Text(
                    text = "Awajimaa Accounts Portal",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "https://accounts.awajimaa.com • Single SSO Account",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                    modifier = Modifier.padding(bottom = 24.dp)
                )

                errorMessage?.let { error ->
                    Surface(
                        color = MaterialTheme.colorScheme.errorContainer,
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp)
                    ) {
                        Text(
                            text = error,
                            color = MaterialTheme.colorScheme.onErrorContainer,
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }

                // Biometric Instant Login Option (Fingerprint / Face ID)
                if (isBiometricAvailable) {
                    Button(
                        onClick = {
                            isLoading = true
                            errorMessage = null
                            clerkAuthHandler.authenticateBiometric { success, error, profile ->
                                isLoading = false
                                if (success && profile != null) {
                                    onAuthenticated(profile)
                                } else {
                                    errorMessage = error ?: "Biometric authentication failed"
                                }
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        shape = RoundedCornerShape(10.dp),
                        enabled = !isLoading
                    ) {
                        Text("☝️ Sign In with Fingerprint / Face ID", fontWeight = FontWeight.Bold)
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                }

                // Primary Awajimaa Clerk SSO Authentication Button
                Button(
                    onClick = {
                        isLoading = true
                        errorMessage = null
                        clerkAuthHandler.launchHostedAuth(isSignUp = false) { success, error, profile ->
                            isLoading = false
                            if (success && profile != null) {
                                clerkAuthHandler.saveLastAuthMethod(AuthMethodPreference.AWAJIMAA_CLERK)
                                if (profile.isOnboardingComplete && !profile.organizationName.isNullOrBlank()) {
                                    onAuthenticated(profile)
                                } else {
                                    onboardingState = OnboardingState(step = 1, verifiedClerkProfile = profile)
                                }
                            } else {
                                errorMessage = error ?: "Sign in failed"
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(10.dp),
                    enabled = !isLoading
                ) {
                    if (isLoading) {
                        CircularProgressIndicator(modifier = Modifier.size(24.dp), color = Color.White)
                    } else {
                        Text("Sign In with Awajimaa Account", fontWeight = FontWeight.Bold)
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedButton(
                    onClick = {
                        isLoading = true
                        errorMessage = null
                        clerkAuthHandler.launchHostedAuth(isSignUp = true) { success, error, profile ->
                            isLoading = false
                            if (success && profile != null) {
                                clerkAuthHandler.saveLastAuthMethod(AuthMethodPreference.AWAJIMAA_CLERK)
                                onboardingState = OnboardingState(step = 1, verifiedClerkProfile = profile)
                            } else {
                                errorMessage = error ?: "Registration failed"
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(10.dp),
                    enabled = !isLoading
                ) {
                    Text("Create New Awajimaa Account", fontWeight = FontWeight.Bold)
                }

                Spacer(modifier = Modifier.height(24.dp))
                HorizontalDivider()
                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "SSO Verification Endpoint:",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                )
                Text(
                    text = "https://api.awajimaaai.com/api/sso/exchange",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@Composable
fun OnboardingFlowScreen(
    state: OnboardingState,
    onComplete: (ClerkProfile) -> Unit
) {
    var step by remember { mutableStateOf(state.step) }
    val profile = state.verifiedClerkProfile ?: ClerkProfile(email = "user@awajimaa.com", firstName = "Awajimaa", lastName = "User")
    
    // World Countries list with auto-detected country at top
    val countryList = remember { defaultWorldCountries }
    var selectedCountry by remember { mutableStateOf(countryList.first { it.isAutoDetected }) }
    var isCountryDropdownExpanded by remember { mutableStateOf(false) }

    var orgNameInput by remember { mutableStateOf("${profile.firstName ?: "My"}'s Organization") }
    var phoneNumberInput by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier
                .width(520.dp)
                .padding(24.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(28.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Welcome, ${profile.firstName ?: "User"}!",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Step $step of 2 — Complete your Organization & Phone Setup",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 20.dp)
                )

                if (step == 1) {
                    Text("Verified Awajimaa Account (Clerk SSO):", fontWeight = FontWeight.SemiBold, modifier = Modifier.align(Alignment.Start))
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = profile.email ?: "",
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Email Address (Clerk Verified)") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    OutlinedTextField(
                        value = "${profile.firstName ?: ""} ${profile.lastName ?: ""}".trim(),
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Legal Name (Awajimaa Account)") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(20.dp))
                    Button(
                        onClick = { step = 2 },
                        modifier = Modifier.fillMaxWidth().height(48.dp)
                    ) {
                        Text("Continue to Organization & Phone Details")
                    }
                } else {
                    Text("Select Country & Organization Details:", fontWeight = FontWeight.SemiBold, modifier = Modifier.align(Alignment.Start))
                    Spacer(modifier = Modifier.height(12.dp))

                    // World Country Dropdown Selection
                    Box(modifier = Modifier.fillMaxWidth()) {
                        OutlinedTextField(
                            value = "${selectedCountry.flagEmoji} ${selectedCountry.name} (${selectedCountry.dialCode})${if (selectedCountry.isAutoDetected) " • Auto-Detected" else ""}",
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Select Country") },
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { isCountryDropdownExpanded = true }
                        )

                        DropdownMenu(
                            expanded = isCountryDropdownExpanded,
                            onDismissRequest = { isCountryDropdownExpanded = false },
                            modifier = Modifier.width(440.dp)
                        ) {
                            countryList.forEach { country ->
                                DropdownMenuItem(
                                    text = {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text("${country.flagEmoji} ${country.name} (${country.dialCode})")
                                            if (country.isAutoDetected) {
                                                Surface(
                                                    color = MaterialTheme.colorScheme.primaryContainer,
                                                    shape = RoundedCornerShape(4.dp)
                                                ) {
                                                    Text(
                                                        text = "Auto-Detected",
                                                        style = MaterialTheme.typography.labelSmall,
                                                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                                    )
                                                }
                                            }
                                        }
                                    },
                                    onClick = {
                                        selectedCountry = country
                                        isCountryDropdownExpanded = false
                                    }
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Phone Number Input with Auto-Filled Country Dial Code
                    OutlinedTextField(
                        value = phoneNumberInput,
                        onValueChange = { phoneNumberInput = it },
                        label = { Text("Phone Number") },
                        prefix = { Text("${selectedCountry.dialCode} ") },
                        placeholder = { Text("8012345678") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Organization Name Input
                    OutlinedTextField(
                        value = orgNameInput,
                        onValueChange = { orgNameInput = it },
                        label = { Text("Organization Name") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    Button(
                        onClick = {
                            val fullPhone = "${selectedCountry.dialCode}${phoneNumberInput.removePrefix("0").trim()}"
                            val updatedProfile = profile.copy(
                                isOnboardingComplete = true,
                                isBiometricEnabled = true,
                                country = selectedCountry.name,
                                countryCode = selectedCountry.dialCode,
                                organizationName = orgNameInput,
                                phone = fullPhone
                            )
                            onComplete(updatedProfile)
                        },
                        modifier = Modifier.fillMaxWidth().height(50.dp),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text("Complete Setup & Launch Dashboard 🚀", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
