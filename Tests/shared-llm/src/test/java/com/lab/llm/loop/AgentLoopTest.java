package com.lab.llm.loop;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.lab.llm.spi.LoopChatClientProvider;
import com.lab.llm.spi.LoopClientRequest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.ChatClient.CallResponseSpec;
import org.springframework.ai.chat.client.ChatClient.ChatClientRequestSpec;

@DisplayName("AgentLoop")
class AgentLoopTest {

  @Test
  @DisplayName("should call product chat client for a user turn")
  void shouldCallProductChatClient() {
    LoopChatClientProvider provider = mock(LoopChatClientProvider.class);
    ChatClient client = mock(ChatClient.class);
    ChatClientRequestSpec spec = mock(ChatClientRequestSpec.class);
    CallResponseSpec call = mock(CallResponseSpec.class);
    when(provider.create(any(LoopClientRequest.class))).thenReturn(client);
    when(client.prompt()).thenReturn(spec);
    when(spec.user(any(String.class))).thenReturn(spec);
    when(spec.call()).thenReturn(call);
    when(call.content()).thenReturn("ok");

    AgentLoop loop = new AgentLoop(provider);
    String answer = loop.run("hi", null, LoopOptions.defaults());

    assertThat(answer).isEqualTo("ok");
    verify(provider).create(any(LoopClientRequest.class));
  }
}
