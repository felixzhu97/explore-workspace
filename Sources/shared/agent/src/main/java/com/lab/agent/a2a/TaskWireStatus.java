package com.lab.agent.a2a;

/** A2A Task lifecycle values on the wire (no product Owner). */
public enum TaskWireStatus {
  SUBMITTED("submitted"),
  WORKING("working"),
  COMPLETED("completed"),
  FAILED("failed");

  private final String wireValue;

  TaskWireStatus(String wireValue) {
    this.wireValue = wireValue;
  }

  /** Returns the A2A JSON value. */
  public String wireValue() {
    return wireValue;
  }
}
