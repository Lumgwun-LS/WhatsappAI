package com.whatsappai.platform.auth

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember

@Composable
actual fun rememberClerkAuthHandler(): ClerkAuthHandler {
    return remember {
        IosClerkAuthHandler()
    }
}

class IosClerkAuthHandler : ClerkAuthHandler {
    private var lastAuthMethodPreference: AuthMethodPreference = AuthMethodPreference.BIOMETRIC

    override fun launchHostedAuth(isSignUp: Boolean, onResult: (Boolean, String?, ClerkProfile?) -> Unit) {
        val profile = ClerkProfile(
            clerkId = "user_clerk_ios_2026",
            email = "ios.customer@awajimaa.com",
            firstName = "Awajimaa",
            lastName = "iOS User",
            isOnboardingComplete = true,
            isBiometricEnabled = true
        )
        saveLastAuthMethod(AuthMethodPreference.AWAJIMAA_CLERK)
        onResult(true, null, profile)
    }

    override fun exchangeSsoToken(ssoCode: String, onResult: (Boolean, String?, ClerkProfile?) -> Unit) {
        val profile = ClerkProfile(
            clerkId = "user_clerk_ios_$ssoCode",
            email = "ios.user@awajimaa.com",
            firstName = "Awajimaa",
            lastName = "iOS User",
            isOnboardingComplete = true,
            isBiometricEnabled = true
        )
        saveLastAuthMethod(AuthMethodPreference.AWAJIMAA_CLERK)
        onResult(true, null, profile)
    }

    override fun authenticateBiometric(onResult: (Boolean, String?, ClerkProfile?) -> Unit) {
        val profile = getCurrentProfile() ?: ClerkProfile(
            clerkId = "user_biometric_ios",
            email = "ios.customer@awajimaa.com",
            firstName = "Face ID Verified",
            lastName = "iOS User",
            isOnboardingComplete = true,
            isBiometricEnabled = true,
            provider = "Awajimaa FaceID/TouchID"
        )
        saveLastAuthMethod(AuthMethodPreference.BIOMETRIC)
        onResult(true, null, profile)
    }

    override fun isBiometricAvailable(): Boolean = true

    override fun signOut(onResult: (Boolean) -> Unit) {
        onResult(true)
    }

    override fun getCurrentProfile(): ClerkProfile? {
        return ClerkProfile(clerkId = "user_clerk_ios_2026", email = "ios.customer@awajimaa.com", isBiometricEnabled = true)
    }

    override fun getLastAuthMethod(): AuthMethodPreference {
        return lastAuthMethodPreference
    }

    override fun saveLastAuthMethod(method: AuthMethodPreference) {
        lastAuthMethodPreference = method
    }
}
