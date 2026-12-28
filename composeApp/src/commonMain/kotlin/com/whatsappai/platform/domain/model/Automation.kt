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
    HUMAN_ESCALATION_REQUESTED
}

@Serializable
enum class ActionType {
    SEND_WHATSAPP_MESSAGE,
    SEND_WHATSAPP_TEMPLATE,
    TRIGGER_AI_AGENT,
    GENERATE_PAYMENT_LINK,
    SEND_OTP,
    HTTP_WEBHOOK_CALL,
    ASSIGN_CONVERSATION,
    UPDATE_CONTACT_TAGS
}

@Serializable
data class Workflow(
    val id: String,
    val organizationId: String,
    val name: String,
    val description: String? = null,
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
data class WorkflowExecution(
    val id: String,
    val workflowId: String,
    val organizationId: String,
    val triggerPayloadJson: String,
    val status: String = "SUCCESS", // SUCCESS, FAILED, RUNNING
    val errorDetails: String? = null,
    val executedAt: String
)
