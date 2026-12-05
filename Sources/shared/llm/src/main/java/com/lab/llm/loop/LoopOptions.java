package com.lab.llm.loop;

/**
 * Cost and safety knobs for a multi-round tool-calling turn. Products bind these from
 * configuration; shared code enforces them.
 */
public record LoopOptions(
    int maxToolRounds, boolean toolSearchEnabled, Integer compressAfterChars) {

  public static final int DEFAULT_MAX_TOOL_ROUNDS = 8;

  /** Creates a LoopOptions. */
  public LoopOptions {
    if (maxToolRounds < 1) {
      maxToolRounds = DEFAULT_MAX_TOOL_ROUNDS;
    }
  }

  /** Defaults tuned for Q&A with tools without runaway loops. */
  public static LoopOptions defaults() {
    return new LoopOptions(DEFAULT_MAX_TOOL_ROUNDS, false, null);
  }

  /** Caps tool rounds for cost control. */
  public LoopOptions withMaxToolRounds(int maxToolRounds) {
    return new LoopOptions(maxToolRounds, toolSearchEnabled, compressAfterChars);
  }
}
