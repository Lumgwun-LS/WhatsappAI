package com.whatsappai.platform.domain.model

import kotlinx.serialization.Serializable

@Serializable
enum class TriggerType {
    NEW_WHATSAPP_MESSAGE,
    KEYWORD_MATCH,
    SCHEDULED_CRON,
    NEW_CONTACT,
    PAYMENT_RECEIVED,
    ORDER_STATUS_CHANGED,
    HUMAN_ESCALATION_REQUESTED,
    ABANDONED_CART_DETECTED,      // BotSailor feature: E-commerce abandoned cart trigger
    COD_VERIFICATION_REQUESTED,    // BotSailor feature: Cash on delivery order verification
    TIMED_NO_PURCHASE_SEQUENCE     // BotSailor feature: Timed follow-up sequence when customer drops off
}

@Serializable
enum class ActionType {
    SEND_WHATSAPP_MESSAGE,
    SEND_WHATSAPP_TEMPLATE,
    TRIGGER_UNE_AI_AGENT,
    GENERATE_PAYMENT_LINK,
    SEND_OTP,
    HTTP_WEBHOOK_CALL,
    ASSIGN_CONVERSATION_TO_WORKER,
    UPDATE_CONTACT_TAGS,
    SEND_BROADCAST_CAMPAIGN,
    TRIGGER_TIMED_FOLLOW_UP
}

@Serializable
data class Workflow(
    val id: String,
    val organizationId: String,
    val name: String,
    val description: String? = null,
    val isVisualFlowBuilderEnabled: Boolean = true,
    val isActive: Boolean = true,
    val createdAt: String,
    val updatedAt: String
)

@Serializable
data class WorkflowTrigger(
    val id: String,
    val workflowId: String,
    val organizationId: String,
    val triggerType: TriggerType,
    val configJson: String // e.g. {"keyword": "price", "matchType": "EXACT"}
)

@Serializable
data class WorkflowAction(
    val id: String,
    val workflowId: String,
    val organizationId: String,
    val actionOrder: Int,
    val actionType: ActionType,
    val configJson: String // Action configuration parameters
)

@Serializable
data class BroadcastCampaign(
    val id: String,
    val organizationId: String,
    val campaignName: String,
    val targetSegmentTag: String = "ALL_OPTED_IN",
    val templateId: String,
    val scheduledAt: String,
    val status: String = "SENT", // SCHEDULED, SENDING, SENT, COMPLETED
    val sentCount: Long = 0,
    val deliveredCount: Long = 0,
    val readCount: Long = 0,
    val convertedOrdersCount: Long = 0
)

@Serializable
data class FollowUpSequenceStep(
    val id: String,
    val workflowId: String,
    val stepOrder: Int,
    val delayHours: Int, // e.g. 2 hours after no purchase
    val actionType: ActionType,
    val messageTemplateId: String? = null,
    val conditionRulesJson: String = "{}"
)

@Serializable
data class WorkflowExecution(
    val id: String,
    val workflowId: String,
    val organizationId: String,
    val triggerPayloadJson: String,
    val status: String = "SUCCESS", // SUCCESS, FAILED, RUNNING
    val errorDetails: String? = null,
    val executedAt: String
)
