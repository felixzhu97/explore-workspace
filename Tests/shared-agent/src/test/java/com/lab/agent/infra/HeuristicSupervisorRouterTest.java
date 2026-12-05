package com.lab.agent.infra;

import static org.assertj.core.api.Assertions.assertThat;

import com.lab.agent.domain.RoutingPlan;
import com.lab.agent.spi.WorkerDescriptor;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("HeuristicSupervisorRouter")
class HeuristicSupervisorRouterTest {

  @Test
  @DisplayName("should route to worker matching description token")
  void shouldRouteToMatchingWorker() {
    HeuristicSupervisorRouter router = new HeuristicSupervisorRouter();
    RoutingPlan plan =
        router.planRoute(
            "please search the codebase with grep",
            List.of(
                new WorkerDescriptor("coder", "grep codebase search tools"),
                new WorkerDescriptor("writer", "draft long form docs")));
    assertThat(plan.primaryWorkerId()).isEqualTo("coder");
  }

  @Test
  @DisplayName("should fall back to first worker when nothing matches")
  void shouldFallBackToFirstWorker() {
    HeuristicSupervisorRouter router = new HeuristicSupervisorRouter();
    RoutingPlan plan =
        router.planRoute(
            "hello",
            List.of(new WorkerDescriptor("a", "alpha"), new WorkerDescriptor("b", "beta")));
    assertThat(plan.primaryWorkerId()).isEqualTo("a");
  }
}
