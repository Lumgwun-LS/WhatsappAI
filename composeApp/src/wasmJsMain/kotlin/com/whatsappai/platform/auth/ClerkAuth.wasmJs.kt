package com.whatsappai.platform.auth

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember

@Composable
actual fun rememberClerkAuthHandler(): ClerkAuthHandler {
    return remember {
        WasmClerkAuthHandler()
    }
}

class WasmClerkAuthHandler : ClerkAuthHandler {
    override fun launchHostedAuth(isSignUp: Boolean, onResult: (Boolean, String?, ClerkProfile?) -> Unit) {
        val profile = ClerkProfile(
            clerkId = "user_clerk_web_2026",
            email = "web.customer@awajimaa.com",
            firstName = "Awajimaa",
            lastName = "Web User"
        )
        onResult(true, null, profile)
    }

    override fun signOut(onResult: (Boolean) -> Unit) {
        onResult(true)
    }

    override fun getCurrentProfile(): ClerkProfile? {
        return ClerkProfile(clerkId = "user_clerk_web_2026", email = "web.customer@awajimaa.com")
    }
}
