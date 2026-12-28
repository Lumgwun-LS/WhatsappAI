package com.whatsappai.platform.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun AutomationScreen() {
    var autoTab by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "Automation Engine & Visual Flow Builder",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "No-Code Chatbot Flows, Outbound Prospecting, AI Personalized Emails & Call Booking",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )
            }
            Button(onClick = {}) { Text("+ New Visual Workflow") }
        }

        Spacer(modifier = Modifier.height(16.dp))

        ScrollableTabRow(selectedTabIndex = autoTab, edgePadding = 0.dp) {
            Tab(selected = autoTab == 0, onClick = { autoTab = 0 }) { Text("Visual Flow Builder", modifier = Modifier.padding(12.dp)) }
            Tab(selected = autoTab == 1, onClick = { autoTab = 1 }) { Text("Broadcast Campaigns", modifier = Modifier.padding(12.dp)) }
            Tab(selected = autoTab == 2, onClick = { autoTab = 2 }) { Text("Timed Follow-up Sequences", modifier = Modifier.padding(12.dp)) }
            Tab(selected = autoTab == 3, onClick = { autoTab = 3 }) { Text("Shopify & WooCommerce", modifier = Modifier.padding(12.dp)) }
            Tab(selected = autoTab == 4, onClick = { autoTab = 4 }) { Text("Outbound Prospecting & Calls", modifier = Modifier.padding(12.dp)) }
        }

        Spacer(modifier = Modifier.height(16.dp))

        when (autoTab) {
            0 -> VisualFlowBuilderTab()
            1 -> BroadcastCampaignsTab()
            2 -> TimedSequencesTab()
            3 -> EcommerceAutomationTab()
            4 -> OutboundProspectingTab()
        }
    }
}

@Composable
fun VisualFlowBuilderTab() {
    Column(modifier = Modifier.fillMaxSize()) {
        Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text("No-Code Visual Automation Workflows", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(16.dp))

                LazyColumn(modifier = Modifier.height(260.dp)) {
                    items(
                        listOf(
                            Triple("Off-Hours Sales & Lead Capture Flow", "Trigger: Customer message received off-hours -> Action: Une AI RAG Response & Order Link", "ACTIVE"),
                            Triple("Abandoned Cart Auto-Recovery Flow", "Trigger: Shopify Abandoned Cart event -> Action: Send WhatsApp reminder after 1 hour", "ACTIVE"),
                            Triple("Human Escalation & Ticket Router", "Trigger: Keyword 'human' or payment dispute -> Action: Route to Branch/Dept & Alert Worker", "ACTIVE"),
                            Triple("AI Lead Prospecting & Call Booking Flow", "Trigger: Meta Lead Ad or Instagram comment -> Action: Write AI Email & Book MeetingTab Call", "ACTIVE")
                        )
                    ) { (name, desc, status) ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(name, fontWeight = FontWeight.SemiBold)
                                Text(desc, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
                            }
                            Switch(checked = status == "ACTIVE", onCheckedChange = {})
                        }
                        Divider()
                    }
                }
            }
        }
    }
}

@Composable
fun BroadcastCampaignsTab() {
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("Targeted WhatsApp Broadcast Campaigns", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text("Send targeted Meta template broadcasts to opted-in contact segments with analytics", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
                }
                Button(onClick = {}) { Text("+ Launch Broadcast") }
            }
            Spacer(modifier = Modifier.height(16.dp))

            Text("• Dec 2026 Promotional Discount Campaign (Sent to 4,200 VIP Contacts)", fontWeight = FontWeight.Bold)
            Text("  Stats: 4,200 Delivered (100%) • 3,890 Read (92.6%) • 412 Converted Sales Orders", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
fun TimedSequencesTab() {
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text("Timed Follow-up Sequences (Never Let Leads Go Cold)", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(12.dp))

            Text("Sequence Flow:", fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(6.dp))
            Text("1. Customer inquires about price ➔ Une AI replies with product details & price")
            Text("2. No purchase after 2 hours ➔ Send automated 5% discount template offer")
            Text("3. Customer replies ➔ Une AI takes over & generates verified payment link")
        }
    }
}

@Composable
fun EcommerceAutomationTab() {
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text("Automate WhatsApp for Shopify, WooCommerce & Custom Stores", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(12.dp))

            Text("• Abandoned Cart Auto-Recovery: Bring checkout drop-offs back automatically over WhatsApp", style = MaterialTheme.typography.bodySmall)
            Text("• Order Notifications: Automated order confirmation, shipping updates, and tracking numbers", style = MaterialTheme.typography.bodySmall)
            Text("• Cash-on-Delivery (COD) Verification: Confirm cash-on-delivery orders before dispatching", style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
fun OutboundProspectingTab() {
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text("AI Outbound Prospecting & Automated Call Booking Engine", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                "Une AI finds people interested in your products on Facebook & Instagram, writes personalized emails, and books calls in MeetingTab:",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
            )
            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(modifier = Modifier.height(280.dp)) {
                items(
                    listOf(
                        Triple("Lead: Emeka Nnamdi (from Instagram Comment)", "Product: Samsung 55\" Smart TV • Lead Score: 92/100", "AI Email Sent & Call Booked for Tomorrow 10 AM (MeetingTab)"),
                        Triple("Lead: Funke Adebayo (from FB Lead Ad)", "Product: Solar Inverter System 3.5kVA • Lead Score: 88/100", "AI Email Sent & Call Booked for Wednesday 2 PM (MeetingTab)"),
                        Triple("Lead: Tariq Musa (from TikTok Ad)", "Product: LG 65\" OLED TV • Lead Score: 95/100", "WhatsApp Engaged & Payment Link Dispatched")
                    )
                ) { (leadInfo, details, status) ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(leadInfo, fontWeight = FontWeight.Bold)
                            Text(details, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
                            Text(status, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold)
                        }
                        Button(onClick = {}) { Text("View Call Link") }
                    }
                    Divider()
                }
            }
        }
    }
}
