package com.viam.sdk.core.service.mlmodel;

import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDManager;
import com.google.protobuf.Struct;
import com.viam.sdk.core.resource.ResourceApi;
import java.util.Map;
import java.util.Optional;

/**
 * The ML model service API ({@code rdk:service:mlmodel}). Implemented by {@link MLModel}.
 */
public interface MLModelApi extends ResourceApi {

  Map<String, NDArray> infer(
      Map<String, NDArray> inputTensors,
      NDManager manager,
      Optional<Struct> extra);

  Metadata getMetadata(Optional<Struct> extra);
}
