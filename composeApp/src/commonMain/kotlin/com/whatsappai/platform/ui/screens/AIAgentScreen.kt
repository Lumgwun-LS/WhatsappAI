package com.whatsappai.platform.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.ui.unit.sp
import com.whatsappai.platform.domain.model.AIOperatingMode
import com.whatsappai.platform.domain.model.SocialPlatform

@Composable
fun AIAgentScreen() {
    var mainTab by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Text(
            text = "Une AI Agent & Knowledge Center",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Une AI Engine — Scoped to User & Organization Details (Multi-Tenant Isolation Active)",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
            modifier = Modifier.padding(bottom = 16.dp)
        )

        TabRow(selectedTabIndex = mainTab) {
            Tab(selected = mainTab == 0, onClick = { mainTab = 0 }) {
                Text("Configuration Panel", modifier = Modifier.padding(12.dp))
            }
            Tab(selected = mainTab == 1, onClick = { mainTab = 1 }) {
                Text("AI Knowledge Center (6 Areas)", modifier = Modifier.padding(12.dp))
            }
            Tab(selected = mainTab == 2, onClick = { mainTab = 2 }) {
                Text("Test AI Agent Simulator", modifier = Modifier.padding(12.dp))
            }
            Tab(selected = mainTab == 3, onClick = { mainTab = 3 }) {
                Text("AwaHub Integration Tools", modifier = Modifier.padding(12.dp))
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        when (mainTab) {
            0 -> ConfigurationPanelTab()
            1 -> KnowledgeCenterTab()
            2 -> TestSimulatorTab()
            3 -> AgentToolsTab()
        }
    }
}

// ---------------------------------------------------------------------------
// TAB 1: AI AGENT CONFIGURATION PANEL
// ---------------------------------------------------------------------------
@Composable
fun ConfigurationPanelTab() {
    var selectedMode by remember { mutableStateOf(AIOperatingMode.MODE_AFTER_HOURS) }

    Row(
        modifier = Modifier.fillMaxSize(),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Left Column: Agent Identity & Operating Modes
        Card(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight(),
            shape = RoundedCornerShape(12.dp)
        ) {
            LazyColumn(modifier = Modifier.padding(20.dp)) {
                item {
                    Text("AI Agent Identity & Settings", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(16.dp))

                    OutlinedTextField(
                        value = "Une AI",
                        onValueChange = {},
                        label = { Text("Agent Name") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = "Friendly, intelligent, and professional",
                        onValueChange = {},
                        label = { Text("Personality & Tone") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = "Africa/Lagos (GMT+1)",
                        onValueChange = {},
                        label = { Text("Business Timezone") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(16.dp))

                    Text("AI Operating Mode Selection", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(8.dp))

                    OperatingModeCard(
                        title = "24/7 AI Mode",
                        description = "AI responds to customer messages at all times day and night.",
                        isSelected = selectedMode == AIOperatingMode.MODE_24_7,
                        onSelect = { selectedMode = AIOperatingMode.MODE_24_7 }
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    OperatingModeCard(
                        title = "After-Hours Mode (Recommended)",
                        description = "AI handles conversations automatically only when office is closed (e.g. 6 PM - 8 AM).",
                        isSelected = selectedMode == AIOperatingMode.MODE_AFTER_HOURS,
                        onSelect = { selectedMode = AIOperatingMode.MODE_AFTER_HOURS }
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    OperatingModeCard(
                        title = "Hybrid Mode",
                        description = "AI assists staff during work hours & takes over selected chats automatically.",
                        isSelected = selectedMode == AIOperatingMode.MODE_HYBRID,
                        onSelect = { selectedMode = AIOperatingMode.MODE_HYBRID }
                    )
                }
            }
        }

        // Right Column: Sales Capabilities & Human Escalation Rules
        Card(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight(),
            shape = RoundedCornerShape(12.dp)
        ) {
            LazyColumn(modifier = Modifier.padding(20.dp)) {
                item {
                    Text("Enterprise Modules & Industry Vertical Settings", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(16.dp))

                    ToggleControlRow("Customer Support 24/7 Automation", "Handling inquiries, troubleshooting & instant ticket resolution", true)
                    ToggleControlRow("Outbound Sales & Lead Prospecting", "AI agents making outbound outreach, qualifying leads & booking calls", true)
                    ToggleControlRow("Multi-Industry Appointment Scheduling", "Healthcare clinic slots, hospitality hotel bookings & financial consultations", true)
                    ToggleControlRow("Transactional Support & Order Desk", "Checking balances, processing returns, updating accounts & tracking shipments", true)
                    ToggleControlRow("Employee-Facing Helpdesk & HR", "IT helpdesk ticket resolution, HR onboarding & internal documentation search", true)
                    ToggleControlRow("Accessibility & Hands-Free Voice AI", "Voice-based Speech-To-Text / Text-To-Speech navigation for all users", true)

                    Spacer(modifier = Modifier.height(16.dp))
                    Divider()
                    Spacer(modifier = Modifier.height(16.dp))

                    Text("Unknown Questions Policy", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "When Une AI cannot find verified information in the Knowledge Base:",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer,
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            "Policy: Escalate to Support Team & Create Ticket rather than guess.",
                            modifier = Modifier.padding(12.dp),
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                    }

                    Spacer(modifier = Modifier.height(24.dp))
                    Button(
                        onClick = {},
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text("Save Agent Panel Settings")
                    }
                }
            }
        }
    }
}

@Composable
fun OperatingModeCard(title: String, description: String, isSelected: Boolean, onSelect: () -> Unit) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onSelect() },
        shape = RoundedCornerShape(8.dp),
        color = if (isSelected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
        border = if (isSelected) androidx.compose.foundation.BorderStroke(2.dp, MaterialTheme.colorScheme.primary) else null
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(title, fontWeight = FontWeight.Bold, color = if (isSelected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurface)
            Text(description, style = MaterialTheme.typography.bodySmall, color = if (isSelected) MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f) else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
        }
    }
}

@Composable
fun ToggleControlRow(title: String, description: String, initialValue: Boolean) {
    var checked by remember { mutableStateOf(initialValue) }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(title, fontWeight = FontWeight.SemiBold)
            Text(description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
        }
        Switch(checked = checked, onCheckedChange = { checked = it })
    }
}

// ---------------------------------------------------------------------------
// TAB 2: AI KNOWLEDGE CENTER (6 MAJOR AREAS)
// ---------------------------------------------------------------------------
@Composable
fun KnowledgeCenterTab() {
    var areaTab by remember { mutableStateOf(0) }

    Column(modifier = Modifier.fillMaxSize()) {
        ScrollableTabRow(selectedTabIndex = areaTab, edgePadding = 0.dp) {
            Tab(selected = areaTab == 0, onClick = { areaTab = 0 }) { Text("A. Website", modifier = Modifier.padding(12.dp)) }
            Tab(selected = areaTab == 1, onClick = { areaTab = 1 }) { Text("B. Social & GitHub", modifier = Modifier.padding(12.dp)) }
            Tab(selected = areaTab == 2, onClick = { areaTab = 2 }) { Text("C. Documents & Flyers", modifier = Modifier.padding(12.dp)) }
            Tab(selected = areaTab == 3, onClick = { areaTab = 3 }) { Text("D. Product Catalog", modifier = Modifier.padding(12.dp)) }
            Tab(selected = areaTab == 4, onClick = { areaTab = 4 }) { Text("E. Payment Config", modifier = Modifier.padding(12.dp)) }
            Tab(selected = areaTab == 5, onClick = { areaTab = 5 }) { Text("F. Operating Hours", modifier = Modifier.padding(12.dp)) }
        }

        Spacer(modifier = Modifier.height(16.dp))

        when (areaTab) {
            0 -> WebsiteKnowledgeArea()
            1 -> SocialMediaKnowledgeArea()
            2 -> DocumentsKnowledgeArea()
            3 -> ProductCatalogArea()
            4 -> PaymentConfigArea()
            5 -> OperatingHoursArea()
        }
    }
}

@Composable
fun WebsiteKnowledgeArea() {
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text("A. Website Knowledge Crawler", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(12.dp))
            OutlinedTextField(
                value = "https://brighttech.example.com",
                onValueChange = {},
                label = { Text("Business Website Address") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text("Features: Automatic page discovery, product extraction, change detection, and 24-hour knowledge refresh.", style = MaterialTheme.typography.bodySmall)
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = {}) { Text("Run Website Crawler & Index Pages") }
        }
    }
}

@Composable
fun SocialMediaKnowledgeArea() {
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text("B. Social Media & GitHub Knowledge + Comment Auto-Reply Engine", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(12.dp))

            Text("Connected Accounts & Public Content Importers:", fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(8.dp))
            Text("• Facebook Page: @brighttech_official (Meta Graph API Connected)")
            Text("• Instagram Profile: @brighttech_sales (Meta Graph API Connected)")
            Text("• TikTok Business: @brighttech_tok (Webhook Active)")
            Text("• GitHub Repository / Docs: github.com/brighttech-org/specs (Imported)")

            Spacer(modifier = Modifier.height(16.dp))
            Divider()
            Spacer(modifier = Modifier.height(16.dp))

            Text("Social Comment AI Auto-Reply & WhatsApp Conversion Rules", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))

            ToggleControlRow("Auto-Reply to Post Comments", "AI automatically responds to questions on Facebook & Instagram post comments", true)
            ToggleControlRow("Send WhatsApp Invitation in DM", "Send a private DM with direct WhatsApp chat link for frictionless order completion", true)

            Spacer(modifier = Modifier.height(16.dp))

            Text("Recent Social Media Comments & AI Responses:", fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(8.dp))

            Surface(color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f), shape = RoundedCornerShape(8.dp)) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text("Instagram Post: 'Dec 2026 TV Discount Promo'", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.labelMedium)
                    Text("Customer (@chidi_tech): 'How much is the 55-inch smart TV and do you deliver to Abuja?'", style = MaterialTheme.typography.bodySmall)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        "AI Public Reply: 'Hello @chidi_tech! The 55-inch Smart TV is ₦485,000 and we deliver to Abuja within 24-48 hours. I have sent you a DM with our WhatsApp order link!'",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        "Private DM Sent: 'Hi Chidi! Click here to chat with our AI on WhatsApp and complete your order: https://wa.me/2348090001122?text=Order55TV'",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                    )
                }
            }
        }
    }

