package com.whatsappai.platform.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun TransactionsScreen() {
    var selectedTab by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Text(
            text = "Transactions & AI Credit Billing",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Synced with AwaHubApp Organization Subscriptions & Payment Gateways",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
            modifier = Modifier.padding(bottom = 16.dp)
        )

        TabRow(selectedTabIndex = selectedTab) {
            Tab(selected = selectedTab == 0, onClick = { selectedTab = 0 }) { Text("Sales & Receipts", modifier = Modifier.padding(12.dp)) }
            Tab(selected = selectedTab == 1, onClick = { selectedTab = 1 }) { Text("AI Credit Metering (AwaHub Synced)", modifier = Modifier.padding(12.dp)) }
        }

        Spacer(modifier = Modifier.height(16.dp))

        when (selectedTab) {
            0 -> SalesAndReceiptsTab()
            1 -> AiCreditMeteringTab()
        }
    }
}

@Composable
fun SalesAndReceiptsTab() {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Card(modifier = Modifier.weight(1f), shape = RoundedCornerShape(12.dp)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Total Revenue (WhatsApp)", style = MaterialTheme.typography.bodySmall)
                    Text("₦4,850,000", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                }
            }
            Card(modifier = Modifier.weight(1f), shape = RoundedCornerShape(12.dp)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Completed Orders", style = MaterialTheme.typography.bodySmall)
                    Text("142", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                }
            }
            Card(modifier = Modifier.weight(1f), shape = RoundedCornerShape(12.dp)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("WhatsApp OTPs Verified", style = MaterialTheme.typography.bodySmall)
                    Text("98.4%", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text("Recent Customer Transactions & Gateways", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(16.dp))

                LazyColumn(modifier = Modifier.height(260.dp)) {
                    items(
                        listOf(
                            Triple("TXN-904812", "Chidi Okafor • Samsung 55\" Smart TV", "₦485,000 | PAID (Paystack)"),
                            Triple("TXN-904811", "Grace Bello • Repair Service Deposit", "₦25,000 | PAID (Stripe)"),
                            Triple("TXN-904810", "Anonymous Buyer • Solar Inverter 3kVA", "₦850,000 | PENDING")
                        )
                    ) { (ref, desc, amtStatus) ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(ref, fontWeight = FontWeight.SemiBold)
                                Text(desc, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
                            }
                            Text(amtStatus, fontWeight = FontWeight.Bold)
                        }
                        Divider()
                    }
                }
            }
        }
    }
}

@Composable
fun AiCreditMeteringTab() {
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("Organization Subscription & AI Credits", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text("Current Plan: AwaHub Business Tier • 100,000 Monthly Credits Included", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                }
                Button(onClick = {}) { Text("+ Buy Credit Top-Up Pack") }
            }
            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Card(modifier = Modifier.weight(1f), shape = RoundedCornerShape(8.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("Remaining AI Credits", style = MaterialTheme.typography.labelSmall)
                        Text("87,060", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    }
                }
                Card(modifier = Modifier.weight(1f), shape = RoundedCornerShape(8.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("Credits Used This Month", style = MaterialTheme.typography.labelSmall)
                        Text("12,940", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            Divider()
            Spacer(modifier = Modifier.height(16.dp))

            Text("Credit Consumption Rates:", fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(6.dp))
            Text("• 1 WhatsApp Message Handled by Une AI = 1 Credit", style = MaterialTheme.typography.bodySmall)
            Text("• 1 RAG Vector Knowledge Search = 2 Credits", style = MaterialTheme.typography.bodySmall)
            Text("• 1 Flyer Image OCR Processing = 5 Credits", style = MaterialTheme.typography.bodySmall)
            Text("• 1 Outbound Email / Virtual Call Booked = 10 Credits", style = MaterialTheme.typography.bodySmall)
        }
    }
}
