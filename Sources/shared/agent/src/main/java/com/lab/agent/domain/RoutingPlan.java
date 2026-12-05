package com.lab.agent.domain;

import java.util.List;
import java.util.Objects;

/** Plan produced by a supervisor: primary worker id plus optional parallel subtasks. */
public record RoutingPlan(String primaryWorkerId, String reason, List<Subtask> subtasks) {

  /** Validates primary worker id and defensively copies subtasks. */
  public RoutingPlan {
    Objects.requireNonNull(primaryWorkerId, "primaryWorkerId");
    Objects.requireNonNull(reason, "reason");
    if (primaryWorkerId.isBlank()) {
      throw new IllegalArgumentException("primaryWorkerId must not be blank");
    }
    subtasks = subtasks == null ? List.of() : List.copyOf(subtasks);
  }

  /** Instruction for one worker that runs alongside the primary. */
  public record Subtask(String workerId, String instruction) {
    /** Validates non-blank worker id and non-null instruction. */
    public Subtask {
      Objects.requireNonNull(workerId, "workerId");
      Objects.requireNonNull(instruction, "instruction");
      if (workerId.isBlank()) {
        throw new IllegalArgumentException("workerId must not be blank");
      }
    }
  }

  /** Single-worker plan (no parallel subtasks). */
  public static RoutingPlan single(String workerId, String reason) {
    return new RoutingPlan(workerId, reason, List.of());
  }
}
