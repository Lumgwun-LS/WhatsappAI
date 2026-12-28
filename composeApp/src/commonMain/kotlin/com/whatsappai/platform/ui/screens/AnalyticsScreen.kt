package com.whatsappai.platform.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun AnalyticsScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Text(
            text = "Analytics & Campaign Insights",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Track Meta Broadcast Reports, Une AI Resolution Performance & Conversation Analytics",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
            modifier = Modifier.padding(bottom = 24.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Card(modifier = Modifier.weight(1f), shape = RoundedCornerShape(12.dp)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Une AI Resolution Rate", style = MaterialTheme.typography.bodySmall)
                    Text("94.8%", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                    Text("12,940 AI Messages Handled", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                }
            }
            Card(modifier = Modifier.weight(1f), shape = RoundedCornerShape(12.dp)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Broadcast Read Rate", style = MaterialTheme.typography.bodySmall)
                    Text("92.6%", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                    Text("3,890 / 4,200 Read", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                }
            }
            Card(modifier = Modifier.weight(1f), shape = RoundedCornerShape(12.dp)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Avg Response Time", style = MaterialTheme.typography.bodySmall)
                    Text("< 1.2s", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                    Text("Instant 24/7 Automated Replies", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text("Meta Campaign & Broadcast Performance Reports", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(16.dp))

                LazyColumn {
                    items(
                        listOf(
                            Triple("Dec 2026 Promo Discount Broadcast", "Sent: 4,200 • Delivered: 100% • Read: 92.6%", "412 Converted Sales Orders"),
                            Triple("New Year TV Flash Sale Broadcast", "Sent: 2,500 • Delivered: 99.8% • Read: 90.2%", "285 Converted Sales Orders"),
                            Triple("Re-engagement Follow-up Sequence", "Sent: 1,120 • Delivered: 100% • Read: 95.1%", "194 Converted Sales Orders")
                        )
                    ) { (campaignName, stats, result) ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(campaignName, fontWeight = FontWeight.Bold)
                                Text(stats, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
                            }
                            Text(result, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                        }
                        Divider()
                    }
                }
            }
        }
    }
}
