package com.lab.tools.infra.system;

import com.lab.tools.config.ToolSandboxProperties;
import com.lab.tools.domain.PathSandbox;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;

/** Content search under allow-roots (Java NIO; no shell). */
public class GrepTool {

  private final ToolSandboxProperties properties;

  /** Creates a GrepTool. */
  public GrepTool(ToolSandboxProperties properties) {
    this.properties = properties;
  }

  /** Searches file contents under allow-roots for a regex pattern. */
  @Tool(
      name = "grepFiles",
      description = "Search file contents under allow-roots for a regex pattern.")
  public String grepFiles(
      @ToolParam(description = "Java regex pattern") String pattern,
      @ToolParam(description = "Directory relative to an allow-root", required = false)
          String directory) {
    if (!properties.isReadEnabled()) {
      return "grep disabled";
    }
    PathSandbox sandbox = SystemToolsSupport.sandbox(properties);
    Path root =
        directory == null || directory.isBlank()
            ? sandbox.allowRoots().getFirst()
            : sandbox.resolveAllowed(directory);
    Pattern compiled = Pattern.compile(pattern);
    List<String> hits = new ArrayList<>();
    try (Stream<Path> walk = Files.walk(root)) {
      walk.filter(Files::isRegularFile)
          .limit(500)
          .forEach(
              path -> {
                try {
                  List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);
                  for (int i = 0; i < lines.size(); i++) {
                    if (compiled.matcher(lines.get(i)).find()) {
                      hits.add(path + ":" + (i + 1) + ":" + lines.get(i));
                      if (hits.size() >= 100) {
                        return;
                      }
                    }
                  }
                } catch (IOException ignored) {
                  // skip unreadable files
                }
              });
    } catch (IOException ex) {
      return "grep failed: " + ex.getMessage();
    }
    return SystemToolsSupport.truncate(
        hits.isEmpty() ? "no matches" : String.join("\n", hits), properties.getMaxOutputChars());
  }
}
