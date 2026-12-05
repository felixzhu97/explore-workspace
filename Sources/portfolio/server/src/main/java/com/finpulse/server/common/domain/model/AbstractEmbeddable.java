package com.finpulse.server.common.domain.model;

/**
 * Portfolio-local alias of {@link com.lab.kernel.AbstractEmbeddable}.
 *
 * <p>Remaining domain types still import this package; migrate call sites to {@code
 * com.lab.kernel} incrementally (see portfolio/server/README migration note).
 */
public abstract class AbstractEmbeddable extends com.lab.kernel.AbstractEmbeddable {}
