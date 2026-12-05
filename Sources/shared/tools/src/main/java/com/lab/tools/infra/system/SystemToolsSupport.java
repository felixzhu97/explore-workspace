package com.lab.tools.infra.system;

import com.lab.tools.config.ToolSandboxProperties;
import com.lab.tools.domain.PathSandbox;

final class SystemToolsSupport {

  private SystemToolsSupport() {}

  static PathSandbox sandbox(ToolSandboxProperties properties) {
    return new PathSandbox(properties.resolvedAllowRoots());
  }

  static String truncate(String value, int maxChars) {
    if (value == null) {
      return "";
    }
    if (value.length() <= maxChars) {
      return value;
    }
    return value.substring(0, maxChars) + "\n...[truncated]";
  }
}
