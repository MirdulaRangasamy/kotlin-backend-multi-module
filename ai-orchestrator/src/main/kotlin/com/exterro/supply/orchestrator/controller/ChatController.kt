package com.exterro.supply.orchestrator.controller

import org.springframework.ai.chat.client.ChatClient
import org.springframework.ai.mcp.SyncMcpToolCallbackProvider
import org.springframework.ai.tool.ToolCallback
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/chat")
class ChatController(
    builder: ChatClient.Builder,
    private val mcpProvider: SyncMcpToolCallbackProvider
) {

    private val chatClient = builder
        .defaultSystem("You are an Exterro Supply Chain Assistant. Use your tools to help. " +
                "If a tool is missing, inform the user they lack necessary permissions.")
        .build()

    @PostMapping
    fun chat(@RequestBody request: Map<String, String>): String {
        val userMessage = request["message"] ?: return "Empty message"

        val auth = SecurityContextHolder.getContext().authentication
        val isManager = auth?.authorities?.any { it.authority == "ROLE_MANAGER" } == true

        // 1. Define the tools
        val managerOnlyTools = setOf("createShipment", "updateShipment", "cancelShipment")
        val allowedTools = mcpProvider.toolCallbacks.filter { tool ->
            val toolName = tool.toolDefinition.name()
            if (managerOnlyTools.contains(toolName)) isManager else true
        }

        // 2. CREATE A DYNAMIC SYSTEM PROMPT
        val roleInstructions = if (isManager) {
            "You are logged in as a MANAGER. You have full access to create, update, and delete shipments."
        } else {
            "You are logged in as an OPERATOR. You can ONLY track shipments. " +
                    "If the user tries to create, update, or delete a shipment, politely explain that " +
                    "these actions require ROLE_MANAGER permissions and they should contact Alice or Diana."
        }

        // 3. Pass the dynamic instructions to the prompt
        return chatClient.prompt()
            .system(roleInstructions) // Overwrites/Adds to default system message
            .user(userMessage)
            .toolCallbacks(allowedTools)
            .call()
            .content() ?: "I'm having trouble connecting to the tools right now."
    }
}