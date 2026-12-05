package com.lab.agent.a2a;

import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Owner-free A2A Agent Card shape for discovery. Products map catalog skills into {@link Skill}
 * entries and serve HTTP.
 */
public record AgentCardWire(
    String name,
    String description,
    String version,
    String url,
    List<Skill> skills,
    List<Map<String, String>> supportedInterfaces) {

  /** Applies defaults and defensive copies for optional card fields. */
  public AgentCardWire {
    Objects.requireNonNull(name, "name");
    Objects.requireNonNull(url, "url");
    description = description == null ? "" : description;
    version = version == null || version.isBlank() ? "1.0.0" : version;
    skills = skills == null ? List.of() : List.copyOf(skills);
    supportedInterfaces =
        supportedInterfaces == null ? List.of() : List.copyOf(supportedInterfaces);
  }

  /** One discoverable skill on the card. */
  public record Skill(String id, String name, String description) {
    /** Validates required skill identity fields. */
    public Skill {
      Objects.requireNonNull(id, "id");
      Objects.requireNonNull(name, "name");
      description = description == null ? "" : description;
    }
  }
}
