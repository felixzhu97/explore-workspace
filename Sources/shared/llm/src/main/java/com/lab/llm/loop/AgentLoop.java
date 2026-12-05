package com.lab.llm.loop;

import com.lab.llm.spi.LoopChatClientProvider;
import com.lab.llm.spi.LoopClientRequest;
import java.util.Objects;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.ToolCallback;
import reactor.core.publisher.Flux;

/**
 * Shared multi-round tool-calling turn for Q&A. Spring AI executes the tool loop inside {@link
 * ChatClient}; this type applies cost caps and optional compression of oversized tool payloads
 * before the call.
 */
public final class AgentLoop {

  private final LoopChatClientProvider chatClientProvider;

  /** Creates an AgentLoop. */
  public AgentLoop(LoopChatClientProvider chatClientProvider) {
    this.chatClientProvider = Objects.requireNonNull(chatClientProvider, "chatClientProvider");
  }

  /** Runs one user turn and returns the final assistant text. */
  public String run(String userMessage, ToolCallback[] tools, LoopOptions options) {
    return run(userMessage, tools, options, null, null);
  }

  /** Runs one user turn with conversation and system prompt. */
  public String run(
      String userMessage,
      ToolCallback[] tools,
      LoopOptions options,
      String conversationId,
      String systemPrompt) {
    Objects.requireNonNull(userMessage, "userMessage");
    LoopOptions opts = options == null ? LoopOptions.defaults() : options;
    String prompt = maybeCompress(userMessage, opts);
    ChatClient client =
        chatClientProvider.create(new LoopClientRequest(opts, tools, conversationId, systemPrompt));
    return client.prompt().user(prompt).call().content();
  }

  /** Streams assistant tokens for one user turn. */
  public Flux<String> stream(
      String userMessage,
      ToolCallback[] tools,
      LoopOptions options,
      String conversationId,
      String systemPrompt) {
    Objects.requireNonNull(userMessage, "userMessage");
    LoopOptions opts = options == null ? LoopOptions.defaults() : options;
    String prompt = maybeCompress(userMessage, opts);
    ChatClient client =
        chatClientProvider.create(new LoopClientRequest(opts, tools, conversationId, systemPrompt));
    return client.prompt().user(prompt).stream().content();
  }

  private static String maybeCompress(String userMessage, LoopOptions options) {
    Integer limit = options.compressAfterChars();
    if (limit == null || limit < 1 || userMessage.length() <= limit) {
      return userMessage;
    }
    int keep = Math.max(512, limit / 4);
    String head = userMessage.substring(0, keep);
    String tail = userMessage.substring(userMessage.length() - keep);
    return head
        + "\n\n[... truncated for cost; original length="
        + userMessage.length()
        + " ...]\n\n"
        + tail;
  }
}
