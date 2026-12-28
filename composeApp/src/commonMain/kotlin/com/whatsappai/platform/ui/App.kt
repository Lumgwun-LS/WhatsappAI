package com.whatsappai.platform.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.whatsappai.platform.auth.ClerkProfile
import com.whatsappai.platform.auth.rememberClerkAuthHandler
import com.whatsappai.platform.ui.screens.*
import com.whatsappai.platform.ui.theme.WhatsappAITheme

enum class NavigationItem(val title: String) {
    DASHBOARD("Overview"),
    WHATSAPP_GATEWAY("WhatsApp Gateway"),
    AI_AGENT("AI Agent & RAG"),
    AUTOMATION("Automation Engine"),
    TRANSACTIONS("Transactions & OTP"),
    DEVELOPER("Developer Platform"),
    ANALYTICS("Analytics & Reports")
}

@Composable
fun App() {
    val clerkAuthHandler = rememberClerkAuthHandler()
    var authenticatedProfile by remember { mutableStateOf<ClerkProfile?>(clerkAuthHandler.getCurrentProfile()) }
    var currentItem by remember { mutableStateOf(NavigationItem.DASHBOARD) }

    WhatsappAITheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            if (authenticatedProfile == null) {
                AuthScreen(
                    onAuthenticated = { profile ->
                        authenticatedProfile = profile
                    }
                )
            } else {
                Row(modifier = Modifier.fillMaxSize()) {
                    // Navigation Sidebar
                    Card(
                        modifier = Modifier
                            .width(260.dp)
                            .fillMaxHeight(),
                        shape = RoundedCornerShape(0.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(20.dp)
                        ) {
                            Text(
                                text = "Une AI",
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "Business Automation Platform",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                                modifier = Modifier.padding(bottom = 24.dp)
                            )

                            NavigationItem.entries.forEach { item ->
                                val isSelected = currentItem == item
                                Surface(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 4.dp)
                                        .clickable { currentItem = item },
                                    shape = RoundedCornerShape(8.dp),
                                    color = if (isSelected) MaterialTheme.colorScheme.primaryContainer else Color.Transparent
                                ) {
                                    Text(
                                        text = item.title,
                                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                        color = if (isSelected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.weight(1f))

                            Divider(modifier = Modifier.padding(vertical = 12.dp))
                            
                            // Logged-in Clerk User Profile Info
                            Text(
                                text = "User: ${authenticatedProfile?.email ?: "customer@awajimaa.com"}",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                text = "Clerk SSO Active • Spring Boot Synced",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary
                            )

                            Spacer(modifier = Modifier.height(8.dp))
                            TextButton(
                                onClick = {
                                    clerkAuthHandler.signOut {
                                        authenticatedProfile = null
                                    }
                                },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Sign Out", color = MaterialTheme.colorScheme.error)
                            }
                        }
                    }

                    // Main Content Area
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                    ) {
                        when (currentItem) {
                            NavigationItem.DASHBOARD -> DashboardScreen()
                            NavigationItem.WHATSAPP_GATEWAY -> WhatsAppGatewayScreen()
                            NavigationItem.AI_AGENT -> AIAgentScreen()
                            NavigationItem.AUTOMATION -> AutomationScreen()
                            NavigationItem.TRANSACTIONS -> TransactionsScreen()
                            NavigationItem.DEVELOPER -> DeveloperScreen()
                            NavigationItem.ANALYTICS -> AnalyticsScreen()
                        }
                    }
                }
            }
        }
    }
}
