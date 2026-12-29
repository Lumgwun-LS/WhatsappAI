package com.whatsappai.platform.domain.model

import kotlinx.serialization.Serializable

@Serializable
enum class MessageType {
    TEXT,
    IMAGE,
    DOCUMENT,
    AUDIO,
    VIDEO,
    TEMPLATE,
    LOCATION,
    INTERACTIVE_BUTTON,
    INTERACTIVE_LIST
}

@Serializable
enum class MessageDirection {
    INBOUND,
    OUTBOUND
}

@Serializable
enum class MessageStatus {
    PENDING,
    SENT,
    DELIVERED,
    READ,
    FAILED
}

@Serializable
enum class TemplateCategory {
    MARKETING,
    UTILITY,
    AUTHENTICATION
}

@Serializable
enum class MetaIntegrationType {
    BECOME_A_PARTNER_TECH_PROVIDER, // Onboards client accounts & organizations via Meta Embedded Signup
    INTEGRATE_WITH_DIRECT_API       // Direct integration using Awajimaa's own business phone number
}

@Serializable
enum class MetaWebhookField(val fieldName: String) {
    MESSAGES("messages"),
    MESSAGE_TEMPLATE_STATUS_UPDATE("message_template_status_update"),
    ACCOUNT_ALERTS("account_alerts"),
    ACCOUNT_REVIEW_UPDATE("account_review_update"),
    ACCOUNT_UPDATE("account_update"),
    BUSINESS_CAPABILITY_UPDATE("business_capability_update"),
    CALLS("calls"),
    PAYMENT_CONFIGURATION_UPDATE("payment_configuration_update"),
    PHONE_NUMBER_NAME_UPDATE("phone_number_name_update"),
    PHONE_NUMBER_QUALITY_UPDATE("phone_number_quality_update"),
    SECURITY("security"),
    SMB_APP_STATE_SYNC("smb_app_state_sync"),
    SMB_MESSAGE_ECHOES("smb_message_echoes")
}

@Serializable
enum class MetaPermissionScope(val permissionString: String) {
    WHATSAPP_BUSINESS_MESSAGING("whatsapp_business_messaging"),
    WHATSAPP_BUSINESS_MANAGEMENT("whatsapp_business_management"),
    WHATSAPP_BUSINESS_MANAGE_EVENTS("whatsapp_business_manage_events"),
    PAGES_MESSAGING("pages_messaging"),
    PAGES_READ_ENGAGEMENT("pages_read_engagement"),
    PAGES_MANAGE_METADATA("pages_manage_metadata"),
    PAGES_SHOW_LIST("pages_show_list"),
    LEADS_RETRIEVAL("leads_retrieval"),
    THREADS_BASIC("threads_basic"),
    CATALOG_MANAGEMENT("catalog_management"),
    INSTAGRAM_BASIC("instagram_basic"),
    LIVE_VIDEO_API("Live Video API"),
    MANAGE_APP_SOLUTION("manage_app_solution"),
    BUSINESS_MANAGEMENT("business_management"),
    ADS_MCP_MANAGEMENT("ads_mcp_management"),
    ADS_MANAGEMENT("ads_management"),
    ADS_READ("ads_read"),
    EMAIL("email")
}

@Serializable
data class MetaAppConfig(
    val faceBookAppId: String = "FaceBook_App_ID", // Loaded from gradle.properties (FaceBook_App_ID)
    val faceBookAppToken: String? = "FaceBook_App_Token", // Loaded from gradle.properties (FaceBook_App_Token)
    val appName: String = "Awajimaa App",
    val integrationType: MetaIntegrationType = MetaIntegrationType.BECOME_A_PARTNER_TECH_PROVIDER,
    val webhookVerifyToken: String = "awajimaa_whatsapp_webhook_secret_2026",
    val activeMetaPermissions: List<MetaPermissionScope> = listOf(
        MetaPermissionScope.WHATSAPP_BUSINESS_MESSAGING,
        MetaPermissionScope.WHATSAPP_BUSINESS_MANAGEMENT,
        MetaPermissionScope.PAGES_MESSAGING,
        MetaPermissionScope.PAGES_READ_ENGAGEMENT,
        MetaPermissionScope.LEADS_RETRIEVAL,
        MetaPermissionScope.THREADS_BASIC,
        MetaPermissionScope.CATALOG_MANAGEMENT,
        MetaPermissionScope.INSTAGRAM_BASIC,
        MetaPermissionScope.LIVE_VIDEO_API,
        MetaPermissionScope.MANAGE_APP_SOLUTION,
        MetaPermissionScope.BUSINESS_MANAGEMENT,
        MetaPermissionScope.EMAIL
    ),
    val subscribedWebhookFields: List<MetaWebhookField> = listOf(
        MetaWebhookField.MESSAGES,
        MetaWebhookField.MESSAGE_TEMPLATE_STATUS_UPDATE,
        MetaWebhookField.ACCOUNT_UPDATE,
        MetaWebhookField.BUSINESS_CAPABILITY_UPDATE,
        MetaWebhookField.PHONE_NUMBER_QUALITY_UPDATE,
        MetaWebhookField.CALLS,
        MetaWebhookField.SMB_APP_STATE_SYNC,
        MetaWebhookField.SMB_MESSAGE_ECHOES
    ),
    val isMarketingApiLeadCaptureEnabled: Boolean = true, // Capture & manage ad leads with Marketing API
    val isMetaAdsManagerEnabled: Boolean = true,          // Create & manage ads with Marketing API
    val isAdPerformanceAnalyticsEnabled: Boolean = true   // Measure ad performance data with Marketing API
)

