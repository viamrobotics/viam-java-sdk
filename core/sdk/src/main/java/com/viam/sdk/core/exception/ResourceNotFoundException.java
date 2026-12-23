package com.viam.sdk.core.exception;

import io.grpc.Status;
import io.grpc.StatusRuntimeException;

public class ResourceNotFoundException extends StatusRuntimeException {

  public ResourceNotFoundException(String subtype, String name) {
    super(Status.NOT_FOUND.withDescription(
        String.format("No %s with name \"%s\" found in the manager", subtype, name)));
  }

  private ResourceNotFoundException(final String description) {
    super(Status.NOT_FOUND.withDescription(description));
  }

  /**
   * A resource with the requested name exists, but it is not of the requested type.
   */
  public static ResourceNotFoundException wrongType(final String subtype, final String name,
      final Class<?> actual, final Class<?> requested) {
    return new ResourceNotFoundException(String.format(
        "The %s with name \"%s\" is a %s, which is not a %s",
        subtype, name, actual.getName(), requested.getName()));
  }
}
