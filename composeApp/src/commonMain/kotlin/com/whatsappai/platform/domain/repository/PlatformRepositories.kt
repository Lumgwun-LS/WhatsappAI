package com.whatsappai.platform.domain.repository

import com.whatsappai.platform.domain.model.*

interface AuthRepository {
    suspend fun signInWithClerkToken(clerkToken: String): Result<User>
    suspend fun getCurrentUser(): Result<User>
    suspend fun getOrganizations(): Result<List<Organization>>
    suspend fun createOrganization(name: String, slug: String): Result<Organization>
    suspend fun signOut()
}

interface WhatsAppRepository {
    suspend fun getWhatsAppAccounts(orgId: String): Result<List<WhatsAppAccount>>
    suspend fun connectWhatsAppAccount(orgId: String, wabaId: String, accessToken: String): Result<WhatsAppAccount>
    suspend fun getConversations(orgId: String): Result<List<Conversation>>
    suspend fun getMessages(conversationId: String): Result<List<Message>>
    suspend fun sendMessage(orgId: String, conversationId: String, text: String): Result<Message>
    suspend fun sendTemplate(orgId: String, conversationId: String, templateId: String, params: List<String>): Result<Message>
    suspend fun getTemplates(orgId: String): Result<List<MessageTemplate>>
    
    // 3-Tiered Offline-First Identity Lookup (Level 1: Local Room/SQLite -> Level 2: Redis -> Level 3: PostgreSQL)
    suspend fun lookupInternalBackendUserOrOrgByPhone(phoneNumber: String): Result<VerifiedCustomerProfile?>
    
    // Intelligent Human Handoff & Auto-reply Pause
    suspend fun pauseAiAutoReply(conversationId: String): Result<Boolean>
    suspend fun resumeAiAutoReply(conversationId: String): Result<Boolean>
}

interface AIAgentRepository {
    suspend fun getAgents(orgId: String): Result<List<AIAgent>>
    suspend fun getAgentById(agentId: String): Result<AIAgent>
    suspend fun saveAgentConfiguration(agent: AIAgent): Result<AIAgent>
    
    // Interactive Test AI Agent Simulator
    suspend fun simulateChatResponse(agentId: String, userMessage: String): Result<String>
    
    // RAG Knowledge Base & Document ingestion
    suspend fun getKnowledgeBases(agentId: String): Result<List<KnowledgeBase>>
    suspend fun getDocuments(knowledgeBaseId: String): Result<List<KnowledgeDocument>>
    suspend fun addDocumentSource(
        knowledgeBaseId: String,
        orgId: String,
        title: String,
        sourceType: KnowledgeSourceType,
        contentOrUrl: String
    ): Result<KnowledgeDocument>
    
    suspend fun triggerDocumentProcessing(documentId: String): Result<KnowledgeDocument>
}

interface KnowledgeCenterRepository {
    // A. Website Knowledge
    suspend fun getWebsiteConfig(orgId: String): Result<WebsiteKnowledgeConfig?>
    suspend fun saveWebsiteConfig(config: WebsiteKnowledgeConfig): Result<WebsiteKnowledgeConfig>
    suspend fun triggerWebsiteCrawl(orgId: String): Result<Boolean>
    
    // B. Social Media & GitHub Knowledge
    suspend fun getSocialConfigs(orgId: String): Result<List<SocialMediaKnowledgeConfig>>
    suspend fun addSocialConfig(config: SocialMediaKnowledgeConfig): Result<SocialMediaKnowledgeConfig>
    
    // C. Document Knowledge
    suspend fun getDocuments(orgId: String): Result<List<DocumentKnowledgeItem>>
    suspend fun uploadDocument(orgId: String, fileName: String, category: String, fileBytes: ByteArray): Result<DocumentKnowledgeItem>
    
    // D. Product Catalog
    suspend fun getProducts(orgId: String): Result<List<ProductCatalogItem>>
    suspend fun saveProduct(product: ProductCatalogItem): Result<ProductCatalogItem>
    suspend fun deleteProduct(productId: String): Result<Boolean>
    
    // E. Payment Configuration
    suspend fun getPaymentConfig(orgId: String): Result<PaymentConfiguration?>
    suspend fun savePaymentConfig(config: PaymentConfiguration): Result<PaymentConfiguration>
    
    // F. Business Operating Hours
    suspend fun getBusinessHours(orgId: String): Result<BusinessHoursConfig?>
    suspend fun saveBusinessHours(config: BusinessHoursConfig): Result<BusinessHoursConfig>
}

interface HumanHandoffRepository {
    suspend fun getSupportTickets(orgId: String): Result<List<SupportTicket>>
    suspend fun createSupportTicket(
        orgId: String,
        conversationId: String,
        customerName: String,
        customerPhone: String,
        reason: HandoffReason,
        summary: String
    ): Result<SupportTicket>
    
    suspend fun resolveSupportTicket(ticketId: String, staffNotes: String): Result<SupportTicket>
}

interface CommerceRepository {
    suspend fun getSalesOrders(orgId: String): Result<List<SalesOrder>>
    suspend fun createSalesOrder(
        orgId: String,
        conversationId: String,
        customerName: String,
        customerPhone: String,
        items: List<OrderItem>
    ): Result<SalesOrder>
    
    suspend fun verifyPaymentWithGateway(orderId: String, paymentReference: String): Result<Boolean>
}

interface AutomationRepository {
    suspend fun getWorkflows(orgId: String): Result<List<Workflow>>
    suspend fun saveWorkflow(workflow: Workflow, triggers: List<WorkflowTrigger>, actions: List<WorkflowAction>): Result<Workflow>
    suspend fun deleteWorkflow(workflowId: String): Result<Boolean>
}

interface TransactionRepository {
    suspend fun getTransactions(orgId: String): Result<List<PaymentTransaction>>
    suspend fun createPaymentLink(
        orgId: String,
        conversationId: String,
        amount: Double,
        description: String
    ): Result<PaymentTransaction>
    
    suspend fun sendWhatsAppOtp(orgId: String, phoneNumber: String): Result<OtpChallenge>
    suspend fun verifyWhatsAppOtp(orgId: String, phoneNumber: String, code: String): Result<Boolean>
}

interface DeveloperRepository {
    suspend fun getApiKeys(orgId: String): Result<List<ApiKey>>
    suspend fun createApiKey(orgId: String, name: String): Result<ApiKey>
    suspend fun revokeApiKey(keyId: String): Result<Boolean>
    suspend fun getWebhooks(orgId: String): Result<List<WebhookEndpoint>>
    suspend fun createWebhook(orgId: String, url: String, events: List<String>): Result<WebhookEndpoint>
}
