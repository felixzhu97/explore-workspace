package com.lab.llm.spi;

import org.springframework.ai.chat.client.ChatClient;

/**
 * Product-supplied provider that builds a Spring AI {@link ChatClient} for one agent-loop turn.
 * Memory, prompts, and model beans stay in the product module.
 */
@FunctionalInterface
public interface LoopChatClientProvider {

  /** Builds a client configured for the loop request. */
  ChatClient create(LoopClientRequest request);
}
