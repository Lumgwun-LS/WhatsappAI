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
    override fun launchHostedAuth(isSignUp: Boolean, onResult: (Boolean, String?, ClerkProfile?) -> Unit) {
        val profile = ClerkProfile(
            clerkId = "user_clerk_desktop_2026",
            email = "desktop.customer@awajimaa.com",
            firstName = "Awajimaa",
            lastName = "Desktop User"
        )
        onResult(true, null, profile)
    }

    override fun signOut(onResult: (Boolean) -> Unit) {
        onResult(true)
    }

    override fun getCurrentProfile(): ClerkProfile? {
        return ClerkProfile(clerkId = "user_clerk_desktop_2026", email = "desktop.customer@awajimaa.com")
    }
}
