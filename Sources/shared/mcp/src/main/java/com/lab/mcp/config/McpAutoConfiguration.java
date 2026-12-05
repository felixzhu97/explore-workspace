package com.lab.mcp.config;

import org.springframework.boot.autoconfigure.AutoConfiguration;

/**
 * Marker auto-config for shared MCP ports. Product modules provide {@link
 * com.lab.mcp.spi.McpClientGateway} beans.
 */
@AutoConfiguration
public class McpAutoConfiguration {}
