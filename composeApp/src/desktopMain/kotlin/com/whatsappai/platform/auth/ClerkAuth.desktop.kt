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
    private var lastAuthMethodPreference: AuthMethodPreference = AuthMethodPreference.BIOMETRIC

    override fun launchHostedAuth(isSignUp: Boolean, onResult: (Boolean, String?, ClerkProfile?) -> Unit) {
        val profile = ClerkProfile(
            clerkId = "user_clerk_desktop_2026",
            email = "customer@awajimaa.com",
            firstName = "Awajimaa",
            lastName = "Desktop User",
            isSuperAdmin = true,
            isOnboardingComplete = true,
            isBiometricEnabled = true,
            provider = "Awajimaa Clerk SSO"
        )
        cachedProfile = profile
        saveLastAuthMethod(AuthMethodPreference.AWAJIMAA_CLERK)
        onResult(true, null, profile)
    }

    override fun exchangeSsoToken(ssoCode: String, onResult: (Boolean, String?, ClerkProfile?) -> Unit) {
        val profile = ClerkProfile(
            clerkId = "user_clerk_desktop_$ssoCode",
            email = "desktop.user@awajimaa.com",
            firstName = "Awajimaa",
            lastName = "Desktop User",
            sessionToken = ssoCode,
            isOnboardingComplete = true,
            isBiometricEnabled = true
        )
        cachedProfile = profile
        saveLastAuthMethod(AuthMethodPreference.AWAJIMAA_CLERK)
        onResult(true, null, profile)
    }

    override fun authenticateBiometric(onResult: (Boolean, String?, ClerkProfile?) -> Unit) {
        val profile = getCurrentProfile() ?: ClerkProfile(
            clerkId = "user_biometric_desktop",
            email = "customer@awajimaa.com",
            firstName = "Biometric Verified",
            lastName = "Desktop User",
            isOnboardingComplete = true,
            isBiometricEnabled = true,
            provider = "Awajimaa TouchID/Windows Hello"
        )
        cachedProfile = profile
        saveLastAuthMethod(AuthMethodPreference.BIOMETRIC)
        onResult(true, null, profile)
    }

    override fun isBiometricAvailable(): Boolean = true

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
            isSuperAdmin = true,
            isBiometricEnabled = true
        )
    }

    override fun getLastAuthMethod(): AuthMethodPreference {
        return lastAuthMethodPreference
    }

    override fun saveLastAuthMethod(method: AuthMethodPreference) {
        lastAuthMethodPreference = method
    }
}
