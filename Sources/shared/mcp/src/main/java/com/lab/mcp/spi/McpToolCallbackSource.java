package com.lab.mcp.spi;

import org.springframework.ai.tool.ToolCallback;

/**
 * Product or shared MCP client exposes tool callbacks for {@link com.lab.llm.loop.AgentLoop}. The
 * concrete MCP transport stays in the product until a second consumer needs the full client.
 */
@FunctionalInterface
public interface McpToolCallbackSource {

  /** Current MCP tool callbacks (may be empty). */
  ToolCallback[] toolCallbacks();
}
