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
fun DeveloperScreen() {
    var devTab by remember { mutableStateOf(0) }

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
                    text = "Developer Platform & Organization API Suite",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Unlocked via Worker Role 'DEVELOPER' or 'DEVELOPER_PORTAL_ACCESS' Permission in AwaHubApp",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )
            }
            Surface(
                color = MaterialTheme.colorScheme.primaryContainer,
                shape = RoundedCornerShape(20.dp)
            ) {
                Text(
                    text = "Scoped strictly to Organization: BrightTech Electronics",
                    style = MaterialTheme.typography.labelSmall,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.padding(bottom = 16.dp))

        TabRow(selectedTabIndex = devTab) {
            Tab(selected = devTab == 0, onClick = { devTab = 0 }) { Text("API Keys", modifier = Modifier.padding(12.dp)) }
            Tab(selected = devTab == 1, onClick = { devTab = 1 }) { Text("Webhooks Engine", modifier = Modifier.padding(12.dp)) }
            Tab(selected = devTab == 2, onClick = { devTab = 2 }) { Text("OpenAPI Playground", modifier = Modifier.padding(12.dp)) }
            Tab(selected = devTab == 3, onClick = { devTab = 3 }) { Text("SDKs & Code Snippets", modifier = Modifier.padding(12.dp)) }
        }

        Spacer(modifier = Modifier.height(16.dp))

        when (devTab) {
            0 -> ApiKeysTab()
            1 -> WebhooksTab()
            2 -> OpenApiPlaygroundTab()
            3 -> SdkCodeSnippetsTab()
        }
    }
}

@Composable
fun ApiKeysTab() {
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("Production API Keys", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text("Authenticate requests using 'Authorization: Bearer wa_live_...'", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
                }
                Button(onClick = {}) { Text("+ Generate New API Key") }
            }
            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(modifier = Modifier.height(260.dp)) {
                items(
                    listOf(
                        Triple("Awajimaa Main Web App", "wa_live_9a8f7e6d5c4b3a2f... • Full Access", "Last used: 2 min ago"),
                        Triple("Shopify E-Commerce Store", "wa_live_1b2c3d4e5f6g7h8i... • Orders & Messages", "Last used: 1 hour ago"),
                        Triple("Mobile App Integration", "wa_live_7x8y9z0a1b2c3d4e... • Read-Only", "Last used: 3 days ago")
                    )
                ) { (keyName, keyDetails, usage) ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(keyName, fontWeight = FontWeight.Bold)
                            Text("$keyDetails | $usage", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
                        }
                        TextButton(onClick = {}) { Text("Revoke", color = MaterialTheme.colorScheme.error) }
                    }
                    Divider()
                }
            }
        }
    }
}

@Composable
fun WebhooksTab() {
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("Outbound Developer Webhooks", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text("Une AI posts JSON events to external app servers in real time", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
                }
                Button(onClick = {}) { Text("+ Add Webhook Endpoint") }
            }
            Spacer(modifier = Modifier.height(16.dp))

            Text("• https://api.mybusiness.com/webhooks/une-ai", fontWeight = FontWeight.SemiBold)
            Text("  Subscribed Events: message.received, ai.responded, order.created, payment.verified, human.escalated", style = MaterialTheme.typography.bodySmall)
            Spacer(modifier = Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = {}) { Text("Test Ping Event") }
                OutlinedButton(onClick = {}) { Text("View Delivery Logs") }
            }
        }
    }
}

@Composable
fun OpenApiPlaygroundTab() {
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text("Une AI OpenAPI REST Endpoint Playground", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(12.dp))

            ApiEndpointRow("POST", "/api/v1/dev/messages/send", "Send WhatsApp text, media, documents, or template to customer")
            Divider(modifier = Modifier.padding(vertical = 8.dp))
            ApiEndpointRow("POST", "/api/v1/dev/chat/completions", "Query Une AI programmatically with grounded knowledge RAG context")
            Divider(modifier = Modifier.padding(vertical = 8.dp))
            ApiEndpointRow("POST", "/api/v1/dev/knowledge/documents", "Upload PDFs, flyer OCR images, or product catalog CSVs via API")
            Divider(modifier = Modifier.padding(vertical = 8.dp))
            ApiEndpointRow("POST", "/api/v1/dev/agents", "Provision and configure a new Une AI Business Agent programmatically")
        }
    }
}

@Composable
fun ApiEndpointRow(method: String, path: String, description: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Surface(
                color = if (method == "POST") MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.secondaryContainer,
                shape = RoundedCornerShape(6.dp)
            ) {
                Text(method, modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp), fontWeight = FontWeight.Bold, style = MaterialTheme.typography.labelMedium)
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(path, fontWeight = FontWeight.Bold)
                Text(description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
            }
        }
        TextButton(onClick = {}) { Text("Try It Out") }
    }
}

@Composable
fun SdkCodeSnippetsTab() {
    var sdkLanguage by remember { mutableStateOf(0) }

    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text("Client SDKs & Sample Code", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(12.dp))

            TabRow(selectedTabIndex = sdkLanguage) {
                Tab(selected = sdkLanguage == 0, onClick = { sdkLanguage = 0 }) { Text("cURL", modifier = Modifier.padding(8.dp)) }
                Tab(selected = sdkLanguage == 1, onClick = { sdkLanguage = 1 }) { Text("Node.js / TS", modifier = Modifier.padding(8.dp)) }
                Tab(selected = sdkLanguage == 2, onClick = { sdkLanguage = 2 }) { Text("Kotlin Multiplatform", modifier = Modifier.padding(8.dp)) }
                Tab(selected = sdkLanguage == 3, onClick = { sdkLanguage = 3 }) { Text("Python", modifier = Modifier.padding(8.dp)) }
            }

            Spacer(modifier = Modifier.height(16.dp))

            val codeSnippet = when (sdkLanguage) {
                0 -> """
                    curl -X POST "https://api.awajimaa.com/api/v1/dev/messages/send" \
                      -H "Authorization: Bearer wa_live_9a8f7e6d..." \
                      -H "Content-Type: application/json" \
                      -d '{
                        "recipientPhone": "+2348012345678",
                        "messageText": "Hello! Your order #904812 has been confirmed by Une AI."
                      }'
                """.trimIndent()

                1 -> """
                    import { UneAIClient } from '@une-ai/sdk';

                    const une = new UneAIClient({ apiKey: 'wa_live_9a8f7e6d...' });

                    await une.messages.send({
                      recipientPhone: '+2348012345678',
                      messageText: 'Hello from Une AI JavaScript SDK!'
                    });
                """.trimIndent()

                2 -> """
                    val client = UneAIClient(apiKey = "wa_live_9a8f7e6d...")
                    
                    val response = client.messages.send(
                        recipientPhone = "+2348012345678",
                        text = "Hello from Une AI Kotlin Multiplatform SDK!"
                    )
                """.trimIndent()

                else -> """
                    from une_ai import UneAIClient

                    client = UneAIClient(api_key="wa_live_9a8f7e6d...")
                    response = client.messages.send(
                        recipient_phone="+2348012345678",
                        message_text="Hello from Une AI Python SDK!"
                    )
                """.trimIndent()
            }

            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = Color(0xFF1E1E1E),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = codeSnippet,
                    modifier = Modifier.padding(16.dp),
                    color = Color(0xFFD4D4D4),
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}
