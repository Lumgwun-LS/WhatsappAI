package com.whatsappai.platform.domain.model

import kotlinx.serialization.Serializable

@Serializable
enum class AIProvider {
    OPENAI,
    GEMINI,
    ANTHROPIC,
    AZURE_OPENAI,
    OLLAMA_LOCAL
}

@Serializable
enum class AIOperatingMode {
    MODE_24_7,        // AI responds to customers at all times
    MODE_AFTER_HOURS, // AI handles conversations only when staff are unavailable
    MODE_HYBRID       // AI assists staff and handles selected conversations automatically
}

@Serializable
enum class IndustryVertical {
    CUSTOMER_SUPPORT_AUTOMATION, // 24/7 inquiry handling, troubleshooting, ticket resolution
    OUTBOUND_SALES_LEADS,        // AI agents making outbound messages/calls, lead qualification, booking meetings
    APPOINTMENT_SCHEDULING,      // Healthcare clinics, hospitality/hotels, financial consultation
    ORDER_TRANSACTIONAL,         // Balance checks, returns processing, account updates, order tracking
    EMPLOYEE_ENTERPRISE,         // IT helpdesk, HR onboarding, internal knowledge retrieval
    ACCESSIBILITY_VOICE          // Voice-based interfaces, Speech-to-Text/Text-to-Speech for hands-free navigation
}

@Serializable
enum class ResponseLength {
    SHORT,
    MEDIUM,
    DETAILED
}

@Serializable
enum class UnknownQuestionPolicy {
    ESCALATE_TO_HUMAN,
    POLITE_FALLBACK,
    BEST_ATTEMPT_GUESS
}

@Serializable
enum class KnowledgeSourceType {
    WEBSITE_CRAWL,
    SOCIAL_MEDIA_GITHUB,
    PDF_DOCUMENT,
    FLYER_IMAGE_OCR,
    PRODUCT_CATALOG,
    PAYMENT_INSTRUCTIONS,
    VIDEO_TRANSCRIPTION,
    FAQ_LIST,
    CUSTOM_INSTRUCTIONS
}

@Serializable
enum class ProcessingStatus {
    PENDING,
    PROCESSING,
    COMPLETED,
    FAILED
}

@Serializable
enum class AgentToolCategory {
    AUTH_OTP,             // Sign Up/In verification & WhatsApp OTP dispatch
    NOTIFICATIONS_INBOX,  // Reminders for Appointments, Pending Payments, UserInBoxAct unread messages
    MEETINGS_CALENDAR,    // Meeting creation & scheduling in MeetingTab
    TASKS_BIZ_BOOK,       // Task management & Digital Biz Book entries
    TAXI_LOGISTICS,       // Taxi booking & parcel dispatch requests
    PROPERTY_REAL_ESTATE, // Property listing search, filter by location/budget & schedule tours
    ORGANIZATION_SUITE,   // CRM, Support Desk, Payment Links & Telephony/WebRTC escalation
    OUTBOUND_PROSPECTING, // Lead scoring, outbound prospect outreach & meeting booking
    HR_IT_HELPDESK,       // Internal employee onboarding, IT ticket resolution & policy search
    VOICE_ACCESSIBILITY   // Hands-free voice interface processing (STT / TTS)
}

@Serializable
data class AIAgent(
    val id: String,
    val organizationId: String,
    val name: String = "Une AI",
    val personality: String = "Friendly, intelligent, and professional",
    val businessDescription: String = "Une AI - Sales, Customer Support & Business Automation Assistant",
    val provider: AIProvider = AIProvider.OPENAI,
    val modelName: String = "gpt-4o-mini",
    val temperature: Double = 0.7,
    val systemPrompt: String = "You are Une AI, the intelligent sales, support, and business assistant for AwaHub. Provide accurate product details, answer inquiries, and automate orders.",
    val languagePreference: String = "English",
    val operatingMode: AIOperatingMode = AIOperatingMode.MODE_AFTER_HOURS,
    val industryVertical: IndustryVertical = IndustryVertical.CUSTOMER_SUPPORT_AUTOMATION,
    val timeZone: String = "Africa/Lagos",
    val responseLength: ResponseLength = ResponseLength.MEDIUM,
    val productRecommendationsEnabled: Boolean = true,
    val paymentAssistanceEnabled: Boolean = true,
    val orderCreationEnabled: Boolean = true,
    val voiceAccessibilityEnabled: Boolean = true,
    val refundApprovalPolicy: String = "Human approval required",
    val unknownQuestionsPolicy: UnknownQuestionPolicy = UnknownQuestionPolicy.ESCALATE_TO_HUMAN,
    val isHumanEscalationEnabled: Boolean = true,
    val escalationKeywordTrigger: String = "human, agent, representative",
    val maxTokensPerResponse: Int = 500,
    val isActive: Boolean = true,
    val createdAt: String,
    val updatedAt: String
)

@Serializable
data class KnowledgeBase(
    val id: String,
    val organizationId: String,
    val agentId: String,
    val name: String,
    val vectorTable: String = "kb_vectors",
    val embeddingModel: String = "text-embedding-3-small",
    val totalDocumentsCount: Int = 0,
    val totalChunksCount: Int = 0,
    val createdAt: String
)

@Serializable
data class KnowledgeDocument(
    val id: String,
    val knowledgeBaseId: String,
    val organizationId: String,
    val title: String,
    val sourceType: KnowledgeSourceType,
    val sourceUrlOrFile: String? = null,
    val extractedText: String? = null,
    val status: ProcessingStatus = ProcessingStatus.PENDING,
    val errorMessage: String? = null,
    val chunkCount: Int = 0,
    val createdAt: String,
    val updatedAt: String
)

@Serializable
data class AgentTool(
    val id: String,
    val agentId: String,
    val organizationId: String,
    val toolName: String, // e.g. "check_inventory", "create_payment_link", "schedule_booking"
    val category: AgentToolCategory = AgentToolCategory.ORGANIZATION_SUITE,
    val description: String,
    val apiEndpoint: String,
    val httpMethod: String = "POST",
    val parametersSchemaJson: String, // JSON schema for tool inputs
    val isEnabled: Boolean = true
)

@Serializable
data class AgentExecution(
    val id: String,
    val agentId: String,
    val conversationId: String,
    val organizationId: String,
    val userQuery: String,
    val retrievedChunks: List<String> = emptyList(),
    val toolsCalled: List<String> = emptyList(),
    val generatedResponse: String,
    val promptTokensUsed: Int = 0,
    val completionTokensUsed: Int = 0,
    val latencyMs: Long = 0,
    val timestamp: String
)
