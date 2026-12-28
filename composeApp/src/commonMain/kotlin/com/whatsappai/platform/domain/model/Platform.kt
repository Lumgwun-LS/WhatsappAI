package com.whatsappai.platform.domain.model

import kotlinx.serialization.Serializable

@Serializable
enum class UserRole {
    SUPER_ADMIN,
    ORG_ADMIN,
    AGENT_MANAGER,
    WORKER, // Organization Worker in AwaHubApp
    DEVELOPER,
    VIEWER
}

@Serializable
enum class WorkerPermission {
    CAN_RESPOND_ON_ORG_MESSAGING, // Explicit permission to respond on Organization messaging platform
    MANAGE_AI_AGENTS,
    MANAGE_KNOWLEDGE_BASE,
    MANAGE_BRANCHES_AND_DEPARTMENTS,
    DEVELOPER_PORTAL_ACCESS,      // Developer Dashboard access for creating API keys & webhooks scoped to Org
    VIEW_ANALYTICS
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
    val isWhiteLabelAgencyEnabled: Boolean = false, // White Label Agency Portal (BotSailor Reseller feature)
    val customDomain: String? = null,
    val brandName: String? = null,
    val brandLogoUrl: String? = null,
    val createdAt: String,
    val updatedAt: String
)

@Serializable
data class OfficeBranch(
    val id: String,
    val organizationId: String,
    val name: String, // e.g. "Abuja Main Branch", "Lagos Head Office"
    val city: String,
    val address: String,
    val phone: String? = null
)

@Serializable
data class Department(
    val id: String,
    val organizationId: String,
    val branchId: String? = null,
    val name: String, // e.g. "Sales & Orders", "Customer Support", "Finance & Billing", "Logistics"
    val code: String
)

@Serializable
data class Worker(
    val id: String,
    val organizationId: String,
    val branchId: String? = null,
    val departmentId: String? = null,
    val userId: String,
    val fullName: String,
    val email: String,
    val phone: String,
    val role: UserRole = UserRole.WORKER,
    val permissions: List<WorkerPermission> = listOf(
        WorkerPermission.CAN_RESPOND_ON_ORG_MESSAGING,
        WorkerPermission.DEVELOPER_PORTAL_ACCESS
    ),
    val canRespondOnOrgMessaging: Boolean = true,
    val isAvailableForHandoff: Boolean = true,
    val activeHandoffsCount: Int = 0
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
    val tier: SubscriptionTier = SubscriptionTier.BUSINESS,
    val status: SubscriptionStatus = SubscriptionStatus.ACTIVE,
    val totalAiCredits: Long = 100000,
    val remainingAiCredits: Long = 87060,
    val usedAiCreditsThisMonth: Long = 12940,
    val autoRechargeEnabled: Boolean = true,
    val autoRechargeThreshold: Long = 500,
    val monthlyQuotaMessages: Long = 50000,
    val usedMessagesThisMonth: Long = 12940,
    val activeAgentsQuota: Int = 5,
    val activeAgentsCount: Int = 4,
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
