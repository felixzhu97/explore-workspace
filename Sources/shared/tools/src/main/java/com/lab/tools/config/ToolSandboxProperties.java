package com.lab.tools.config;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import org.springframework.boot.context.properties.ConfigurationProperties;

/** Sandbox for shared system tools ({@code app.tools.system.*}). */
@ConfigurationProperties(prefix = "app.tools.system")
public class ToolSandboxProperties {

  /** Absolute roots tools may read/write under. Empty = disabled for path tools. */
  private List<String> allowRoots = new ArrayList<>();

  private boolean readEnabled = true;
  private boolean writeEnabled = false;
  private boolean shellEnabled = false;
  private List<String> shellAllowlist = List.of("rg", "grep", "find", "ls", "cat", "head", "wc");
  private long shellTimeoutMs = 15_000L;
  private int maxOutputChars = 32_000;

  public List<String> getAllowRoots() {
    return allowRoots;
  }

  public void setAllowRoots(List<String> allowRoots) {
    this.allowRoots = allowRoots == null ? new ArrayList<>() : new ArrayList<>(allowRoots);
  }

  public boolean isReadEnabled() {
    return readEnabled;
  }

  public void setReadEnabled(boolean readEnabled) {
    this.readEnabled = readEnabled;
  }

  public boolean isWriteEnabled() {
    return writeEnabled;
  }

  public void setWriteEnabled(boolean writeEnabled) {
    this.writeEnabled = writeEnabled;
  }

  public boolean isShellEnabled() {
    return shellEnabled;
  }

  public void setShellEnabled(boolean shellEnabled) {
    this.shellEnabled = shellEnabled;
  }

  public List<String> getShellAllowlist() {
    return shellAllowlist;
  }

  public void setShellAllowlist(List<String> shellAllowlist) {
    this.shellAllowlist = shellAllowlist == null ? List.of() : List.copyOf(shellAllowlist);
  }

  public long getShellTimeoutMs() {
    return shellTimeoutMs;
  }

  public void setShellTimeoutMs(long shellTimeoutMs) {
    this.shellTimeoutMs = shellTimeoutMs;
  }

  public int getMaxOutputChars() {
    return maxOutputChars;
  }

  public void setMaxOutputChars(int maxOutputChars) {
    this.maxOutputChars = maxOutputChars;
  }

  /** Resolves configured roots to absolute normalized paths. */
  public List<Path> resolvedAllowRoots() {
    return allowRoots.stream().map(root -> Path.of(root).toAbsolutePath().normalize()).toList();
  }
}
