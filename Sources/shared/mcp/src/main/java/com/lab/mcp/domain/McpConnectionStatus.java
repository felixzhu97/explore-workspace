package com.lab.mcp.domain;

import java.util.List;

/** Snapshot of MCP client connectivity for health / UI. */
public record McpConnectionStatus(
    boolean ready, int registeredTools, List<String> connectedServers) {

  /** Defensive copy of connected server names. */
  public McpConnectionStatus {
    connectedServers = connectedServers == null ? List.of() : List.copyOf(connectedServers);
  }

  /** Empty disconnected status. */
  public static McpConnectionStatus disconnected() {
    return new McpConnectionStatus(false, 0, List.of());
  }
}
