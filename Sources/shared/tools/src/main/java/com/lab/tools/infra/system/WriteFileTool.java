package com.lab.tools.infra.system;

import com.lab.tools.config.ToolSandboxProperties;
import com.lab.tools.domain.PathSandbox;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;

/** Write a text file under allow-roots (opt-in). */
public class WriteFileTool {

  private final ToolSandboxProperties properties;

  /** Creates a WriteFileTool. */
  public WriteFileTool(ToolSandboxProperties properties) {
    this.properties = properties;
  }

  /** Writes UTF-8 text to a file under allow-roots when write is enabled. */
  @Tool(name = "writeFile", description = "Write UTF-8 text to a file under allow-roots (opt-in).")
  public String writeFile(
      @ToolParam(description = "Path under allow-roots") String path,
      @ToolParam(description = "File contents") String content) {
    if (!properties.isWriteEnabled()) {
      return "write disabled; set app.tools.system.write-enabled=true";
    }
    PathSandbox sandbox = SystemToolsSupport.sandbox(properties);
    try {
      var target = sandbox.resolveAllowed(path);
      if (target.getParent() != null) {
        Files.createDirectories(target.getParent());
      }
      Files.writeString(target, content == null ? "" : content, StandardCharsets.UTF_8);
      return "wrote " + target;
    } catch (IOException | RuntimeException ex) {
      return "write failed: " + ex.getMessage();
    }
  }
}
