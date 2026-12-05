package com.lab.agent.orchestration;

import com.lab.agent.domain.RoutingPlan;
import com.lab.agent.spi.SupervisorRouter;
import com.lab.agent.spi.WorkerDescriptor;
import com.lab.agent.spi.WorkerInvoker;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import reactor.core.publisher.Flux;

/**
 * Pure multi-worker orchestration: route → invoke primary (+ optional parallel subtasks) →
 * concatenate. Products supply descriptors and the {@link WorkerInvoker}.
 */
public final class OrchestrationCore {

  private final SupervisorRouter router;
  private final WorkerInvoker invoker;

  /** Creates an orchestration core with the given router and invoker. */
  public OrchestrationCore(SupervisorRouter router, WorkerInvoker invoker) {
    this.router = Objects.requireNonNull(router, "router");
    this.invoker = Objects.requireNonNull(invoker, "invoker");
  }

  /** Plans the route then runs workers; returns the synthesized reply. */
  public String run(String userMessage, List<WorkerDescriptor> workers) {
    RoutingPlan plan = router.planRoute(userMessage, workers);
    List<String> parts = new ArrayList<>();
    parts.add(invoker.invoke(plan.primaryWorkerId(), "", userMessage));
    for (RoutingPlan.Subtask sub : plan.subtasks()) {
      parts.add(invoker.invoke(sub.workerId(), "", sub.instruction()));
    }
    return String.join("\n\n", parts);
  }

  /** Streams primary worker tokens; subtasks run sync after the primary stream completes. */
  public Flux<String> stream(String userMessage, List<WorkerDescriptor> workers) {
    RoutingPlan plan = router.planRoute(userMessage, workers);
    Flux<String> primary = invoker.stream(plan.primaryWorkerId(), "", userMessage);
    if (plan.subtasks().isEmpty()) {
      return primary;
    }
    return primary.concatWith(
        Flux.defer(
            () -> {
              List<CompletableFuture<String>> futures =
                  plan.subtasks().stream()
                      .map(
                          sub ->
                              CompletableFuture.supplyAsync(
                                  () -> invoker.invoke(sub.workerId(), "", sub.instruction())))
                      .toList();
              List<String> extras =
                  futures.stream()
                      .map(CompletableFuture::join)
                      .filter(s -> s != null && !s.isBlank())
                      .toList();
              return extras.isEmpty()
                  ? Flux.empty()
                  : Flux.just("\n\n" + String.join("\n\n", extras));
            }));
  }
}
