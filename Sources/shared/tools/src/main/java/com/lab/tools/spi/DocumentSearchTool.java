package com.lab.tools.spi;

import java.util.List;

/** Document search capabilities for tool calling and MCP. Product modules implement this. */
public interface DocumentSearchTool {

  /** Searches uploaded documents. */
  String searchDocuments(String query, List<String> documentIds);

  /** Lists uploaded documents. */
  String listDocuments();
}
