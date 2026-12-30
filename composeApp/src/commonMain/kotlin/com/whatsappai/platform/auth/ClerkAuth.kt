package com.whatsappai.platform.auth

import androidx.compose.runtime.Composable
import kotlinx.serialization.Serializable

@Serializable
data class ClerkProfile(
    val clerkId: String = "",
    val email: String? = null,
    val firstName: String? = null,
    val lastName: String? = null,
    val username: String? = null,
    val imageUrl: String? = null,
    val phone: String? = null,
    val sessionToken: String? = null,
    val isSuperAdmin: Boolean = false,
    val isMinistryAdmin: Boolean = false,
    val provider: String = "Awajimaa Clerk SSO",
    val syncedAt: Long = System.currentTimeMillis()
)

interface ClerkAuthHandler {
    fun launchHostedAuth(isSignUp: Boolean, onResult: (Boolean, String?, ClerkProfile?) -> Unit)
    fun signOut(onResult: (Boolean) -> Unit)
    fun getCurrentProfile(): ClerkProfile?
}

const val AWA_ACCOUNTS_ORIGIN = "https://accounts.awajimaa.com"
const val AWA_API_BASE = "https://api.awajimaaai.com/api"

@Composable
expect fun rememberClerkAuthHandler(): ClerkAuthHandler
