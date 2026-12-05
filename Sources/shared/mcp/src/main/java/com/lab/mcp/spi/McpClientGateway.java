package com.lab.mcp.spi;

import com.lab.mcp.domain.McpConnectionStatus;

/**
 * Shared MCP client port. Product modules implement with Spring AI MCP; Loop merges {@link
 * McpToolCallbackSource#toolCallbacks()}.
 */
public interface McpClientGateway extends McpToolCallbackSource {

  /** Connection / tool registration snapshot. */
  McpConnectionStatus status();
}
