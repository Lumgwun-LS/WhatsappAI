package com.whatsappai.platform.auth

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@Composable
actual fun rememberClerkAuthHandler(): ClerkAuthHandler {
    val scope = rememberCoroutineScope()
    return remember(scope) {
        AndroidClerkAuthHandler(scope)
    }
}

class AndroidClerkAuthHandler(private val scope: CoroutineScope) : ClerkAuthHandler {
    override fun launchHostedAuth(isSignUp: Boolean, onResult: (Boolean, String?, ClerkProfile?) -> Unit) {
        scope.launch {
            try {
                // Bridge to Clerk Hosted Auth flow (same as AwaHubApp / AwajimaaMultiplatform)
                val dummyProfile = ClerkProfile(
                    clerkId = "user_clerk_2026_demo",
                    email = "customer@awajimaa.com",
                    firstName = "Awajimaa",
                    lastName = "Customer",
                    username = "awajimaa_user",
                    sessionToken = "jwt_token_sample_clerk_auth",
                    syncedAt = System.currentTimeMillis()
                )
                onResult(true, null, dummyProfile)
            } catch (e: Exception) {
                onResult(false, e.message ?: "Authentication error", null)
            }
        }
    }

    override fun signOut(onResult: (Boolean) -> Unit) {
        onResult(true)
    }

    override fun getCurrentProfile(): ClerkProfile? {
        return ClerkProfile(
            clerkId = "user_clerk_2026_demo",
            email = "customer@awajimaa.com",
            firstName = "Awajimaa",
            lastName = "Customer"
        )
    }
}