@Composable
fun DocumentsKnowledgeArea() {
    var showUploadBS by remember { mutableStateOf(false) }
    var selectedSliderAttachment by remember { mutableStateOf<String?>(null) }

    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("C. Document & Flyer Knowledge (RAG Vector Store)", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text("Integrates with AwaHub Attachment, UploadAttachmentsBS & AttachmentSlider", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
                }
                Button(onClick = { showUploadBS = true }) {
                    Text("+ Upload Attachment (UploadAttachmentsBS)")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Attachment Items List
            LazyColumn(modifier = Modifier.height(260.dp)) {
                items(
                    listOf(
                        Triple("BrightTech_Warranty_Policy.pdf", "application/pdf • 2.4 MB", "Indexed to pgvector (12 Chunks)"),
                        Triple("Dec_2026_Promotional_Flyer.png", "image/png • Flyer Vision OCR", "Indexed to pgvector (6 Chunks)"),
                        Triple("Product_Price_List_2026.xlsx", "application/vnd.ms-excel", "Indexed to pgvector (18 Chunks)"),
                        Triple("Store_Demonstration_Video.mp4", "video/mp4 • Audio Transcription", "Indexed to pgvector (34 Chunks)")
                    )
                ) { (fileName, typeInfo, ragStatus) ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(fileName, fontWeight = FontWeight.SemiBold)
                            Text("$typeInfo | $ragStatus", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
                        }
                        OutlinedButton(onClick = { selectedSliderAttachment = fileName }) {
                            Text("View in AttachmentSlider")
                        }
                    }
                    Divider()
                }
            }
        }
    }

    // Modal Bottom Sheet Simulation for UploadAttachmentsBS
    if (showUploadBS) {
        AlertDialog(
            onDismissRequest = { showUploadBS = false },
            title = { Text("UploadAttachmentsBS (Picker)", fontWeight = FontWeight.Bold) },
            text = {
                Column {
                    Text("Select source to attach & train RAG vector model:")
                    Spacer(modifier = Modifier.height(12.dp))
                    Button(onClick = { showUploadBS = false }, modifier = Modifier.fillMaxWidth()) { Text("📄 Select PDF / Word Document") }
                    Spacer(modifier = Modifier.height(6.dp))
                    OutlinedButton(onClick = { showUploadBS = false }, modifier = Modifier.fillMaxWidth()) { Text("📸 Camera / Gallery Flyer (Vision OCR)") }
                    Spacer(modifier = Modifier.height(6.dp))
                    OutlinedButton(onClick = { showUploadBS = false }, modifier = Modifier.fillMaxWidth()) { Text("🛒 Price List / Product Catalog Sheet") }
                }
            },
            confirmButton = {},
            dismissButton = {
                TextButton(onClick = { showUploadBS = false }) { Text("Cancel") }
            }
        )
    }

    // AttachmentSlider Preview Modal
    selectedSliderAttachment?.let { attachmentName ->
        AlertDialog(
            onDismissRequest = { selectedSliderAttachment = null },
            title = { Text("AttachmentSliderAct: $attachmentName", fontWeight = FontWeight.Bold) },
            text = {
                Column {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(180.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text("Previewing $attachmentName (Media Slider Active)")
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("OCR Extracted Vector Chunks: Clean text, prices & product specs parsed successfully.")
                }
            },
            confirmButton = {
                Button(onClick = { selectedSliderAttachment = null }) { Text("Close Slider") }
            }
        )
    }
}

