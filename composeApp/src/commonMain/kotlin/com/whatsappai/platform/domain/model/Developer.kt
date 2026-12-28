package com.whatsappai.platform.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class ApiKey(
    val id: String,
    val organizationId: String,
    val name: String,
    val keyPrefix: String, // e.g. "wa_live_..."
    val secretHash: String,
    val permissions: List<String> = listOf("*"),
    val isActive: Boolean = true,
    val lastUsedAt: String? = null,
    val createdAt: String
)

@Serializable
data class WebhookEndpoint(
    val id: String,
    val organizationId: String,
    val url: String,
    val description: String? = null,
    val secretKey: String,
    val subscribedEvents: List<String> = listOf("message.received", "payment.completed", "agent.escalated"),
    val isActive: Boolean = true,
    val createdAt: String
)

@Serializable
data class WebhookDelivery(
    val id: String,
    val webhookEndpointId: String,
    val organizationId: String,
    val eventType: String,
    val payloadJson: String,
    val responseStatusCode: Int? = null,
    val responseBody: String? = null,
    val isSuccess: Boolean = false,
    val deliveredAt: String
)

@Serializable
data class IntegrationCredential(
    val id: String,
    val organizationId: String,
    val providerName: String, // e.g. "CLERK", "META", "STRIPE", "PAYSTACK", "OPENAI", "AWS_S3"
    val apiKey: String? = null,
    val apiSecret: String? = null,
    val configJson: String? = null,
    val isEnabled: Boolean = true,
    val updatedAt: String
)
