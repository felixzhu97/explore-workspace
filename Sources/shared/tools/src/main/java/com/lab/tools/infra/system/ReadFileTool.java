package com.lab.tools.infra.system;

import com.lab.tools.config.ToolSandboxProperties;
import com.lab.tools.domain.PathSandbox;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;

/** Read a text file under allow-roots. */
public class ReadFileTool {

  private final ToolSandboxProperties properties;

  /** Creates a ReadFileTool. */
  public ReadFileTool(ToolSandboxProperties properties) {
    this.properties = properties;
  }

  /** Reads a UTF-8 text file under allow-roots. */
  @Tool(name = "readFile", description = "Read a UTF-8 text file under allow-roots.")
  public String readFile(@ToolParam(description = "Path under allow-roots") String path) {
    if (!properties.isReadEnabled()) {
      return "read disabled";
    }
    PathSandbox sandbox = SystemToolsSupport.sandbox(properties);
    try {
      String content = Files.readString(sandbox.resolveAllowed(path), StandardCharsets.UTF_8);
      return SystemToolsSupport.truncate(content, properties.getMaxOutputChars());
    } catch (IOException | RuntimeException ex) {
      return "read failed: " + ex.getMessage();
    }
  }
}
