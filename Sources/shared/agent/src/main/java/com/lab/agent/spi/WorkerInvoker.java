package com.lab.agent.spi;

import reactor.core.publisher.Flux;

/**
 * Product-supplied port that runs one worker turn. Domain agent catalogs stay in the product;
 * shared orchestration only needs id + prompt + task text.
 */
public interface WorkerInvoker {

  /** Streams the worker answer. */
  Flux<String> stream(String workerId, String systemPrompt, String task);

  /** Returns the final worker answer. */
  String invoke(String workerId, String systemPrompt, String task);
}
