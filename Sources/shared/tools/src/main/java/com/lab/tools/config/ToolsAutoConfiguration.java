package com.lab.tools.config;

import com.lab.tools.infra.system.BashTool;
import com.lab.tools.infra.system.GlobTool;
import com.lab.tools.infra.system.GrepTool;
import com.lab.tools.infra.system.ReadFileTool;
import com.lab.tools.infra.system.WriteFileTool;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

/** Registers sandboxed system tools when {@code app.tools.system.enabled=true}. */
@AutoConfiguration
@EnableConfigurationProperties(ToolSandboxProperties.class)
@ConditionalOnProperty(prefix = "app.tools.system", name = "enabled", havingValue = "true")
public class ToolsAutoConfiguration {

  @Bean
  @ConditionalOnMissingBean
  GrepTool grepTool(ToolSandboxProperties properties) {
    return new GrepTool(properties);
  }

  @Bean
  @ConditionalOnMissingBean
  GlobTool globTool(ToolSandboxProperties properties) {
    return new GlobTool(properties);
  }

  @Bean
  @ConditionalOnMissingBean
  ReadFileTool readFileTool(ToolSandboxProperties properties) {
    return new ReadFileTool(properties);
  }

  @Bean
  @ConditionalOnMissingBean
  WriteFileTool writeFileTool(ToolSandboxProperties properties) {
    return new WriteFileTool(properties);
  }

  @Bean
  @ConditionalOnMissingBean
  BashTool bashTool(ToolSandboxProperties properties) {
    return new BashTool(properties);
  }

  @Bean(name = "systemToolCallbacks")
  ToolCallback[] systemToolCallbacks(
      GrepTool grepTool,
      GlobTool globTool,
      ReadFileTool readFileTool,
      WriteFileTool writeFileTool,
      BashTool bashTool) {
    return MethodToolCallbackProvider.builder()
        .toolObjects(grepTool, globTool, readFileTool, writeFileTool, bashTool)
        .build()
        .getToolCallbacks();
  }
}
