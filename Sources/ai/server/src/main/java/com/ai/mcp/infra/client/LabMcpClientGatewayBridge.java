package com.ai.mcp.infra.client;

import com.lab.mcp.domain.McpConnectionStatus;
import com.lab.mcp.spi.McpClientGateway;
import java.util.List;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.stereotype.Component;

/**
 * Exposes the product MCP registry as the shared {@link McpClientGateway} port for AgentLoop
 * consumers.
 */
@Component
@ConditionalOnBean(SpringAiMcpClientGateway.class)
public class LabMcpClientGatewayBridge implements McpClientGateway {

  private final SpringAiMcpClientGateway delegate;

  /** Bridges the product MCP client bean into the shared gateway port. */
  public LabMcpClientGatewayBridge(ObjectProvider<SpringAiMcpClientGateway> delegate) {
    this.delegate = delegate.getObject();
  }

  @Override
  public ToolCallback[] toolCallbacks() {
    return delegate.getRegisteredToolCallbacks();
  }

  @Override
  public McpConnectionStatus status() {
    List<String> servers = delegate.listServers().keySet().stream().toList();
    return new McpConnectionStatus(delegate.countTools() >= 0, delegate.countTools(), servers);
  }
}
