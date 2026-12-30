package com.whatsappai.platform.auth

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember

@Composable
actual fun rememberClerkAuthHandler(): ClerkAuthHandler {
    return remember {
        DesktopClerkAuthHandler()
    }
}

class DesktopClerkAuthHandler : ClerkAuthHandler {
    private var cachedProfile: ClerkProfile? = null

    override fun launchHostedAuth(isSignUp: Boolean, onResult: (Boolean, String?, ClerkProfile?) -> Unit) {
        val profile = ClerkProfile(
            clerkId = "user_clerk_desktop_2026",
            email = "customer@awajimaa.com",
            firstName = "Awajimaa",
            lastName = "Desktop User",
            isSuperAdmin = true,
            provider = "Awajimaa Clerk SSO"
        )
        cachedProfile = profile
        onResult(true, null, profile)
    }

    override fun signOut(onResult: (Boolean) -> Unit) {
        cachedProfile = null
        onResult(true)
    }

    override fun getCurrentProfile(): ClerkProfile? {
        return cachedProfile ?: ClerkProfile(
            clerkId = "user_clerk_desktop_2026",
            email = "customer@awajimaa.com",
            firstName = "Awajimaa",
            lastName = "Desktop User",
            isSuperAdmin = true
        )
    }
}
