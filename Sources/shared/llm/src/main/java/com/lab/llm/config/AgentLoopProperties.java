package com.lab.llm.config;

import com.lab.llm.loop.LoopOptions;
import org.springframework.boot.context.properties.ConfigurationProperties;

/** Binds {@code app.agent.loop.*} for products that enable the shared agent loop. */
@ConfigurationProperties(prefix = "app.agent.loop")
public class AgentLoopProperties {

  private int maxToolRounds = LoopOptions.DEFAULT_MAX_TOOL_ROUNDS;
  private boolean toolSearchEnabled = false;
  private Integer compressAfterChars;

  public int getMaxToolRounds() {
    return maxToolRounds;
  }

  public void setMaxToolRounds(int maxToolRounds) {
    this.maxToolRounds = maxToolRounds;
  }

  public boolean isToolSearchEnabled() {
    return toolSearchEnabled;
  }

  public void setToolSearchEnabled(boolean toolSearchEnabled) {
    this.toolSearchEnabled = toolSearchEnabled;
  }

  public Integer getCompressAfterChars() {
    return compressAfterChars;
  }

  public void setCompressAfterChars(Integer compressAfterChars) {
    this.compressAfterChars = compressAfterChars;
  }

  /** Converts to loop options. */
  public LoopOptions toOptions() {
    return new LoopOptions(maxToolRounds, toolSearchEnabled, compressAfterChars);
  }
}