@Composable
fun ProductCatalogArea() {
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("D. Product Catalog", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Button(onClick = {}) { Text("+ Add Product") }
            }
            Spacer(modifier = Modifier.height(12.dp))

            CatalogItemRow("Samsung 55-inch Smart TV", "₦485,000", "4K UHD, HDR10+, Smart Hub", "Available (In Stock)")
            Divider(modifier = Modifier.padding(vertical = 8.dp))
            CatalogItemRow("LG 65-inch OLED TV", "₦820,000", "4K 120Hz, Dolby Vision, AI ThinQ", "Available (In Stock)")
            Divider(modifier = Modifier.padding(vertical = 8.dp))
            CatalogItemRow("Solar Inverter System 3.5kVA", "₦650,000", "Pure Sine Wave, Dual MPPT", "Available (In Stock)")
        }
    }
}

@Composable
fun CatalogItemRow(name: String, price: String, desc: String, status: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(name, fontWeight = FontWeight.Bold)
            Text(desc, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
        }
        Column(horizontalAlignment = Alignment.End) {
            Text(price, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            Text(status, style = MaterialTheme.typography.labelSmall)
        }
    }
}

@Composable
fun PaymentConfigArea() {
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text("E. Payment Gateway & Receipts Configuration", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(12.dp))
            
            Surface(color = MaterialTheme.colorScheme.errorContainer, shape = RoundedCornerShape(8.dp)) {
                Text(
                    text = "Strict Security Rule: AI will NEVER accept customer screenshot claims as payment proof. Verification is strictly performed via verified gateway API webhooks.",
                    modifier = Modifier.padding(12.dp),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onErrorContainer,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text("• Gateways Connected: Stripe, Paystack, Flutterwave", fontWeight = FontWeight.SemiBold)
            Text("• Bank Transfer Account: BrightTech Ltd (Access Bank - 0011223344)", fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
fun OperatingHoursArea() {
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text("F. Business Operating Hours & Holidays", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(12.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                OutlinedTextField(value = "08:00 AM", onValueChange = {}, label = { Text("Opening Time") }, modifier = Modifier.weight(1f))
                OutlinedTextField(value = "06:00 PM", onValueChange = {}, label = { Text("Closing Time") }, modifier = Modifier.weight(1f))
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text("Working Days: Monday - Saturday", fontWeight = FontWeight.SemiBold)
            Text("After-Hours Behavior: AI takes over automatically, answers product questions, creates orders & handles inquiries.", style = MaterialTheme.typography.bodySmall)
        }
    }
}

// ---------------------------------------------------------------------------
// TAB 3: TEST AI AGENT INTERACTIVE SIMULATOR
// ---------------------------------------------------------------------------
@Composable
fun TestSimulatorTab() {
    var messages by remember {
        mutableStateOf(
            listOf(
                Pair("Une AI", "Good evening! I am Une AI, your intelligent business assistant. How can I assist you today?"),
            )
        )
    }
    var inputText by remember { mutableStateOf("") }

    Row(
        modifier = Modifier.fillMaxSize(),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Chat Box Simulator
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
                        Text("Test Simulator Sandbox", fontWeight = FontWeight.Bold)
                        Surface(color = MaterialTheme.colorScheme.tertiaryContainer, shape = RoundedCornerShape(12.dp)) {
                            Text("Simulating After-Hours Mode (10:30 PM)", style = MaterialTheme.typography.labelSmall, modifier = Modifier.padding(8.dp))
                        }
                    }
                    Divider(modifier = Modifier.padding(vertical = 12.dp))

                    LazyColumn(modifier = Modifier.height(350.dp)) {
                        items(messages) { (sender, text) ->
                            ChatBubble(sender, text, sender == "AI Agent")
                        }
                    }
                }

                Row(modifier = Modifier.fillMaxWidth()) {
                    OutlinedTextField(
                        value = inputText,
                        onValueChange = { inputText = it },
                        placeholder = { Text("Type test prompt e.g. 'Do you sell 55-inch smart TVs?'...") },
                        modifier = Modifier.weight(1f)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(onClick = {
                        if (inputText.isNotBlank()) {
                            val userMsg = inputText
                            val response = when {
                                userMsg.contains("55", ignoreCase = true) -> 
                                    "Yes! We currently have the Samsung 55-inch Smart TV listed for ₦485,000. Would you like me to generate an order and payment link?"
                                userMsg.contains("paid", ignoreCase = true) || userMsg.contains("human", ignoreCase = true) ->
                                    "I've recorded your support request and created Ticket #4029. A team member will assist you at 8:00 AM."
                                else -> 
                                    "Thank you for contacting BrightTech Electronics! Our office is currently closed, but I am here to help you with products and orders."
                            }
                            messages = messages + Pair("Customer (You)", userMsg) + Pair("AI Agent", response)
                            inputText = ""
                        }
                    }) {
                        Text("Send Test")
                    }
                }
            }
        }

        // Inspection Sidebar
        Card(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight(),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text("AI Reasoning & Retrieval Inspector", fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(12.dp))
                Text("• Operating Mode Evaluated: AFTER_HOURS", style = MaterialTheme.typography.bodySmall)
                Text("• Knowledge Chunks Retrieved: ProductCatalogItem #55-TV", style = MaterialTheme.typography.bodySmall)
                Text("• Tool Invoked: check_inventory()", style = MaterialTheme.typography.bodySmall)
                Text("• Latency: 420 ms", style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

// ---------------------------------------------------------------------------
// TAB 4: AWAHUB INTEGRATION TOOLS & FUNCTION CALLING SUITE
// ---------------------------------------------------------------------------
@Composable
fun AgentToolsTab() {
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text("AwaHub Integration Tools & AI Function Calling Suite", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                "Configured AI Agent Tools connecting the Conversational Engine to AwaHubApp & Spring Boot Microservices:",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
            )
            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(modifier = Modifier.height(420.dp)) {
                items(
                    listOf(
                        Triple("1. User Auth & Login System (Clerk SSO)", "Tool: verify_user_session() & send_whatsapp_otp() -> Syncs with user-service & AuthController", "ACTIVE"),
                        Triple("2. Proactive Reminders & UserInBoxAct", "Tool: push_inbox_reminder() -> Sends appointment alerts, pending payment links & unread message notifications", "ACTIVE"),
                        Triple("3. Meetings & MeetingTab Calendar", "Tool: create_meeting() & manage_schedule() -> Schedules & reschedules appointments directly in MeetingTab", "ACTIVE"),
                        Triple("4. Tasks, Digital Biz Book & Taxi Bookings", "Tool: update_biz_book() & book_taxi_ride() -> Manages daily tasks, business logs & logistics rides", "ACTIVE"),
                        Triple("5. Property Search Platform (Real Estate)", "Tool: search_property_listings() -> Filters by location, budget, specs & schedules physical/virtual tours", "ACTIVE"),
                        Triple("6. Organization CRM & Support Desk", "Tool: log_support_ticket() -> Creates tickets on human handoff, pauses AI auto-reply & assigns staff", "ACTIVE"),
                        Triple("7. Payment System & Receipt Generation", "Tool: generate_payment_link() -> Creates Stripe/Paystack/Flutterwave link & sends verified PDF receipt", "ACTIVE"),
                        Triple("8. Telephony & Voice AI Escalation", "Tool: initiate_voice_call() -> Escalates to Twilio / LiveKit / WebRTC telephony provider for voice assistance", "ACTIVE")
                    )
                ) { (title, desc, status) ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(title, fontWeight = FontWeight.Bold)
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

@Composable
fun ChatBubble(sender: String, message: String, isAi: Boolean) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalAlignment = if (isAi) Alignment.Start else Alignment.End
    ) {
        Text(sender, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
        Surface(
            color = if (isAi) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.secondaryContainer,
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(message, modifier = Modifier.padding(12.dp), style = MaterialTheme.typography.bodyMedium)
        }
    }
}
