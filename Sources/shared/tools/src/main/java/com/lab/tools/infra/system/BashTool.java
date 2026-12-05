package com.lab.tools.infra.system;

import com.lab.tools.config.ToolSandboxProperties;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;

/** Restricted process execution (opt-in allowlist). */
public class BashTool {

  private final ToolSandboxProperties properties;

  /** Creates a BashTool. */
  public BashTool(ToolSandboxProperties properties) {
    this.properties = properties;
  }

  /** Runs an allowlisted shell command under the sandbox. */
  @Tool(
      name = "runShell",
      description =
          "Run an allowlisted shell command under the sandbox (opt-in). First token must be"
              + " allowlisted.")
  public String runShell(@ToolParam(description = "Command and arguments") String commandLine) {
    if (!properties.isShellEnabled()) {
      return "shell disabled; set app.tools.system.shell-enabled=true";
    }
    if (commandLine == null || commandLine.isBlank()) {
      return "empty command";
    }
    List<String> tokens = tokenize(commandLine.trim());
    if (tokens.isEmpty()) {
      return "empty command";
    }
    String binary = tokens.getFirst();
    boolean allowed =
        properties.getShellAllowlist().stream().anyMatch(item -> item.equalsIgnoreCase(binary));
    if (!allowed) {
      return "command not allowlisted: " + binary;
    }
    if (properties.resolvedAllowRoots().isEmpty()) {
      return "app.tools.system.allow-roots is empty";
    }
    ProcessBuilder builder = new ProcessBuilder(tokens);
    builder.directory(properties.resolvedAllowRoots().getFirst().toFile());
    builder.redirectErrorStream(true);
    try {
      Process process = builder.start();
      boolean finished = process.waitFor(properties.getShellTimeoutMs(), TimeUnit.MILLISECONDS);
      if (!finished) {
        process.destroyForcibly();
        return "command timed out";
      }
      String output = readFully(process.getInputStream());
      return SystemToolsSupport.truncate(
          "exit=" + process.exitValue() + "\n" + output, properties.getMaxOutputChars());
    } catch (IOException | InterruptedException ex) {
      Thread.currentThread().interrupt();
      return "shell failed: " + ex.getMessage();
    }
  }

  private static List<String> tokenize(String commandLine) {
    List<String> tokens = new ArrayList<>();
    StringBuilder current = new StringBuilder();
    boolean inQuotes = false;
    for (int i = 0; i < commandLine.length(); i++) {
      char ch = commandLine.charAt(i);
      if (ch == '"') {
        inQuotes = !inQuotes;
        continue;
      }
      if (!inQuotes && Character.isWhitespace(ch)) {
        if (!current.isEmpty()) {
          tokens.add(current.toString());
          current.setLength(0);
        }
        continue;
      }
      current.append(ch);
    }
    if (!current.isEmpty()) {
      tokens.add(current.toString());
    }
    return tokens;
  }

  private static String readFully(InputStream in) throws IOException {
    ByteArrayOutputStream buffer = new ByteArrayOutputStream();
    in.transferTo(buffer);
    return buffer.toString(StandardCharsets.UTF_8);
  }
}
