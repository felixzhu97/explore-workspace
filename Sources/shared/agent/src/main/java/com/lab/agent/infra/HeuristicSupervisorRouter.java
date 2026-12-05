package com.lab.agent.infra;

import com.lab.agent.domain.RoutingPlan;
import com.lab.agent.spi.SupervisorRouter;
import com.lab.agent.spi.WorkerDescriptor;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/**
 * Cheap local router: keyword match against worker descriptions, else first worker. Products can
 * replace with an LLM-backed {@link SupervisorRouter} bean.
 */
public final class HeuristicSupervisorRouter implements SupervisorRouter {

  @Override
  public RoutingPlan planRoute(String userMessage, List<WorkerDescriptor> workers) {
    Objects.requireNonNull(userMessage, "userMessage");
    if (workers == null || workers.isEmpty()) {
      throw new IllegalArgumentException("workers must not be empty");
    }
    String haystack = userMessage.toLowerCase(Locale.ROOT);
    for (WorkerDescriptor worker : workers) {
      String needle = worker.description().toLowerCase(Locale.ROOT);
      for (String token : needle.split("[\\s,;/]+")) {
        if (token.length() >= 4 && haystack.contains(token)) {
          return RoutingPlan.single(worker.id(), "matched token in description: " + token);
        }
      }
      if (haystack.contains(worker.id().toLowerCase(Locale.ROOT))) {
        return RoutingPlan.single(worker.id(), "matched worker id");
      }
    }
    WorkerDescriptor first = workers.getFirst();
    return RoutingPlan.single(first.id(), "default first worker");
  }
}
