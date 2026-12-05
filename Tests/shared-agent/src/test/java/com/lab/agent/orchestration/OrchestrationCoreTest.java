package com.lab.agent.orchestration;

import static org.assertj.core.api.Assertions.assertThat;

import com.lab.agent.domain.RoutingPlan;
import com.lab.agent.infra.HeuristicSupervisorRouter;
import com.lab.agent.spi.WorkerDescriptor;
import com.lab.agent.spi.WorkerInvoker;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import reactor.core.publisher.Flux;

@DisplayName("OrchestrationCore")
class OrchestrationCoreTest {

  @Test
  @DisplayName("should invoke the routed worker")
  void shouldInvokeRoutedWorker() {
    WorkerInvoker invoker =
        new WorkerInvoker() {
          @Override
          public Flux<String> stream(String workerId, String systemPrompt, String task) {
            return Flux.just(workerId + ":" + task);
          }

          @Override
          public String invoke(String workerId, String systemPrompt, String task) {
            return workerId + ":" + task;
          }
        };
    OrchestrationCore core = new OrchestrationCore(new HeuristicSupervisorRouter(), invoker);
    String reply =
        core.run(
            "please search the codebase with grep",
            List.of(
                new WorkerDescriptor("coder", "grep codebase search tools"),
                new WorkerDescriptor("writer", "draft long form docs")));
    assertThat(reply).startsWith("coder:");
  }

  @Test
  @DisplayName("should expose routing plan primary from heuristic")
  void shouldExposeRoutingPlan() {
    RoutingPlan plan =
        new HeuristicSupervisorRouter()
            .planRoute("hello", List.of(new WorkerDescriptor("a", "alpha")));
    assertThat(plan.primaryWorkerId()).isEqualTo("a");
  }
}
