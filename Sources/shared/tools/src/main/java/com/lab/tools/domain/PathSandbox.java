package com.lab.tools.domain;

import java.nio.file.Path;
import java.util.List;
import java.util.Objects;

/** Resolves user paths against allow-roots and rejects escapes. */
public final class PathSandbox {

  private final List<Path> allowRoots;

  /** Creates a PathSandbox. */
  public PathSandbox(List<Path> allowRoots) {
    this.allowRoots = List.copyOf(Objects.requireNonNull(allowRoots, "allowRoots"));
  }

  /** Resolves {@code relativeOrAbsolute} into an allowed absolute path. */
  public Path resolveAllowed(String relativeOrAbsolute) {
    if (allowRoots.isEmpty()) {
      throw new IllegalStateException("app.tools.system.allow-roots is empty");
    }
    Path candidate = Path.of(relativeOrAbsolute).toAbsolutePath().normalize();
    for (Path root : allowRoots) {
      if (candidate.startsWith(root)) {
        return candidate;
      }
    }
    throw new SecurityException("path outside allow-roots: " + candidate);
  }

  /** Returns configured allow-roots. */
  public List<Path> allowRoots() {
    return allowRoots;
  }
}
