package com.whatsappai.platform.domain.model

import kotlinx.serialization.Serializable

@Serializable
enum class HandoffReason {
    CUSTOMER_REQUEST,
    PAYMENT_DISPUTE,
    REFUND_REQUEST,
    COMPLAINT,
    LOW_CONFIDENCE,
    SENSITIVE_ACCOUNT,
    UNAVAILABLE_INFO,
    MANAGEMENT_APPROVAL_REQUIRED
}

@Serializable
enum class TicketStatus {
    OPEN,
    IN_PROGRESS,
    RESOLVED,
    CLOSED
}

@Serializable
data class SupportTicket(
    val id: String,
    val organizationId: String,
    val conversationId: String,
    val customerName: String,
    val customerPhone: String,
    val triggerReason: HandoffReason,
    val initialSummary: String,
    val status: TicketStatus = TicketStatus.OPEN,
    val assignedStaffId: String? = null,
    val isAiAutoReplyPaused: Boolean = true, // Once human takes over, AI stops auto replies until released
    val createdAt: String,
    val resolvedAt: String? = null
)

@Serializable
data class OrderItem(
    val productId: String,
    val productName: String,
    val quantity: Int,
    val unitPrice: Double,
    val variantSelected: String? = null
)

@Serializable
data class SalesOrder(
    val id: String,
    val organizationId: String,
    val conversationId: String,
    val customerName: String,
    val customerPhone: String,
    val items: List<OrderItem>,
    val totalAmount: Double,
    val currency: String = "NGN",
    val paymentLinkUrl: String? = null,
    val paymentStatus: PaymentStatus = PaymentStatus.PENDING,
    val isPaymentVerifiedByGateway: Boolean = false,
    val receiptId: String? = null,
    val deliveryAddress: String? = null,
    val createdAt: String
)
