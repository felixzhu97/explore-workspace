package com.lab.tools.infra.system;

import com.lab.tools.config.ToolSandboxProperties;
import com.lab.tools.domain.PathSandbox;
import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.PathMatcher;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;

/** Filename glob under allow-roots. */
public class GlobTool {

  private final ToolSandboxProperties properties;

  /** Creates a GlobTool. */
  public GlobTool(ToolSandboxProperties properties) {
    this.properties = properties;
  }

  /** Lists files under allow-roots matching a glob pattern. */
  @Tool(name = "globFiles", description = "List files under allow-roots matching a glob pattern.")
  public String globFiles(
      @ToolParam(description = "Glob such as **/*.java") String pattern,
      @ToolParam(description = "Directory relative to an allow-root", required = false)
          String directory) {
    if (!properties.isReadEnabled()) {
      return "glob disabled";
    }
    PathSandbox sandbox = SystemToolsSupport.sandbox(properties);
    Path root =
        directory == null || directory.isBlank()
            ? sandbox.allowRoots().getFirst()
            : sandbox.resolveAllowed(directory);
    PathMatcher matcher = FileSystems.getDefault().getPathMatcher("glob:" + pattern);
    try (Stream<Path> walk = Files.walk(root)) {
      String listing =
          walk.filter(Files::isRegularFile)
              .filter(path -> matcher.matches(root.relativize(path)) || matcher.matches(path))
              .limit(200)
              .map(Path::toString)
              .collect(Collectors.joining("\n"));
      return SystemToolsSupport.truncate(
          listing.isBlank() ? "no matches" : listing, properties.getMaxOutputChars());
    } catch (IOException ex) {
      return "glob failed: " + ex.getMessage();
    }
  }
}
