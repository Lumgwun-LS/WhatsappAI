package com.whatsappai.platform.auth

import androidx.compose.runtime.Composable
import kotlinx.serialization.Serializable

@Serializable
enum class AuthMethodPreference {
    AWAJIMAA_CLERK,
    EMAIL_PASSWORD,
    BIOMETRIC
}

@Serializable
data class CountryInfo(
    val name: String,
    val code: String,
    val dialCode: String,
    val flagEmoji: String,
    val isAutoDetected: Boolean = false
)

val defaultWorldCountries = listOf(
    CountryInfo("Nigeria", "NG", "+234", "🇳🇬", isAutoDetected = true),
    CountryInfo("United States", "US", "+1", "🇺🇸"),
    CountryInfo("United Kingdom", "GB", "+44", "🇬🇧"),
    CountryInfo("Canada", "CA", "+1", "🇨🇦"),
    CountryInfo("Ghana", "GH", "+233", "🇬🇭"),
    CountryInfo("Kenya", "KE", "+254", "🇰🇪"),
    CountryInfo("South Africa", "ZA", "+27", "🇿🇦"),
    CountryInfo("United Arab Emirates", "AE", "+971", "🇦🇪"),
    CountryInfo("India", "IN", "+91", "🇮🇳"),
    CountryInfo("Germany", "DE", "+49", "🇩🇪"),
    CountryInfo("France", "FR", "+33", "🇫🇷"),
    CountryInfo("Australia", "AU", "+61", "🇦🇺"),
    CountryInfo("Brazil", "BR", "+55", "🇧🇷")
)

@Serializable
data class ClerkProfile(
    val clerkId: String = "",
    val email: String? = null,
    val firstName: String? = null,
    val lastName: String? = null,
    val username: String? = null,
    val imageUrl: String? = null,
    val phone: String? = null,
    val country: String? = "Nigeria",
    val countryCode: String? = "+234",
    val organizationName: String? = null,
    val sessionToken: String? = null,
    val isSuperAdmin: Boolean = false,
    val isMinistryAdmin: Boolean = false,
    val isOnboardingComplete: Boolean = true,
    val isBiometricEnabled: Boolean = true,
    val provider: String = "Awajimaa Clerk SSO",
    val syncedAt: Long = System.currentTimeMillis()
)

@Serializable
data class OnboardingState(
    val step: Int = 1, // 1: Profile Verification, 2: Country, Phone & Organization Setup
    val isComplete: Boolean = false,
    val verifiedClerkProfile: ClerkProfile? = null,
    val selectedCountry: String = "Nigeria",
    val countryCode: String = "+234",
    val organizationName: String = "",
    val whatsappNumber: String = ""
)

interface ClerkAuthHandler {
    fun launchHostedAuth(isSignUp: Boolean, onResult: (Boolean, String?, ClerkProfile?) -> Unit)
    fun exchangeSsoToken(ssoCode: String, onResult: (Boolean, String?, ClerkProfile?) -> Unit)
    fun authenticateBiometric(onResult: (Boolean, String?, ClerkProfile?) -> Unit)
    fun isBiometricAvailable(): Boolean
    fun signOut(onResult: (Boolean) -> Unit)
    fun getCurrentProfile(): ClerkProfile?
    fun getLastAuthMethod(): AuthMethodPreference
    fun saveLastAuthMethod(method: AuthMethodPreference)
}

const val AWA_ACCOUNTS_ORIGIN = "https://accounts.awajimaa.com"
const val AWA_SIGN_IN_URL = "https://accounts.awajimaa.com/sign-in"
const val AWA_SIGN_UP_URL = "https://accounts.awajimaa.com/sign-up"
const val AWA_SSO_EXCHANGE_URL = "https://api.awajimaaai.com/api/sso/exchange"

@Composable
expect fun rememberClerkAuthHandler(): ClerkAuthHandler
