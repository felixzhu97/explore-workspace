package com.lab.llm.config;

import com.lab.llm.loop.AgentLoop;
import com.lab.llm.spi.LoopChatClientProvider;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

/** Registers {@link AgentLoop} when the product supplies a {@link LoopChatClientProvider}. */
@AutoConfiguration
@EnableConfigurationProperties(AgentLoopProperties.class)
public class LlmAutoConfiguration {

  @Bean
  @ConditionalOnBean(LoopChatClientProvider.class)
  @ConditionalOnMissingBean
  AgentLoop agentLoop(LoopChatClientProvider loopChatClientProvider) {
    return new AgentLoop(loopChatClientProvider);
  }
}
