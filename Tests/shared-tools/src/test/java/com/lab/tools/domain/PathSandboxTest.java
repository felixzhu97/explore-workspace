package com.lab.tools.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

@DisplayName("PathSandbox")
class PathSandboxTest {

  @TempDir Path temp;

  @Test
  @DisplayName("should resolve path inside allow-root")
  void shouldResolvePathInsideAllowRoot() {
    PathSandbox sandbox = new PathSandbox(List.of(temp));
    Path child = temp.resolve("a.txt");
    assertThat(sandbox.resolveAllowed(child.toString()))
        .isEqualTo(child.toAbsolutePath().normalize());
  }

  @Test
  @DisplayName("should reject path outside allow-root")
  void shouldRejectPathOutsideAllowRoot() {
    PathSandbox sandbox = new PathSandbox(List.of(temp));
    assertThatThrownBy(() -> sandbox.resolveAllowed("/tmp/outside"))
        .isInstanceOf(SecurityException.class);
  }
}
