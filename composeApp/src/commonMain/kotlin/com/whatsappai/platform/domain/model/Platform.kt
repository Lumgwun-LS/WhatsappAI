package com.whatsappai.platform.domain.model

import kotlinx.serialization.Serializable

@Serializable
enum class UserRole {
    SUPER_ADMIN,
    ORG_ADMIN,
    AGENT_MANAGER,
    DEVELOPER,
    VIEWER
}

@Serializable
enum class SubscriptionTier {
    FREE_TRIAL,
    STARTER,
    BUSINESS,
    ENTERPRISE
}

@Serializable
enum class SubscriptionStatus {
    ACTIVE,
    PAST_DUE,
    CANCELED,
    EXPIRED
}

@Serializable
data class User(
    val id: String,
    val clerkId: String? = null,
    val email: String,
    val fullName: String,
    val avatarUrl: String? = null,
    val isVerified: Boolean = false,
    val createdAt: String,
    val updatedAt: String
)

@Serializable
data class Organization(
    val id: String,
    val name: String,
    val slug: String,
    val logoUrl: String? = null,
    val ownerId: String,
    val createdAt: String,
    val updatedAt: String
)

@Serializable
data class OrganizationMember(
    val id: String,
    val organizationId: String,
    val userId: String,
    val role: UserRole,
    val createdAt: String
)

@Serializable
data class Subscription(
    val id: String,
    val organizationId: String,
    val tier: SubscriptionTier,
    val status: SubscriptionStatus,
    val monthlyQuotaMessages: Long,
    val usedMessagesThisMonth: Long,
    val activeAgentsQuota: Int,
    val activeAgentsCount: Int,
    val currentPeriodStart: String,
    val currentPeriodEnd: String
)

@Serializable
data class UsageRecord(
    val id: String,
    val organizationId: String,
    val metric: String, // e.g., "WHATSAPP_MESSAGES", "AI_TOKENS", "RAG_EMBEDDINGS"
    val count: Long,
    val recordedAt: String
)

@Serializable
data class UserOrgContext(
    val currentUser: User,
    val currentOrganization: Organization,
    val memberRole: UserRole = UserRole.ORG_ADMIN,
    val subscription: Subscription? = null,
    val tenantIsolationToken: String = ""
)
