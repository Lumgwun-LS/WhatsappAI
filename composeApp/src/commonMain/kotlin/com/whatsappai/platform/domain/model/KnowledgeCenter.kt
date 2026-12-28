package com.whatsappai.platform.domain.model

import kotlinx.serialization.Serializable

@Serializable
enum class SocialPlatform {
    GITHUB,
    FACEBOOK,
    INSTAGRAM,
    TIKTOK,
    LINKEDIN,
    TWITTER_X
}

@Serializable
enum class SocialCommentAction {
    PUBLIC_REPLY,
    SEND_PRIVATE_DM,
    SEND_WHATSAPP_LINK,
    ESCALATE_SUPPORT_TICKET,
    IGNORE_SPAM
}

@Serializable
data class Attachment(
    val attachmentId: String,
    val fileName: String,
    val contentType: String, // application/pdf, image/png, video/mp4, image/jpeg
    val userId: String? = null,
    val orgId: String,
    val filePath: String? = null,
    val url: String? = null,
    val status: String = "UPLOADED", // UPLOADED, PROCESSING_RAG, INDEXED, FAILED
    val isSync: Boolean = true,
    val ragVectorChunkCount: Int = 0,
    val extractedText: String? = null,
    val category: String = "DOCUMENT", // FLYER, BROCHURE, PRICE_LIST, SPECIFICATIONS, POLICY
    val dateTime: String
)

@Serializable
data class WebsiteKnowledgeConfig(
    val id: String,
    val organizationId: String,
    val websiteUrl: String,
    val discoverPermittedPages: Boolean = true,
    val extractProductsAndServices: Boolean = true,
    val autoDetectChanges: Boolean = true,
    val refreshIntervalHours: Int = 24,
    val lastCrawledAt: String? = null,
    val indexedPagesCount: Int = 0,
    val status: ProcessingStatus = ProcessingStatus.COMPLETED
)

@Serializable
data class SocialMediaKnowledgeConfig(
    val id: String,
    val organizationId: String,
    val platform: SocialPlatform,
    val profileUrlOrHandle: String,
    val accessToken: String? = null,
    val autoImportPosts: Boolean = true,
    val autoReplyToComments: Boolean = true,
    val sendWhatsAppLinkInDm: Boolean = true,
    val importedItemsCount: Int = 0,
    val lastSyncedAt: String? = null
)

@Serializable
data class SocialComment(
    val id: String,
    val organizationId: String,
    val platform: SocialPlatform,
    val postId: String,
    val postTitle: String,
    val commenterName: String,
    val commenterHandle: String,
    val commentText: String,
    val aiGeneratedReply: String? = null,
    val actionTaken: SocialCommentAction = SocialCommentAction.PUBLIC_REPLY,
    val whatsappInviteUrl: String? = null,
    val status: ProcessingStatus = ProcessingStatus.COMPLETED,
    val createdAt: String
)

@Serializable
data class DocumentKnowledgeItem(
    val id: String,
    val organizationId: String,
    val fileName: String,
    val fileType: String, // PDF, DOCX, PNG, JPG
    val category: String, // FLYER, BROCHURE, PRICE_LIST, SPECIFICATIONS, POLICY
    val fileSizeKb: Long,
    val extractedText: String? = null,
    val vectorChunkCount: Int = 0,
    val status: ProcessingStatus = ProcessingStatus.COMPLETED,
    val uploadedAt: String
)

@Serializable
data class ProductCatalogItem(
    val id: String,
    val organizationId: String,
    val name: String,
    val price: Double,
    val currency: String = "NGN",
    val description: String,
    val imageUrls: List<String> = emptyList(),
    val isAvailable: Boolean = true,
    val variants: List<String> = emptyList(), // e.g. ["55-inch", "65-inch"]
    val discountPercentage: Double = 0.0,
    val productUrl: String? = null,
    val category: String? = null
)

@Serializable
data class PaymentConfiguration(
    val id: String,
    val organizationId: String,
    val approvedMethods: List<String> = listOf("BANK_TRANSFER", "CARD", "USSD"),
    val gatewayConnections: List<String> = listOf("STRIPE", "PAYSTACK", "FLUTTERWAVE"),
    val bankName: String? = null,
    val accountNumber: String? = null,
    val accountName: String? = null,
    val requireVerifiedGatewayWebhook: Boolean = true, // Strict Rule: AI must NEVER treat screenshot/claim as proof
    val receiptTemplateHeader: String = "Official Order Receipt",
    val receiptFooterNote: String = "Thank you for shopping with us!"
)

@Serializable
data class BusinessHoursConfig(
    val id: String,
    val organizationId: String,
    val timeZone: String = "Africa/Lagos",
    val openingTime: String = "08:00",
    val closingTime: String = "18:00",
    val workingDays: List<String> = listOf("MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY", "FRIDAY", "SATURDAY"),
    val holidays: List<String> = emptyList(),
    val emergencyContactPhone: String? = null,
    val afterHoursAiBehavior: String = "Take orders, capture details, answer FAQs using knowledge base, and create support tickets for unresolved issues"
)
