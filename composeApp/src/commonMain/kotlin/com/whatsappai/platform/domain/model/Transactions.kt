package com.whatsappai.platform.domain.model

import kotlinx.serialization.Serializable

@Serializable
enum class PaymentStatus {
    PENDING,
    COMPLETED,
    FAILED,
    REFUNDED
}

@Serializable
data class PaymentTransaction(
    val id: String,
    val organizationId: String,
    val conversationId: String? = null,
    val contactId: String? = null,
    val reference: String,
    val amount: Double,
    val currency: String = "NGN",
    val description: String,
    val paymentGateway: String = "STRIPE", // STRIPE, PAYSTACK, FLUTTERWAVE
    val paymentUrl: String? = null,
    val status: PaymentStatus = PaymentStatus.PENDING,
    val paidAt: String? = null,
    val createdAt: String
)

@Serializable
data class Receipt(
    val id: String,
    val paymentTransactionId: String,
    val organizationId: String,
    val receiptNumber: String,
    val pdfUrl: String? = null,
    val sentToWhatsApp: Boolean = false,
    val createdAt: String
)

@Serializable
data class OtpChallenge(
    val id: String,
    val organizationId: String,
    val recipientPhoneNumber: String,
    val codeHash: String,
    val isVerified: Boolean = false,
    val attempts: Int = 0,
    val expiresAt: String,
    val createdAt: String
)
