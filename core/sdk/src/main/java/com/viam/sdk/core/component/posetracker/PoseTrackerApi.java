package com.viam.sdk.core.component.posetracker;

import com.google.protobuf.Struct;
import com.viam.common.v1.Common;
import com.viam.sdk.core.component.ComponentApi;
import java.util.List;
import java.util.Map;

/**
 * The pose tracker API ({@code rdk:component:pose_tracker}). Implemented by {@link PoseTracker}.
 */
public interface PoseTrackerApi extends ComponentApi {

  Map<String, Common.PoseInFrame> getPoses(List<String> bodyNames, Struct extra);
}
