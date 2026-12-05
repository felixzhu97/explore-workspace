package com.lab.tools.spi;

/** Web search capabilities for tool calling. Product modules implement this. */
public interface WebSearchTool {

  /** Searches the web. */
  String searchWeb(String query);
}
