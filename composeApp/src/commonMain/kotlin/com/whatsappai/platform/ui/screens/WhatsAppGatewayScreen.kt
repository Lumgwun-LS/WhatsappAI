package com.whatsappai.platform.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun WhatsAppGatewayScreen() {
    var selectedTab by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Text(
            text = "WhatsApp Gateway",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Official Meta Cloud API Webhooks, Live Inbox & Intelligent Human Handoff Tickets",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
            modifier = Modifier.padding(bottom = 16.dp)
        )

        TabRow(selectedTabIndex = selectedTab) {
            Tab(selected = selectedTab == 0, onClick = { selectedTab = 0 }) {
                Text("Live Conversations", modifier = Modifier.padding(12.dp))
            }
            Tab(selected = selectedTab == 1, onClick = { selectedTab = 1 }) {
                Text("Human Handoff Tickets", modifier = Modifier.padding(12.dp))
            }
            Tab(selected = selectedTab == 2, onClick = { selectedTab = 2 }) {
                Text("Phone Numbers", modifier = Modifier.padding(12.dp))
            }
            Tab(selected = selectedTab == 3, onClick = { selectedTab = 3 }) {
                Text("Message Templates", modifier = Modifier.padding(12.dp))
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        when (selectedTab) {
            0 -> LiveConversationsTab()
            1 -> HumanHandoffTicketsTab()
            2 -> PhoneNumbersTab()
            3 -> MessageTemplatesTab()
        }
    }
}

@Composable
fun LiveConversationsTab() {
    var isAiPaused by remember { mutableStateOf(false) }

    Row(
        modifier = Modifier.fillMaxSize(),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Conversation List
        Card(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight(),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Active Chats", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(12.dp))
                LazyColumn {
                    items(
                        listOf(
                            Triple("Chidi Okafor", "Can I pay now and collect tomorrow?", "10:32 PM"),
                            Triple("Emeka Nnamdi", "I paid yesterday, but product hasn't arrived (Ticket #4029)", "10:15 PM"),
                            Triple("Grace Bello", "Please send receipt for transaction #8492", "09:15 PM")
                        )
                    ) { (name, lastMsg, time) ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { }
                                .padding(vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(CircleShape)
                                    .background(MaterialTheme.colorScheme.primaryContainer),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(name.take(1), fontWeight = FontWeight.Bold)
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(name, fontWeight = FontWeight.SemiBold)
                                Text(lastMsg, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f), maxLines = 1)
                            }
                            Text(time, style = MaterialTheme.typography.labelSmall)
                        }
                        Divider(modifier = Modifier.padding(vertical = 4.dp))
                    }
                }
            }
        }

        // Chat Details Panel
        Card(
            modifier = Modifier
                .weight(2f)
                .fillMaxHeight(),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text("Customer: Chidi Okafor (+234 801 234 5678)", fontWeight = FontWeight.Bold)
                            Text("Identity: Linked Awajimaa Backend User (Zero External API Cost)", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold)
                        }
                        Surface(
                            color = if (isAiPaused) MaterialTheme.colorScheme.errorContainer else MaterialTheme.colorScheme.tertiaryContainer,
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Text(
                                if (isAiPaused) "Human Takeover Active (AI Auto-Reply Paused)" else "Une AI Sales Assistant (After-Hours Active)",
                                style = MaterialTheme.typography.labelSmall,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                                color = if (isAiPaused) MaterialTheme.colorScheme.onErrorContainer else MaterialTheme.colorScheme.onTertiaryContainer
                            )
                        }
                    }
                    Divider(modifier = Modifier.padding(vertical = 12.dp))
                    
                    // Messages Timeline (Une AI addresses customer by verified full name)
                    ChatBubble("Customer (+234 801 234 5678)", "Good evening. Do you sell Samsung televisions?", false)
                    ChatBubble("Une AI", "Good evening, Mr. Chidi Okafor! Welcome to BrightTech Electronics. Yes, we sell Samsung televisions. Are you looking for a particular screen size or budget?", true)
                    ChatBubble("Customer", "Do you have a 55-inch smart TV?", false)
                    ChatBubble("Une AI", "Yes, Mr. Okafor! We currently have the Samsung 55-inch Smart TV listed for ₦485,000. Would you like me to generate an order and provide a secure payment link?", true)
                    ChatBubble("Customer", "Can I pay now and collect tomorrow?", false)
                    ChatBubble("Une AI", "Certainly! Our office opens tomorrow at 8:00 AM. Here is your order link: https://pay.brighttech.example.com/order/904812", true)
                }

                Column {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        TextButton(onClick = { isAiPaused = !isAiPaused }) {
                            Text(if (isAiPaused) "Release Chat Back to Une AI" else "Pause Une AI & Take Over Manually")
                        }
                    }

                    Row(modifier = Modifier.fillMaxWidth()) {
                        OutlinedTextField(
                            value = "",
                            onValueChange = {},
                            placeholder = { Text("Type a manual message to customer...") },
                            modifier = Modifier.weight(1f)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Button(onClick = {}) {
                            Text("Send")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun HumanHandoffTicketsTab() {
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text("Intelligent Human Handoff & Worker Routing Engine", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                "When Une AI encounters payment disputes, refund requests, or customer escalation, it routes the ticket to the specific Office Branch & Department and alerts Workers with 'CAN_RESPOND_ON_ORG_MESSAGING' permission via WebSocket Push & WhatsApp Worker Alerts.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
            )
            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn {
                items(
                    listOf(
                        Triple("Ticket #4029 - Emeka Nnamdi (+234 803 111 2233)", "Branch: Abuja Main • Dept: Finance & Billing • Alert: WebSocket Push Sent • Worker: Chidi Okafor (CAN_RESPOND)", "STATUS: OPEN (AI Paused)"),
                        Triple("Ticket #4028 - Funke Adebayo (+234 812 444 5566)", "Branch: Lagos Head Office • Dept: Customer Support • Alert: WhatsApp Alert Sent • Worker: Grace Bello (CAN_RESPOND)", "STATUS: IN_PROGRESS"),
                        Triple("Ticket #4027 - Tariq Musa (+234 802 888 9900)", "Branch: Port Harcourt • Dept: Sales & Orders • Alert: WebSocket Push • Worker: Tariq Admin", "STATUS: RESOLVED")
                    )
                ) { (title, desc, status) ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(title, fontWeight = FontWeight.Bold)
                            Text(desc, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Button(onClick = {}) { Text("Take Over Chat") }
                    }
                    Divider()
                }
            }
        }
    }
}

@Composable
fun PhoneNumbersTab() {
    Column(modifier = Modifier.fillMaxWidth()) {
        // Meta App & Marketing API Configuration Card
        Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("Meta Developer App Configuration", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("App Name: Awajimaa App • App ID: [Configured via FaceBook_App_ID] • Token: [Loaded via FaceBook_App_Token]", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                    }
                    Surface(color = MaterialTheme.colorScheme.primaryContainer, shape = RoundedCornerShape(16.dp)) {
                        Text("Meta Verified & Live", style = MaterialTheme.typography.labelSmall, modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp))
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
                Divider()
                Spacer(modifier = Modifier.height(12.dp))

                Text("Meta Marketing API & Lead Generation Integration:", fontWeight = FontWeight.SemiBold)
                Spacer(modifier = Modifier.height(6.dp))
                Text("• Capture & Manage Ad Leads: Automatic Une AI WhatsApp outreach on Click-to-WhatsApp ad leads", style = MaterialTheme.typography.bodySmall)
                Text("• Create & Manage Ads API: Launch Meta Click-to-WhatsApp campaigns directly from Awajimaa", style = MaterialTheme.typography.bodySmall)
                Text("• Measure Ad Performance API: Real-time ROI analytics on ad spend vs. Une AI sales orders", style = MaterialTheme.typography.bodySmall)

                Spacer(modifier = Modifier.height(16.dp))
                Divider()
                Spacer(modifier = Modifier.height(16.dp))

                Text("Meta Webhook Verification & Field Subscriptions:", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(6.dp))
                Text("Callback URL: https://api.awajimaa.com/api/v1/whatsapp/webhook", fontWeight = FontWeight.SemiBold)
                Text("Verify Token: awajimaa_whatsapp_webhook_secret_2026", fontWeight = FontWeight.SemiBold)
                Spacer(modifier = Modifier.height(6.dp))
                Text("Subscribed Meta Fields: messages, message_template_status_update, account_update, calls, smb_app_state_sync, smb_message_echoes", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Organization Phone Connection & Embedded Signup Card
        Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("Organization Official WhatsApp Number Setup", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("Connect your business's existing official WhatsApp number in 30 seconds via Meta Embedded Signup", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
                    }
                    Button(onClick = {}) { Text("+ Connect Official Number (1-Click)") }
                }
                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("+234 809 000 1122 (BrightTech Official WhatsApp Sales Number)", fontWeight = FontWeight.Bold)
                        Text("WABA ID: 109283746501928 | Rating: GREEN | Coexistence Mode: ACTIVE | Une AI Engine: ACTIVE", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold)
                    }
                    OutlinedButton(onClick = {}) { Text("Number Settings & Porting") }
                }

                Spacer(modifier = Modifier.height(16.dp))
                Divider()
                Spacer(modifier = Modifier.height(16.dp))

                Text("How Organization Official Numbers Work with Une AI:", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(6.dp))
                Text("1. Meta Embedded Signup: Organizations log in with Meta Business Manager to link their official phone number to Awajimaa App (ID: 1001786425162118).", style = MaterialTheme.typography.bodySmall)
                Text("2. WhatsApp Coexistence Mode: Businesses can keep using their mobile WhatsApp Business app while Une AI handles automated 24/7 sales & support in the cloud.", style = MaterialTheme.typography.bodySmall)
                Text("3. Number Porting / Migration: Existing WhatsApp numbers from personal accounts or legacy providers can be ported seamlessly without losing quality rating.", style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

@Composable
fun MessageTemplatesTab() {
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text("WhatsApp Business Message Templates (Approved)", fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(12.dp))
            Text("• order_payment_receipt (UTILITY) - APPROVED", style = MaterialTheme.typography.bodyMedium)
            Text("• otp_verification_code (AUTHENTICATION) - APPROVED", style = MaterialTheme.typography.bodyMedium)
            Text("• promotional_discount_offer (MARKETING) - APPROVED", style = MaterialTheme.typography.bodyMedium)
        }
    }
}
