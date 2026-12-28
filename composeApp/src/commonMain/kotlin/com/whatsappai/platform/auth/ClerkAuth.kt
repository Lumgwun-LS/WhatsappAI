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
    val provider: String = "Clerk",
    val syncedAt: Long = 0L
)

interface ClerkAuthHandler {
    fun launchHostedAuth(isSignUp: Boolean, onResult: (Boolean, String?, ClerkProfile?) -> Unit)
    fun signOut(onResult: (Boolean) -> Unit)
    fun getCurrentProfile(): ClerkProfile?
}

@Composable
expect fun rememberClerkAuthHandler(): ClerkAuthHandler