@Serializable
data class WhatsAppAccount(
    val id: String,
    val organizationId: String,
    val wabaId: String, // WhatsApp Business Account ID
    val businessName: String,
    val isConnected: Boolean,
    val accessToken: String? = null,
    val isEmbeddedSignup: Boolean = true, // Connected via Meta Embedded Signup Flow
    val createdAt: String
)

@Serializable
data class WhatsAppPhoneNumber(
    val id: String,
    val whatsappAccountId: String,
    val organizationId: String,
    val phoneNumberId: String,
    val displayPhoneNumber: String,
    val verifiedName: String,
    val qualityRating: String = "GREEN",
    val isCoexistenceModeEnabled: Boolean = true, // WhatsApp Business App + Cloud API coexistence support
    val isActive: Boolean = true
)

@Serializable
data class Contact(
    val id: String,
    val organizationId: String,
    val whatsappId: String, // Phone number string e.g. "2348012345678"
    val name: String? = null,
    val verifiedFullName: String? = null,
    val isNinVerified: Boolean = false,
    val isQoreIdVerified: Boolean = false,
    val customerLoyaltyTier: String = "REGULAR",
    val totalPastOrdersCount: Int = 0,
    val profilePicUrl: String? = null,
    val tags: List<String> = emptyList(),
    val metadata: Map<String, String> = emptyMap(),
    val createdAt: String
)

@Serializable
data class VerifiedCustomerProfile(
    val phoneNumber: String,
    val verifiedFullName: String,
    val isFoundInLocalRoomDb: Boolean = true,        // Level 1: Local Room/SQLite Database (Works 100% Offline)
    val isFoundInRedisCache: Boolean = false,       // Level 2: Server Redis Memory Cache (<1ms)
    val isFoundInCentralPostgresDb: Boolean = false, // Level 3: Central Spring Boot PostgreSQL Query
    val isLinkedToAwajimaaUser: Boolean = true,
    val isLinkedToOrganization: Boolean = false,
    val linkedOrganizationName: String? = null,
    val verificationSource: String = "3-Tiered Offline-First (Room/SQLite -> Redis -> PostgreSQL)",
    val email: String? = null,
    val avatarUrl: String? = null,
    val loyaltyTier: String = "REGULAR",
    val activeOrdersCount: Int = 0
)

@Serializable
data class Conversation(
    val id: String,
    val organizationId: String,
    val phoneNumberId: String,
    val contactId: String,
    val assignedAgentId: String? = null,
    val isHumanEscalated: Boolean = false,
    val internalTeamNotes: List<String> = emptyList(), // Shared team inbox collaboration notes
    val lastMessageAt: String,
    val createdAt: String
)

@Serializable
data class Message(
    val id: String,
    val conversationId: String,
    val organizationId: String,
    val whatsappMessageId: String? = null,
    val direction: MessageDirection,
    val type: MessageType,
    val textContent: String? = null,
    val mediaUrl: String? = null,
    val caption: String? = null,
    val interactiveChoices: List<String> = emptyList(), // Quick reply buttons / interactive list choices
    val status: MessageStatus = MessageStatus.PENDING,
    val isGeneratedByAi: Boolean = false,
    val timestamp: String
)

@Serializable
data class MessageTemplate(
    val id: String,
    val organizationId: String,
    val name: String,
    val language: String = "en_US",
    val category: TemplateCategory,
    val bodyText: String,
    val headerType: String? = null, // TEXT, IMAGE, DOCUMENT
    val buttons: List<String> = emptyList(),
    val templateVariables: List<String> = listOf("name", "product", "orderLink"), // Official Meta personalized variables
    val status: String = "APPROVED" // APPROVED, PENDING, REJECTED
)

@Serializable
data class MessageDeliveryEvent(
    val id: String,
    val messageId: String,
    val status: MessageStatus,
    val rawPayload: String? = null,
    val eventTimestamp: String
)
