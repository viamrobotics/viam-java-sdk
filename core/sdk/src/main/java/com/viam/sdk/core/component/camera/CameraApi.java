package com.viam.sdk.core.component.camera;

import com.google.protobuf.Struct;
import com.viam.common.v1.Common;
import com.viam.component.camera.v1.Camera.Image;
import com.viam.sdk.core.component.ComponentApi;
import java.util.List;
import java.util.Map.Entry;
import java.util.Optional;

/**
 * The camera API ({@code rdk:component:camera}). Implemented by {@link Camera}; implement it
 * directly to serve the camera API from an object that also serves other APIs.
 */
public interface CameraApi extends ComponentApi {

  Entry<List<Image>, Common.ResponseMetadata> getImages(
      Optional<List<String>> filterSourceNames,
      Optional<Struct> extra);
}
