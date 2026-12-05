package com.lab.agent.spi;

import java.util.Objects;

/** Product-supplied worker metadata for routing (id + short capability blurb). */
public record WorkerDescriptor(String id, String description) {

  /** Validates non-blank worker id and non-null description. */
  public WorkerDescriptor {
    Objects.requireNonNull(id, "id");
    Objects.requireNonNull(description, "description");
    if (id.isBlank()) {
      throw new IllegalArgumentException("id must not be blank");
    }
  }
}
