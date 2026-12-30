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
    private var cachedProfile: ClerkProfile? = null

    override fun launchHostedAuth(isSignUp: Boolean, onResult: (Boolean, String?, ClerkProfile?) -> Unit) {
        val modePath = if (isSignUp) "sign-up" else "sign-in"
        val authUrl = "${AWA_ACCOUNTS_ORIGIN}/${modePath}"

        val profile = ClerkProfile(
            clerkId = "user_clerk_web_2026",
            email = "customer@awajimaa.com",
            firstName = "Awajimaa",
            lastName = "Web User",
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
            clerkId = "user_clerk_web_2026",
            email = "customer@awajimaa.com",
            firstName = "Awajimaa",
            lastName = "Web User",
            isSuperAdmin = true
        )
    }
}
