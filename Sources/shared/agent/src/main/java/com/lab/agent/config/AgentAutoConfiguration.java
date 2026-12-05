package com.lab.agent.config;

import com.lab.agent.infra.HeuristicSupervisorRouter;
import com.lab.agent.spi.SupervisorRouter;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;

/** Default cheap supervisor when the product does not provide one. */
@AutoConfiguration
public class AgentAutoConfiguration {

  @Bean
  @ConditionalOnMissingBean(SupervisorRouter.class)
  SupervisorRouter supervisorRouter() {
    return new HeuristicSupervisorRouter();
  }
}
