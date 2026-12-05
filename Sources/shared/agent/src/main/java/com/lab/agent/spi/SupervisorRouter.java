package com.lab.agent.spi;

import com.lab.agent.domain.RoutingPlan;
import java.util.List;

/** Analyzes a user task and produces a routing plan for worker agents. */
@FunctionalInterface
public interface SupervisorRouter {

  /** Picks the workers that should handle the message. */
  RoutingPlan planRoute(String userMessage, List<WorkerDescriptor> workers);
}
