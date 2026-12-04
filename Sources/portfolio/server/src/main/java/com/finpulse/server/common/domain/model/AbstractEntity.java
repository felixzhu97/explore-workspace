package com.finpulse.server.common.domain.model;

/**
 * Portfolio-local alias of {@link com.lab.kernel.AbstractEntity}.
 */
public abstract class AbstractEntity<IdT extends AbstractEmbeddable>
    extends com.lab.kernel.AbstractEntity<IdT> {

  protected AbstractEntity() {
    super();
  }

  protected AbstractEntity(IdT id) {
    super(id);
  }
}
