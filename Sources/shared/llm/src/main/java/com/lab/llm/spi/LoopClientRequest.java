package com.lab.llm.spi;

import com.lab.llm.loop.LoopOptions;
import org.springframework.ai.tool.ToolCallback;

/** Inputs the product uses to assemble a ChatClient for {@link com.lab.llm.loop.AgentLoop}. */
public record LoopClientRequest(
    LoopOptions options, ToolCallback[] toolCallbacks, String conversationId, String systemPrompt) {

  /** Creates a LoopClientRequest. */
  public LoopClientRequest {
    toolCallbacks = toolCallbacks == null ? new ToolCallback[0] : toolCallbacks.clone();
    conversationId = conversationId == null || conversationId.isBlank() ? null : conversationId;
    systemPrompt = systemPrompt == null || systemPrompt.isBlank() ? null : systemPrompt;
  }
}
