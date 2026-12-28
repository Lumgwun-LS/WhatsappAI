package com.whatsappai.platform.domain.model

import kotlinx.serialization.Serializable

@Serializable
enum class WebhookEventType(val eventName: String) {
    MESSAGE_RECEIVED("message.received"),
    AI_RESPONDED("ai.responded"),
    ORDER_CREATED("order.created"),
    PAYMENT_VERIFIED("payment.verified"),
    HUMAN_ESCALATED("human.escalated"),
    TICKET_CREATED("ticket.created"),
    DOCUMENT_INDEXED("document.indexed")
}

@Serializable
enum class DeveloperSdkLanguage {
    KOTLIN,
    JAVASCRIPT_TYPESCRIPT,
    PYTHON,
    CURL
}

@Serializable
data class ApiKey(
    val id: String,
    val organizationId: String,
    val name: String,
    val keyPrefix: String, // e.g. "wa_live_9a8f7e..."
    val secretHash: String,
    val permissions: List<String> = listOf("messages:read", "messages:write", "agents:manage", "knowledge:ingest"),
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
    val subscribedEvents: List<String> = listOf(
        WebhookEventType.MESSAGE_RECEIVED.eventName,
        WebhookEventType.AI_RESPONDED.eventName,
        WebhookEventType.ORDER_CREATED.eventName,
        WebhookEventType.PAYMENT_VERIFIED.eventName,
        WebhookEventType.HUMAN_ESCALATED.eventName
    ),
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

@Serializable
data class DeveloperApiEndpointSpec(
    val httpMethod: String, // POST, GET, PUT, DELETE
    val path: String,       // e.g. "/api/v1/dev/messages/send"
    val summary: String,
    val requestBodyJson: String,
    val responseBodyJson: String
)
