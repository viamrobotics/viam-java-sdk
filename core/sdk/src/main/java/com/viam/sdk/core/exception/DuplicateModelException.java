package com.viam.sdk.core.exception;

import com.viam.sdk.core.resource.Model;
import com.viam.sdk.core.resource.Subtype;
import java.util.Collection;

public class DuplicateModelException extends RuntimeException {

  public DuplicateModelException(final Subtype subtype, final Model model) {
    super(String.format(
        "Cannot add model with duplicate name \"%s/%s\" to the registry",
        subtype,
        model));
  }

  /**
   * A model is registered once. This is thrown when it is registered again, under any API.
   *
   * @param model    The model
   * @param existing The APIs the model is already registered under
   * @param added    The APIs of the rejected registration
   */
  public DuplicateModelException(final Model model, final Collection<Subtype> existing,
      final Collection<Subtype> added) {
    super(String.format(
        "Cannot register model \"%s\" under %s: it is already registered under %s. A model is "
            + "registered once; to serve it under several APIs, register it once with "
            + "Registry.registerMultiApi",
        model, added, existing));
  }
}
