package com.ai.common.infra.llm;

import com.ai.common.service.llm.ChatClientProfile;
import com.ai.common.service.llm.TextChatOptions;
import com.lab.llm.spi.LoopChatClientProvider;
import com.lab.llm.spi.LoopClientRequest;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

/**
 * Adapts the product {@link ChatClientFactory} to the shared {@link LoopChatClientProvider} SPI so
 * {@link com.lab.llm.loop.AgentLoop} can run without owning model beans.
 */
@Component
public class LoopChatClientProviderBridge implements LoopChatClientProvider {

  private final ChatClientFactory chatClientFactory;

  public LoopChatClientProviderBridge(ChatClientFactory chatClientFactory) {
    this.chatClientFactory = chatClientFactory;
  }

  @Override
  public ChatClient create(LoopClientRequest request) {
    TextChatOptions options =
        TextChatOptions.createOptions(null, null, true, request.systemPrompt());
    // Product factory still owns memory/tools merge; loop options.toolSearchEnabled is read via
    // app.ai.tool-search / app.agent.loop in configuration.
    return chatClientFactory.create(options, ChatClientProfile.TOOLS, request.conversationId());
  }
}
