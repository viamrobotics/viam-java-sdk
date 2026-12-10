package com.viam.component.gripper.v1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * An GripperService services all grippers associated with a robot
 * </pre>
 */
@io.grpc.stub.annotations.GrpcGenerated
public final class GripperServiceGrpc {

  private GripperServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "viam.component.gripper.v1.GripperService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.viam.component.gripper.v1.Gripper.OpenRequest,
      com.viam.component.gripper.v1.Gripper.OpenResponse> getOpenMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Open",
      requestType = com.viam.component.gripper.v1.Gripper.OpenRequest.class,
      responseType = com.viam.component.gripper.v1.Gripper.OpenResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.viam.component.gripper.v1.Gripper.OpenRequest,
      com.viam.component.gripper.v1.Gripper.OpenResponse> getOpenMethod() {
    io.grpc.MethodDescriptor<com.viam.component.gripper.v1.Gripper.OpenRequest, com.viam.component.gripper.v1.Gripper.OpenResponse> getOpenMethod;
    if ((getOpenMethod = GripperServiceGrpc.getOpenMethod) == null) {
      synchronized (GripperServiceGrpc.class) {
        if ((getOpenMethod = GripperServiceGrpc.getOpenMethod) == null) {
          GripperServiceGrpc.getOpenMethod = getOpenMethod =
              io.grpc.MethodDescriptor.<com.viam.component.gripper.v1.Gripper.OpenRequest, com.viam.component.gripper.v1.Gripper.OpenResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Open"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.component.gripper.v1.Gripper.OpenRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.component.gripper.v1.Gripper.OpenResponse.getDefaultInstance()))
              .build();
        }
      }
    }
    return getOpenMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.viam.component.gripper.v1.Gripper.GrabRequest,
      com.viam.component.gripper.v1.Gripper.GrabResponse> getGrabMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Grab",
      requestType = com.viam.component.gripper.v1.Gripper.GrabRequest.class,
      responseType = com.viam.component.gripper.v1.Gripper.GrabResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.viam.component.gripper.v1.Gripper.GrabRequest,
      com.viam.component.gripper.v1.Gripper.GrabResponse> getGrabMethod() {
    io.grpc.MethodDescriptor<com.viam.component.gripper.v1.Gripper.GrabRequest, com.viam.component.gripper.v1.Gripper.GrabResponse> getGrabMethod;
    if ((getGrabMethod = GripperServiceGrpc.getGrabMethod) == null) {
      synchronized (GripperServiceGrpc.class) {
        if ((getGrabMethod = GripperServiceGrpc.getGrabMethod) == null) {
          GripperServiceGrpc.getGrabMethod = getGrabMethod =
              io.grpc.MethodDescriptor.<com.viam.component.gripper.v1.Gripper.GrabRequest, com.viam.component.gripper.v1.Gripper.GrabResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Grab"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.component.gripper.v1.Gripper.GrabRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.component.gripper.v1.Gripper.GrabResponse.getDefaultInstance()))
              .build();
        }
      }
    }
    return getGrabMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.viam.component.gripper.v1.Gripper.StopRequest,
      com.viam.component.gripper.v1.Gripper.StopResponse> getStopMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Stop",
      requestType = com.viam.component.gripper.v1.Gripper.StopRequest.class,
      responseType = com.viam.component.gripper.v1.Gripper.StopResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.viam.component.gripper.v1.Gripper.StopRequest,
      com.viam.component.gripper.v1.Gripper.StopResponse> getStopMethod() {
    io.grpc.MethodDescriptor<com.viam.component.gripper.v1.Gripper.StopRequest, com.viam.component.gripper.v1.Gripper.StopResponse> getStopMethod;
    if ((getStopMethod = GripperServiceGrpc.getStopMethod) == null) {
      synchronized (GripperServiceGrpc.class) {
        if ((getStopMethod = GripperServiceGrpc.getStopMethod) == null) {
          GripperServiceGrpc.getStopMethod = getStopMethod =
              io.grpc.MethodDescriptor.<com.viam.component.gripper.v1.Gripper.StopRequest, com.viam.component.gripper.v1.Gripper.StopResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Stop"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.component.gripper.v1.Gripper.StopRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.component.gripper.v1.Gripper.StopResponse.getDefaultInstance()))
              .build();
        }
      }
    }
    return getStopMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.viam.component.gripper.v1.Gripper.IsMovingRequest,
      com.viam.component.gripper.v1.Gripper.IsMovingResponse> getIsMovingMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "IsMoving",
      requestType = com.viam.component.gripper.v1.Gripper.IsMovingRequest.class,
      responseType = com.viam.component.gripper.v1.Gripper.IsMovingResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.viam.component.gripper.v1.Gripper.IsMovingRequest,
      com.viam.component.gripper.v1.Gripper.IsMovingResponse> getIsMovingMethod() {
    io.grpc.MethodDescriptor<com.viam.component.gripper.v1.Gripper.IsMovingRequest, com.viam.component.gripper.v1.Gripper.IsMovingResponse> getIsMovingMethod;
    if ((getIsMovingMethod = GripperServiceGrpc.getIsMovingMethod) == null) {
      synchronized (GripperServiceGrpc.class) {
        if ((getIsMovingMethod = GripperServiceGrpc.getIsMovingMethod) == null) {
          GripperServiceGrpc.getIsMovingMethod = getIsMovingMethod =
              io.grpc.MethodDescriptor.<com.viam.component.gripper.v1.Gripper.IsMovingRequest, com.viam.component.gripper.v1.Gripper.IsMovingResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "IsMoving"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.component.gripper.v1.Gripper.IsMovingRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.component.gripper.v1.Gripper.IsMovingResponse.getDefaultInstance()))
              .build();
        }
      }
    }
    return getIsMovingMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.viam.component.gripper.v1.Gripper.IsHoldingSomethingRequest,
      com.viam.component.gripper.v1.Gripper.IsHoldingSomethingResponse> getIsHoldingSomethingMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "IsHoldingSomething",
      requestType = com.viam.component.gripper.v1.Gripper.IsHoldingSomethingRequest.class,
      responseType = com.viam.component.gripper.v1.Gripper.IsHoldingSomethingResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.viam.component.gripper.v1.Gripper.IsHoldingSomethingRequest,
      com.viam.component.gripper.v1.Gripper.IsHoldingSomethingResponse> getIsHoldingSomethingMethod() {
    io.grpc.MethodDescriptor<com.viam.component.gripper.v1.Gripper.IsHoldingSomethingRequest, com.viam.component.gripper.v1.Gripper.IsHoldingSomethingResponse> getIsHoldingSomethingMethod;
    if ((getIsHoldingSomethingMethod = GripperServiceGrpc.getIsHoldingSomethingMethod) == null) {
      synchronized (GripperServiceGrpc.class) {
        if ((getIsHoldingSomethingMethod = GripperServiceGrpc.getIsHoldingSomethingMethod) == null) {
          GripperServiceGrpc.getIsHoldingSomethingMethod = getIsHoldingSomethingMethod =
              io.grpc.MethodDescriptor.<com.viam.component.gripper.v1.Gripper.IsHoldingSomethingRequest, com.viam.component.gripper.v1.Gripper.IsHoldingSomethingResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "IsHoldingSomething"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.component.gripper.v1.Gripper.IsHoldingSomethingRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.component.gripper.v1.Gripper.IsHoldingSomethingResponse.getDefaultInstance()))
              .build();
        }
      }
    }
    return getIsHoldingSomethingMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.viam.component.gripper.v1.Gripper.GetCurrentInputsRequest,
      com.viam.component.gripper.v1.Gripper.GetCurrentInputsResponse> getGetCurrentInputsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetCurrentInputs",
      requestType = com.viam.component.gripper.v1.Gripper.GetCurrentInputsRequest.class,
      responseType = com.viam.component.gripper.v1.Gripper.GetCurrentInputsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.viam.component.gripper.v1.Gripper.GetCurrentInputsRequest,
      com.viam.component.gripper.v1.Gripper.GetCurrentInputsResponse> getGetCurrentInputsMethod() {
    io.grpc.MethodDescriptor<com.viam.component.gripper.v1.Gripper.GetCurrentInputsRequest, com.viam.component.gripper.v1.Gripper.GetCurrentInputsResponse> getGetCurrentInputsMethod;
    if ((getGetCurrentInputsMethod = GripperServiceGrpc.getGetCurrentInputsMethod) == null) {
      synchronized (GripperServiceGrpc.class) {
        if ((getGetCurrentInputsMethod = GripperServiceGrpc.getGetCurrentInputsMethod) == null) {
          GripperServiceGrpc.getGetCurrentInputsMethod = getGetCurrentInputsMethod =
              io.grpc.MethodDescriptor.<com.viam.component.gripper.v1.Gripper.GetCurrentInputsRequest, com.viam.component.gripper.v1.Gripper.GetCurrentInputsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetCurrentInputs"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.component.gripper.v1.Gripper.GetCurrentInputsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.component.gripper.v1.Gripper.GetCurrentInputsResponse.getDefaultInstance()))
              .build();
        }
      }
    }
    return getGetCurrentInputsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.viam.component.gripper.v1.Gripper.GoToInputsRequest,
      com.viam.component.gripper.v1.Gripper.GoToInputsResponse> getGoToInputsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GoToInputs",
      requestType = com.viam.component.gripper.v1.Gripper.GoToInputsRequest.class,
      responseType = com.viam.component.gripper.v1.Gripper.GoToInputsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.viam.component.gripper.v1.Gripper.GoToInputsRequest,
      com.viam.component.gripper.v1.Gripper.GoToInputsResponse> getGoToInputsMethod() {
    io.grpc.MethodDescriptor<com.viam.component.gripper.v1.Gripper.GoToInputsRequest, com.viam.component.gripper.v1.Gripper.GoToInputsResponse> getGoToInputsMethod;
    if ((getGoToInputsMethod = GripperServiceGrpc.getGoToInputsMethod) == null) {
      synchronized (GripperServiceGrpc.class) {
        if ((getGoToInputsMethod = GripperServiceGrpc.getGoToInputsMethod) == null) {
          GripperServiceGrpc.getGoToInputsMethod = getGoToInputsMethod =
              io.grpc.MethodDescriptor.<com.viam.component.gripper.v1.Gripper.GoToInputsRequest, com.viam.component.gripper.v1.Gripper.GoToInputsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GoToInputs"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.component.gripper.v1.Gripper.GoToInputsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.component.gripper.v1.Gripper.GoToInputsResponse.getDefaultInstance()))
              .build();
        }
      }
    }
    return getGoToInputsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.viam.component.gripper.v1.Gripper.SetPercentOpenRequest,
      com.viam.component.gripper.v1.Gripper.SetPercentOpenResponse> getSetPercentOpenMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SetPercentOpen",
      requestType = com.viam.component.gripper.v1.Gripper.SetPercentOpenRequest.class,
      responseType = com.viam.component.gripper.v1.Gripper.SetPercentOpenResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.viam.component.gripper.v1.Gripper.SetPercentOpenRequest,
      com.viam.component.gripper.v1.Gripper.SetPercentOpenResponse> getSetPercentOpenMethod() {
    io.grpc.MethodDescriptor<com.viam.component.gripper.v1.Gripper.SetPercentOpenRequest, com.viam.component.gripper.v1.Gripper.SetPercentOpenResponse> getSetPercentOpenMethod;
    if ((getSetPercentOpenMethod = GripperServiceGrpc.getSetPercentOpenMethod) == null) {
      synchronized (GripperServiceGrpc.class) {
        if ((getSetPercentOpenMethod = GripperServiceGrpc.getSetPercentOpenMethod) == null) {
          GripperServiceGrpc.getSetPercentOpenMethod = getSetPercentOpenMethod =
              io.grpc.MethodDescriptor.<com.viam.component.gripper.v1.Gripper.SetPercentOpenRequest, com.viam.component.gripper.v1.Gripper.SetPercentOpenResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SetPercentOpen"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.component.gripper.v1.Gripper.SetPercentOpenRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.component.gripper.v1.Gripper.SetPercentOpenResponse.getDefaultInstance()))
              .build();
        }
      }
    }
    return getSetPercentOpenMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.viam.component.gripper.v1.Gripper.GetPercentOpenRequest,
      com.viam.component.gripper.v1.Gripper.GetPercentOpenResponse> getGetPercentOpenMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetPercentOpen",
      requestType = com.viam.component.gripper.v1.Gripper.GetPercentOpenRequest.class,
      responseType = com.viam.component.gripper.v1.Gripper.GetPercentOpenResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.viam.component.gripper.v1.Gripper.GetPercentOpenRequest,
      com.viam.component.gripper.v1.Gripper.GetPercentOpenResponse> getGetPercentOpenMethod() {
    io.grpc.MethodDescriptor<com.viam.component.gripper.v1.Gripper.GetPercentOpenRequest, com.viam.component.gripper.v1.Gripper.GetPercentOpenResponse> getGetPercentOpenMethod;
    if ((getGetPercentOpenMethod = GripperServiceGrpc.getGetPercentOpenMethod) == null) {
      synchronized (GripperServiceGrpc.class) {
        if ((getGetPercentOpenMethod = GripperServiceGrpc.getGetPercentOpenMethod) == null) {
          GripperServiceGrpc.getGetPercentOpenMethod = getGetPercentOpenMethod =
              io.grpc.MethodDescriptor.<com.viam.component.gripper.v1.Gripper.GetPercentOpenRequest, com.viam.component.gripper.v1.Gripper.GetPercentOpenResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetPercentOpen"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.component.gripper.v1.Gripper.GetPercentOpenRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.component.gripper.v1.Gripper.GetPercentOpenResponse.getDefaultInstance()))
              .build();
        }
      }
    }
    return getGetPercentOpenMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.viam.component.gripper.v1.Gripper.GetPropertiesRequest,
      com.viam.component.gripper.v1.Gripper.GetPropertiesResponse> getGetPropertiesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetProperties",
      requestType = com.viam.component.gripper.v1.Gripper.GetPropertiesRequest.class,
      responseType = com.viam.component.gripper.v1.Gripper.GetPropertiesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.viam.component.gripper.v1.Gripper.GetPropertiesRequest,
      com.viam.component.gripper.v1.Gripper.GetPropertiesResponse> getGetPropertiesMethod() {
    io.grpc.MethodDescriptor<com.viam.component.gripper.v1.Gripper.GetPropertiesRequest, com.viam.component.gripper.v1.Gripper.GetPropertiesResponse> getGetPropertiesMethod;
    if ((getGetPropertiesMethod = GripperServiceGrpc.getGetPropertiesMethod) == null) {
      synchronized (GripperServiceGrpc.class) {
        if ((getGetPropertiesMethod = GripperServiceGrpc.getGetPropertiesMethod) == null) {
          GripperServiceGrpc.getGetPropertiesMethod = getGetPropertiesMethod =
              io.grpc.MethodDescriptor.<com.viam.component.gripper.v1.Gripper.GetPropertiesRequest, com.viam.component.gripper.v1.Gripper.GetPropertiesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetProperties"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.component.gripper.v1.Gripper.GetPropertiesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.component.gripper.v1.Gripper.GetPropertiesResponse.getDefaultInstance()))
              .build();
        }
      }
    }
    return getGetPropertiesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.viam.common.v1.Common.DoCommandRequest,
      com.viam.common.v1.Common.DoCommandResponse> getDoCommandMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DoCommand",
      requestType = com.viam.common.v1.Common.DoCommandRequest.class,
      responseType = com.viam.common.v1.Common.DoCommandResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.viam.common.v1.Common.DoCommandRequest,
      com.viam.common.v1.Common.DoCommandResponse> getDoCommandMethod() {
    io.grpc.MethodDescriptor<com.viam.common.v1.Common.DoCommandRequest, com.viam.common.v1.Common.DoCommandResponse> getDoCommandMethod;
    if ((getDoCommandMethod = GripperServiceGrpc.getDoCommandMethod) == null) {
      synchronized (GripperServiceGrpc.class) {
        if ((getDoCommandMethod = GripperServiceGrpc.getDoCommandMethod) == null) {
          GripperServiceGrpc.getDoCommandMethod = getDoCommandMethod =
              io.grpc.MethodDescriptor.<com.viam.common.v1.Common.DoCommandRequest, com.viam.common.v1.Common.DoCommandResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DoCommand"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.common.v1.Common.DoCommandRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.common.v1.Common.DoCommandResponse.getDefaultInstance()))
              .build();
        }
      }
    }
    return getDoCommandMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.viam.common.v1.Common.GetStatusRequest,
      com.viam.common.v1.Common.GetStatusResponse> getGetStatusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetStatus",
      requestType = com.viam.common.v1.Common.GetStatusRequest.class,
      responseType = com.viam.common.v1.Common.GetStatusResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.viam.common.v1.Common.GetStatusRequest,
      com.viam.common.v1.Common.GetStatusResponse> getGetStatusMethod() {
    io.grpc.MethodDescriptor<com.viam.common.v1.Common.GetStatusRequest, com.viam.common.v1.Common.GetStatusResponse> getGetStatusMethod;
    if ((getGetStatusMethod = GripperServiceGrpc.getGetStatusMethod) == null) {
      synchronized (GripperServiceGrpc.class) {
        if ((getGetStatusMethod = GripperServiceGrpc.getGetStatusMethod) == null) {
          GripperServiceGrpc.getGetStatusMethod = getGetStatusMethod =
              io.grpc.MethodDescriptor.<com.viam.common.v1.Common.GetStatusRequest, com.viam.common.v1.Common.GetStatusResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.common.v1.Common.GetStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.common.v1.Common.GetStatusResponse.getDefaultInstance()))
              .build();
        }
      }
    }
    return getGetStatusMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.viam.common.v1.Common.GetGeometriesRequest,
      com.viam.common.v1.Common.GetGeometriesResponse> getGetGeometriesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetGeometries",
      requestType = com.viam.common.v1.Common.GetGeometriesRequest.class,
      responseType = com.viam.common.v1.Common.GetGeometriesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.viam.common.v1.Common.GetGeometriesRequest,
      com.viam.common.v1.Common.GetGeometriesResponse> getGetGeometriesMethod() {
    io.grpc.MethodDescriptor<com.viam.common.v1.Common.GetGeometriesRequest, com.viam.common.v1.Common.GetGeometriesResponse> getGetGeometriesMethod;
    if ((getGetGeometriesMethod = GripperServiceGrpc.getGetGeometriesMethod) == null) {
      synchronized (GripperServiceGrpc.class) {
        if ((getGetGeometriesMethod = GripperServiceGrpc.getGetGeometriesMethod) == null) {
          GripperServiceGrpc.getGetGeometriesMethod = getGetGeometriesMethod =
              io.grpc.MethodDescriptor.<com.viam.common.v1.Common.GetGeometriesRequest, com.viam.common.v1.Common.GetGeometriesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetGeometries"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.common.v1.Common.GetGeometriesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.common.v1.Common.GetGeometriesResponse.getDefaultInstance()))
              .build();
        }
      }
    }
    return getGetGeometriesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.viam.common.v1.Common.Get3DModelsRequest,
      com.viam.common.v1.Common.Get3DModelsResponse> getGet3DModelsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Get3DModels",
      requestType = com.viam.common.v1.Common.Get3DModelsRequest.class,
      responseType = com.viam.common.v1.Common.Get3DModelsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.viam.common.v1.Common.Get3DModelsRequest,
      com.viam.common.v1.Common.Get3DModelsResponse> getGet3DModelsMethod() {
    io.grpc.MethodDescriptor<com.viam.common.v1.Common.Get3DModelsRequest, com.viam.common.v1.Common.Get3DModelsResponse> getGet3DModelsMethod;
    if ((getGet3DModelsMethod = GripperServiceGrpc.getGet3DModelsMethod) == null) {
      synchronized (GripperServiceGrpc.class) {
        if ((getGet3DModelsMethod = GripperServiceGrpc.getGet3DModelsMethod) == null) {
          GripperServiceGrpc.getGet3DModelsMethod = getGet3DModelsMethod =
              io.grpc.MethodDescriptor.<com.viam.common.v1.Common.Get3DModelsRequest, com.viam.common.v1.Common.Get3DModelsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Get3DModels"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.common.v1.Common.Get3DModelsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.common.v1.Common.Get3DModelsResponse.getDefaultInstance()))
              .build();
        }
      }
    }
    return getGet3DModelsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.viam.common.v1.Common.GetKinematicsRequest,
      com.viam.common.v1.Common.GetKinematicsResponse> getGetKinematicsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetKinematics",
      requestType = com.viam.common.v1.Common.GetKinematicsRequest.class,
      responseType = com.viam.common.v1.Common.GetKinematicsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.viam.common.v1.Common.GetKinematicsRequest,
      com.viam.common.v1.Common.GetKinematicsResponse> getGetKinematicsMethod() {
    io.grpc.MethodDescriptor<com.viam.common.v1.Common.GetKinematicsRequest, com.viam.common.v1.Common.GetKinematicsResponse> getGetKinematicsMethod;
    if ((getGetKinematicsMethod = GripperServiceGrpc.getGetKinematicsMethod) == null) {
      synchronized (GripperServiceGrpc.class) {
        if ((getGetKinematicsMethod = GripperServiceGrpc.getGetKinematicsMethod) == null) {
          GripperServiceGrpc.getGetKinematicsMethod = getGetKinematicsMethod =
              io.grpc.MethodDescriptor.<com.viam.common.v1.Common.GetKinematicsRequest, com.viam.common.v1.Common.GetKinematicsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetKinematics"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.common.v1.Common.GetKinematicsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.common.v1.Common.GetKinematicsResponse.getDefaultInstance()))
              .build();
        }
      }
    }
    return getGetKinematicsMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static GripperServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<GripperServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<GripperServiceStub>() {
        @java.lang.Override
        public GripperServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new GripperServiceStub(channel, callOptions);
        }
      };
    return GripperServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports all types of calls on the service
   */
  public static GripperServiceBlockingV2Stub newBlockingV2Stub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<GripperServiceBlockingV2Stub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<GripperServiceBlockingV2Stub>() {
        @java.lang.Override
        public GripperServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new GripperServiceBlockingV2Stub(channel, callOptions);
        }
      };
    return GripperServiceBlockingV2Stub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static GripperServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<GripperServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<GripperServiceBlockingStub>() {
        @java.lang.Override
        public GripperServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new GripperServiceBlockingStub(channel, callOptions);
        }
      };
    return GripperServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static GripperServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<GripperServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<GripperServiceFutureStub>() {
        @java.lang.Override
        public GripperServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new GripperServiceFutureStub(channel, callOptions);
        }
      };
    return GripperServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * An GripperService services all grippers associated with a robot
   * </pre>
   */
  public interface AsyncService {

    /**
     * <pre>
     * Open opens a gripper of the underlying robot.
     * </pre>
     */
    default void open(com.viam.component.gripper.v1.Gripper.OpenRequest request,
        io.grpc.stub.StreamObserver<com.viam.component.gripper.v1.Gripper.OpenResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getOpenMethod(), responseObserver);
    }

    /**
     * <pre>
     * Grab requests a gripper of the underlying robot to grab.
     * </pre>
     */
    default void grab(com.viam.component.gripper.v1.Gripper.GrabRequest request,
        io.grpc.stub.StreamObserver<com.viam.component.gripper.v1.Gripper.GrabResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGrabMethod(), responseObserver);
    }

    /**
     * <pre>
     * Stop stops a robot's gripper
     * </pre>
     */
    default void stop(com.viam.component.gripper.v1.Gripper.StopRequest request,
        io.grpc.stub.StreamObserver<com.viam.component.gripper.v1.Gripper.StopResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getStopMethod(), responseObserver);
    }

    /**
     * <pre>
     * IsMoving reports if a component is in motion
     * </pre>
     */
    default void isMoving(com.viam.component.gripper.v1.Gripper.IsMovingRequest request,
        io.grpc.stub.StreamObserver<com.viam.component.gripper.v1.Gripper.IsMovingResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getIsMovingMethod(), responseObserver);
    }

    /**
     * <pre>
     * IsHoldingSomething returns whether the gripper is currently holding onto an object
     * </pre>
     */
    default void isHoldingSomething(com.viam.component.gripper.v1.Gripper.IsHoldingSomethingRequest request,
        io.grpc.stub.StreamObserver<com.viam.component.gripper.v1.Gripper.IsHoldingSomethingResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getIsHoldingSomethingMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetCurrentInputs returns the current input values of a gripper
     * </pre>
     */
    default void getCurrentInputs(com.viam.component.gripper.v1.Gripper.GetCurrentInputsRequest request,
        io.grpc.stub.StreamObserver<com.viam.component.gripper.v1.Gripper.GetCurrentInputsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetCurrentInputsMethod(), responseObserver);
    }

    /**
     * <pre>
     * GoToInputs moves the gripper to the given input values.
     * </pre>
     */
    default void goToInputs(com.viam.component.gripper.v1.Gripper.GoToInputsRequest request,
        io.grpc.stub.StreamObserver<com.viam.component.gripper.v1.Gripper.GoToInputsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGoToInputsMethod(), responseObserver);
    }

    /**
     * <pre>
     * SetPercentOpen moves the gripper to a normalized opening, where 0.0 is fully closed (where
     * Grab moves to) and 1.0 is fully open (where Open moves to). The gripper maps the value
     * linearly onto its range of motion and owns any inversion of its hardware scale.
     * A percent_open that is NaN or outside 0.0-1.0 returns InvalidArgument.
     * This call blocks until the move completes or is stopped, like Open and Grab. Stop cancels it.
     * If the gripper does not support percent open (GetProperties reports
     * percent_open_supported = false or is Unimplemented, or SetPercentOpen is Unimplemented),
     * the server falls back to Grab for a percent_open below 0.5 and Open for 0.5 and above.
     * </pre>
     */
    default void setPercentOpen(com.viam.component.gripper.v1.Gripper.SetPercentOpenRequest request,
        io.grpc.stub.StreamObserver<com.viam.component.gripper.v1.Gripper.SetPercentOpenResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSetPercentOpenMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetPercentOpen returns the measured opening of the gripper on the same 0.0 (closed) to
     * 1.0 (open) scale as SetPercentOpen. Returns Unimplemented if the gripper does not support
     * percent open; there is no fallback.
     * </pre>
     */
    default void getPercentOpen(com.viam.component.gripper.v1.Gripper.GetPercentOpenRequest request,
        io.grpc.stub.StreamObserver<com.viam.component.gripper.v1.Gripper.GetPercentOpenResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetPercentOpenMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetProperties returns the capabilities of the gripper.
     * A gripper that returns Unimplemented for GetProperties is treated as having
     * percent_open_supported = false.
     * </pre>
     */
    default void getProperties(com.viam.component.gripper.v1.Gripper.GetPropertiesRequest request,
        io.grpc.stub.StreamObserver<com.viam.component.gripper.v1.Gripper.GetPropertiesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetPropertiesMethod(), responseObserver);
    }

    /**
     * <pre>
     * DoCommand sends/receives arbitrary commands
     * </pre>
     */
    default void doCommand(com.viam.common.v1.Common.DoCommandRequest request,
        io.grpc.stub.StreamObserver<com.viam.common.v1.Common.DoCommandResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDoCommandMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetStatus returns the status of the resource
     * </pre>
     */
    default void getStatus(com.viam.common.v1.Common.GetStatusRequest request,
        io.grpc.stub.StreamObserver<com.viam.common.v1.Common.GetStatusResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetStatusMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetGeometries returns the geometries of the component in their current configuration
     * </pre>
     */
    default void getGeometries(com.viam.common.v1.Common.GetGeometriesRequest request,
        io.grpc.stub.StreamObserver<com.viam.common.v1.Common.GetGeometriesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetGeometriesMethod(), responseObserver);
    }

    /**
     * <pre>
     * Get3DModels returns the 3D models of the component
     * </pre>
     */
    default void get3DModels(com.viam.common.v1.Common.Get3DModelsRequest request,
        io.grpc.stub.StreamObserver<com.viam.common.v1.Common.Get3DModelsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGet3DModelsMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetKinematics returns the kinematics file for the component
     * </pre>
     */
    default void getKinematics(com.viam.common.v1.Common.GetKinematicsRequest request,
        io.grpc.stub.StreamObserver<com.viam.common.v1.Common.GetKinematicsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetKinematicsMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service GripperService.
   * <pre>
   * An GripperService services all grippers associated with a robot
   * </pre>
   */
  public static abstract class GripperServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return GripperServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service GripperService.
   * <pre>
   * An GripperService services all grippers associated with a robot
   * </pre>
   */
  public static final class GripperServiceStub
      extends io.grpc.stub.AbstractAsyncStub<GripperServiceStub> {
    private GripperServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected GripperServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new GripperServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * Open opens a gripper of the underlying robot.
     * </pre>
     */
    public void open(com.viam.component.gripper.v1.Gripper.OpenRequest request,
        io.grpc.stub.StreamObserver<com.viam.component.gripper.v1.Gripper.OpenResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getOpenMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Grab requests a gripper of the underlying robot to grab.
     * </pre>
     */
    public void grab(com.viam.component.gripper.v1.Gripper.GrabRequest request,
        io.grpc.stub.StreamObserver<com.viam.component.gripper.v1.Gripper.GrabResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGrabMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Stop stops a robot's gripper
     * </pre>
     */
    public void stop(com.viam.component.gripper.v1.Gripper.StopRequest request,
        io.grpc.stub.StreamObserver<com.viam.component.gripper.v1.Gripper.StopResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getStopMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * IsMoving reports if a component is in motion
     * </pre>
     */
    public void isMoving(com.viam.component.gripper.v1.Gripper.IsMovingRequest request,
        io.grpc.stub.StreamObserver<com.viam.component.gripper.v1.Gripper.IsMovingResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getIsMovingMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * IsHoldingSomething returns whether the gripper is currently holding onto an object
     * </pre>
     */
    public void isHoldingSomething(com.viam.component.gripper.v1.Gripper.IsHoldingSomethingRequest request,
        io.grpc.stub.StreamObserver<com.viam.component.gripper.v1.Gripper.IsHoldingSomethingResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getIsHoldingSomethingMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetCurrentInputs returns the current input values of a gripper
     * </pre>
     */
    public void getCurrentInputs(com.viam.component.gripper.v1.Gripper.GetCurrentInputsRequest request,
        io.grpc.stub.StreamObserver<com.viam.component.gripper.v1.Gripper.GetCurrentInputsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetCurrentInputsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GoToInputs moves the gripper to the given input values.
     * </pre>
     */
    public void goToInputs(com.viam.component.gripper.v1.Gripper.GoToInputsRequest request,
        io.grpc.stub.StreamObserver<com.viam.component.gripper.v1.Gripper.GoToInputsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGoToInputsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SetPercentOpen moves the gripper to a normalized opening, where 0.0 is fully closed (where
     * Grab moves to) and 1.0 is fully open (where Open moves to). The gripper maps the value
     * linearly onto its range of motion and owns any inversion of its hardware scale.
     * A percent_open that is NaN or outside 0.0-1.0 returns InvalidArgument.
     * This call blocks until the move completes or is stopped, like Open and Grab. Stop cancels it.
     * If the gripper does not support percent open (GetProperties reports
     * percent_open_supported = false or is Unimplemented, or SetPercentOpen is Unimplemented),
     * the server falls back to Grab for a percent_open below 0.5 and Open for 0.5 and above.
     * </pre>
     */
    public void setPercentOpen(com.viam.component.gripper.v1.Gripper.SetPercentOpenRequest request,
        io.grpc.stub.StreamObserver<com.viam.component.gripper.v1.Gripper.SetPercentOpenResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSetPercentOpenMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetPercentOpen returns the measured opening of the gripper on the same 0.0 (closed) to
     * 1.0 (open) scale as SetPercentOpen. Returns Unimplemented if the gripper does not support
     * percent open; there is no fallback.
     * </pre>
     */
    public void getPercentOpen(com.viam.component.gripper.v1.Gripper.GetPercentOpenRequest request,
        io.grpc.stub.StreamObserver<com.viam.component.gripper.v1.Gripper.GetPercentOpenResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetPercentOpenMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetProperties returns the capabilities of the gripper.
     * A gripper that returns Unimplemented for GetProperties is treated as having
     * percent_open_supported = false.
     * </pre>
     */
    public void getProperties(com.viam.component.gripper.v1.Gripper.GetPropertiesRequest request,
        io.grpc.stub.StreamObserver<com.viam.component.gripper.v1.Gripper.GetPropertiesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetPropertiesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * DoCommand sends/receives arbitrary commands
     * </pre>
     */
    public void doCommand(com.viam.common.v1.Common.DoCommandRequest request,
        io.grpc.stub.StreamObserver<com.viam.common.v1.Common.DoCommandResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDoCommandMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetStatus returns the status of the resource
     * </pre>
     */
    public void getStatus(com.viam.common.v1.Common.GetStatusRequest request,
        io.grpc.stub.StreamObserver<com.viam.common.v1.Common.GetStatusResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetStatusMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetGeometries returns the geometries of the component in their current configuration
     * </pre>
     */
    public void getGeometries(com.viam.common.v1.Common.GetGeometriesRequest request,
        io.grpc.stub.StreamObserver<com.viam.common.v1.Common.GetGeometriesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetGeometriesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Get3DModels returns the 3D models of the component
     * </pre>
     */
    public void get3DModels(com.viam.common.v1.Common.Get3DModelsRequest request,
        io.grpc.stub.StreamObserver<com.viam.common.v1.Common.Get3DModelsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGet3DModelsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetKinematics returns the kinematics file for the component
     * </pre>
     */
    public void getKinematics(com.viam.common.v1.Common.GetKinematicsRequest request,
        io.grpc.stub.StreamObserver<com.viam.common.v1.Common.GetKinematicsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetKinematicsMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service GripperService.
   * <pre>
   * An GripperService services all grippers associated with a robot
   * </pre>
   */
  public static final class GripperServiceBlockingV2Stub
      extends io.grpc.stub.AbstractBlockingStub<GripperServiceBlockingV2Stub> {
    private GripperServiceBlockingV2Stub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected GripperServiceBlockingV2Stub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new GripperServiceBlockingV2Stub(channel, callOptions);
    }

    /**
     * <pre>
     * Open opens a gripper of the underlying robot.
     * </pre>
     */
    public com.viam.component.gripper.v1.Gripper.OpenResponse open(com.viam.component.gripper.v1.Gripper.OpenRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getOpenMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Grab requests a gripper of the underlying robot to grab.
     * </pre>
     */
    public com.viam.component.gripper.v1.Gripper.GrabResponse grab(com.viam.component.gripper.v1.Gripper.GrabRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGrabMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Stop stops a robot's gripper
     * </pre>
     */
    public com.viam.component.gripper.v1.Gripper.StopResponse stop(com.viam.component.gripper.v1.Gripper.StopRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getStopMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * IsMoving reports if a component is in motion
     * </pre>
     */
    public com.viam.component.gripper.v1.Gripper.IsMovingResponse isMoving(com.viam.component.gripper.v1.Gripper.IsMovingRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getIsMovingMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * IsHoldingSomething returns whether the gripper is currently holding onto an object
     * </pre>
     */
    public com.viam.component.gripper.v1.Gripper.IsHoldingSomethingResponse isHoldingSomething(com.viam.component.gripper.v1.Gripper.IsHoldingSomethingRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getIsHoldingSomethingMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetCurrentInputs returns the current input values of a gripper
     * </pre>
     */
    public com.viam.component.gripper.v1.Gripper.GetCurrentInputsResponse getCurrentInputs(com.viam.component.gripper.v1.Gripper.GetCurrentInputsRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetCurrentInputsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GoToInputs moves the gripper to the given input values.
     * </pre>
     */
    public com.viam.component.gripper.v1.Gripper.GoToInputsResponse goToInputs(com.viam.component.gripper.v1.Gripper.GoToInputsRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGoToInputsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SetPercentOpen moves the gripper to a normalized opening, where 0.0 is fully closed (where
     * Grab moves to) and 1.0 is fully open (where Open moves to). The gripper maps the value
     * linearly onto its range of motion and owns any inversion of its hardware scale.
     * A percent_open that is NaN or outside 0.0-1.0 returns InvalidArgument.
     * This call blocks until the move completes or is stopped, like Open and Grab. Stop cancels it.
     * If the gripper does not support percent open (GetProperties reports
     * percent_open_supported = false or is Unimplemented, or SetPercentOpen is Unimplemented),
     * the server falls back to Grab for a percent_open below 0.5 and Open for 0.5 and above.
     * </pre>
     */
    public com.viam.component.gripper.v1.Gripper.SetPercentOpenResponse setPercentOpen(com.viam.component.gripper.v1.Gripper.SetPercentOpenRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getSetPercentOpenMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetPercentOpen returns the measured opening of the gripper on the same 0.0 (closed) to
     * 1.0 (open) scale as SetPercentOpen. Returns Unimplemented if the gripper does not support
     * percent open; there is no fallback.
     * </pre>
     */
    public com.viam.component.gripper.v1.Gripper.GetPercentOpenResponse getPercentOpen(com.viam.component.gripper.v1.Gripper.GetPercentOpenRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetPercentOpenMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetProperties returns the capabilities of the gripper.
     * A gripper that returns Unimplemented for GetProperties is treated as having
     * percent_open_supported = false.
     * </pre>
     */
    public com.viam.component.gripper.v1.Gripper.GetPropertiesResponse getProperties(com.viam.component.gripper.v1.Gripper.GetPropertiesRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetPropertiesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * DoCommand sends/receives arbitrary commands
     * </pre>
     */
    public com.viam.common.v1.Common.DoCommandResponse doCommand(com.viam.common.v1.Common.DoCommandRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getDoCommandMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetStatus returns the status of the resource
     * </pre>
     */
    public com.viam.common.v1.Common.GetStatusResponse getStatus(com.viam.common.v1.Common.GetStatusRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetStatusMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetGeometries returns the geometries of the component in their current configuration
     * </pre>
     */
    public com.viam.common.v1.Common.GetGeometriesResponse getGeometries(com.viam.common.v1.Common.GetGeometriesRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetGeometriesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Get3DModels returns the 3D models of the component
     * </pre>
     */
    public com.viam.common.v1.Common.Get3DModelsResponse get3DModels(com.viam.common.v1.Common.Get3DModelsRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGet3DModelsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetKinematics returns the kinematics file for the component
     * </pre>
     */
    public com.viam.common.v1.Common.GetKinematicsResponse getKinematics(com.viam.common.v1.Common.GetKinematicsRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetKinematicsMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do limited synchronous rpc calls to service GripperService.
   * <pre>
   * An GripperService services all grippers associated with a robot
   * </pre>
   */
  public static final class GripperServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<GripperServiceBlockingStub> {
    private GripperServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected GripperServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new GripperServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * Open opens a gripper of the underlying robot.
     * </pre>
     */
    public com.viam.component.gripper.v1.Gripper.OpenResponse open(com.viam.component.gripper.v1.Gripper.OpenRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getOpenMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Grab requests a gripper of the underlying robot to grab.
     * </pre>
     */
    public com.viam.component.gripper.v1.Gripper.GrabResponse grab(com.viam.component.gripper.v1.Gripper.GrabRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGrabMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Stop stops a robot's gripper
     * </pre>
     */
    public com.viam.component.gripper.v1.Gripper.StopResponse stop(com.viam.component.gripper.v1.Gripper.StopRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getStopMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * IsMoving reports if a component is in motion
     * </pre>
     */
    public com.viam.component.gripper.v1.Gripper.IsMovingResponse isMoving(com.viam.component.gripper.v1.Gripper.IsMovingRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getIsMovingMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * IsHoldingSomething returns whether the gripper is currently holding onto an object
     * </pre>
     */
    public com.viam.component.gripper.v1.Gripper.IsHoldingSomethingResponse isHoldingSomething(com.viam.component.gripper.v1.Gripper.IsHoldingSomethingRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getIsHoldingSomethingMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetCurrentInputs returns the current input values of a gripper
     * </pre>
     */
    public com.viam.component.gripper.v1.Gripper.GetCurrentInputsResponse getCurrentInputs(com.viam.component.gripper.v1.Gripper.GetCurrentInputsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetCurrentInputsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GoToInputs moves the gripper to the given input values.
     * </pre>
     */
    public com.viam.component.gripper.v1.Gripper.GoToInputsResponse goToInputs(com.viam.component.gripper.v1.Gripper.GoToInputsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGoToInputsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SetPercentOpen moves the gripper to a normalized opening, where 0.0 is fully closed (where
     * Grab moves to) and 1.0 is fully open (where Open moves to). The gripper maps the value
     * linearly onto its range of motion and owns any inversion of its hardware scale.
     * A percent_open that is NaN or outside 0.0-1.0 returns InvalidArgument.
     * This call blocks until the move completes or is stopped, like Open and Grab. Stop cancels it.
     * If the gripper does not support percent open (GetProperties reports
     * percent_open_supported = false or is Unimplemented, or SetPercentOpen is Unimplemented),
     * the server falls back to Grab for a percent_open below 0.5 and Open for 0.5 and above.
     * </pre>
     */
    public com.viam.component.gripper.v1.Gripper.SetPercentOpenResponse setPercentOpen(com.viam.component.gripper.v1.Gripper.SetPercentOpenRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSetPercentOpenMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetPercentOpen returns the measured opening of the gripper on the same 0.0 (closed) to
     * 1.0 (open) scale as SetPercentOpen. Returns Unimplemented if the gripper does not support
     * percent open; there is no fallback.
     * </pre>
     */
    public com.viam.component.gripper.v1.Gripper.GetPercentOpenResponse getPercentOpen(com.viam.component.gripper.v1.Gripper.GetPercentOpenRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetPercentOpenMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetProperties returns the capabilities of the gripper.
     * A gripper that returns Unimplemented for GetProperties is treated as having
     * percent_open_supported = false.
     * </pre>
     */
    public com.viam.component.gripper.v1.Gripper.GetPropertiesResponse getProperties(com.viam.component.gripper.v1.Gripper.GetPropertiesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetPropertiesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * DoCommand sends/receives arbitrary commands
     * </pre>
     */
    public com.viam.common.v1.Common.DoCommandResponse doCommand(com.viam.common.v1.Common.DoCommandRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDoCommandMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetStatus returns the status of the resource
     * </pre>
     */
    public com.viam.common.v1.Common.GetStatusResponse getStatus(com.viam.common.v1.Common.GetStatusRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetStatusMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetGeometries returns the geometries of the component in their current configuration
     * </pre>
     */
    public com.viam.common.v1.Common.GetGeometriesResponse getGeometries(com.viam.common.v1.Common.GetGeometriesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetGeometriesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Get3DModels returns the 3D models of the component
     * </pre>
     */
    public com.viam.common.v1.Common.Get3DModelsResponse get3DModels(com.viam.common.v1.Common.Get3DModelsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGet3DModelsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetKinematics returns the kinematics file for the component
     * </pre>
     */
    public com.viam.common.v1.Common.GetKinematicsResponse getKinematics(com.viam.common.v1.Common.GetKinematicsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetKinematicsMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service GripperService.
   * <pre>
   * An GripperService services all grippers associated with a robot
   * </pre>
   */
  public static final class GripperServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<GripperServiceFutureStub> {
    private GripperServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected GripperServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new GripperServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * Open opens a gripper of the underlying robot.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.viam.component.gripper.v1.Gripper.OpenResponse> open(
        com.viam.component.gripper.v1.Gripper.OpenRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getOpenMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Grab requests a gripper of the underlying robot to grab.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.viam.component.gripper.v1.Gripper.GrabResponse> grab(
        com.viam.component.gripper.v1.Gripper.GrabRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGrabMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Stop stops a robot's gripper
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.viam.component.gripper.v1.Gripper.StopResponse> stop(
        com.viam.component.gripper.v1.Gripper.StopRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getStopMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * IsMoving reports if a component is in motion
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.viam.component.gripper.v1.Gripper.IsMovingResponse> isMoving(
        com.viam.component.gripper.v1.Gripper.IsMovingRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getIsMovingMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * IsHoldingSomething returns whether the gripper is currently holding onto an object
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.viam.component.gripper.v1.Gripper.IsHoldingSomethingResponse> isHoldingSomething(
        com.viam.component.gripper.v1.Gripper.IsHoldingSomethingRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getIsHoldingSomethingMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetCurrentInputs returns the current input values of a gripper
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.viam.component.gripper.v1.Gripper.GetCurrentInputsResponse> getCurrentInputs(
        com.viam.component.gripper.v1.Gripper.GetCurrentInputsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetCurrentInputsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GoToInputs moves the gripper to the given input values.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.viam.component.gripper.v1.Gripper.GoToInputsResponse> goToInputs(
        com.viam.component.gripper.v1.Gripper.GoToInputsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGoToInputsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * SetPercentOpen moves the gripper to a normalized opening, where 0.0 is fully closed (where
     * Grab moves to) and 1.0 is fully open (where Open moves to). The gripper maps the value
     * linearly onto its range of motion and owns any inversion of its hardware scale.
     * A percent_open that is NaN or outside 0.0-1.0 returns InvalidArgument.
     * This call blocks until the move completes or is stopped, like Open and Grab. Stop cancels it.
     * If the gripper does not support percent open (GetProperties reports
     * percent_open_supported = false or is Unimplemented, or SetPercentOpen is Unimplemented),
     * the server falls back to Grab for a percent_open below 0.5 and Open for 0.5 and above.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.viam.component.gripper.v1.Gripper.SetPercentOpenResponse> setPercentOpen(
        com.viam.component.gripper.v1.Gripper.SetPercentOpenRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSetPercentOpenMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetPercentOpen returns the measured opening of the gripper on the same 0.0 (closed) to
     * 1.0 (open) scale as SetPercentOpen. Returns Unimplemented if the gripper does not support
     * percent open; there is no fallback.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.viam.component.gripper.v1.Gripper.GetPercentOpenResponse> getPercentOpen(
        com.viam.component.gripper.v1.Gripper.GetPercentOpenRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetPercentOpenMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetProperties returns the capabilities of the gripper.
     * A gripper that returns Unimplemented for GetProperties is treated as having
     * percent_open_supported = false.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.viam.component.gripper.v1.Gripper.GetPropertiesResponse> getProperties(
        com.viam.component.gripper.v1.Gripper.GetPropertiesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetPropertiesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * DoCommand sends/receives arbitrary commands
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.viam.common.v1.Common.DoCommandResponse> doCommand(
        com.viam.common.v1.Common.DoCommandRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDoCommandMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetStatus returns the status of the resource
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.viam.common.v1.Common.GetStatusResponse> getStatus(
        com.viam.common.v1.Common.GetStatusRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetStatusMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetGeometries returns the geometries of the component in their current configuration
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.viam.common.v1.Common.GetGeometriesResponse> getGeometries(
        com.viam.common.v1.Common.GetGeometriesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetGeometriesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Get3DModels returns the 3D models of the component
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.viam.common.v1.Common.Get3DModelsResponse> get3DModels(
        com.viam.common.v1.Common.Get3DModelsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGet3DModelsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetKinematics returns the kinematics file for the component
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.viam.common.v1.Common.GetKinematicsResponse> getKinematics(
        com.viam.common.v1.Common.GetKinematicsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetKinematicsMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_OPEN = 0;
  private static final int METHODID_GRAB = 1;
  private static final int METHODID_STOP = 2;
  private static final int METHODID_IS_MOVING = 3;
  private static final int METHODID_IS_HOLDING_SOMETHING = 4;
  private static final int METHODID_GET_CURRENT_INPUTS = 5;
  private static final int METHODID_GO_TO_INPUTS = 6;
  private static final int METHODID_SET_PERCENT_OPEN = 7;
  private static final int METHODID_GET_PERCENT_OPEN = 8;
  private static final int METHODID_GET_PROPERTIES = 9;
  private static final int METHODID_DO_COMMAND = 10;
  private static final int METHODID_GET_STATUS = 11;
  private static final int METHODID_GET_GEOMETRIES = 12;
  private static final int METHODID_GET3DMODELS = 13;
  private static final int METHODID_GET_KINEMATICS = 14;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final AsyncService serviceImpl;
    private final int methodId;

    MethodHandlers(AsyncService serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_OPEN:
          serviceImpl.open((com.viam.component.gripper.v1.Gripper.OpenRequest) request,
              (io.grpc.stub.StreamObserver<com.viam.component.gripper.v1.Gripper.OpenResponse>) responseObserver);
          break;
        case METHODID_GRAB:
          serviceImpl.grab((com.viam.component.gripper.v1.Gripper.GrabRequest) request,
              (io.grpc.stub.StreamObserver<com.viam.component.gripper.v1.Gripper.GrabResponse>) responseObserver);
          break;
        case METHODID_STOP:
          serviceImpl.stop((com.viam.component.gripper.v1.Gripper.StopRequest) request,
              (io.grpc.stub.StreamObserver<com.viam.component.gripper.v1.Gripper.StopResponse>) responseObserver);
          break;
        case METHODID_IS_MOVING:
          serviceImpl.isMoving((com.viam.component.gripper.v1.Gripper.IsMovingRequest) request,
              (io.grpc.stub.StreamObserver<com.viam.component.gripper.v1.Gripper.IsMovingResponse>) responseObserver);
          break;
        case METHODID_IS_HOLDING_SOMETHING:
          serviceImpl.isHoldingSomething((com.viam.component.gripper.v1.Gripper.IsHoldingSomethingRequest) request,
              (io.grpc.stub.StreamObserver<com.viam.component.gripper.v1.Gripper.IsHoldingSomethingResponse>) responseObserver);
          break;
        case METHODID_GET_CURRENT_INPUTS:
          serviceImpl.getCurrentInputs((com.viam.component.gripper.v1.Gripper.GetCurrentInputsRequest) request,
              (io.grpc.stub.StreamObserver<com.viam.component.gripper.v1.Gripper.GetCurrentInputsResponse>) responseObserver);
          break;
        case METHODID_GO_TO_INPUTS:
          serviceImpl.goToInputs((com.viam.component.gripper.v1.Gripper.GoToInputsRequest) request,
              (io.grpc.stub.StreamObserver<com.viam.component.gripper.v1.Gripper.GoToInputsResponse>) responseObserver);
          break;
        case METHODID_SET_PERCENT_OPEN:
          serviceImpl.setPercentOpen((com.viam.component.gripper.v1.Gripper.SetPercentOpenRequest) request,
              (io.grpc.stub.StreamObserver<com.viam.component.gripper.v1.Gripper.SetPercentOpenResponse>) responseObserver);
          break;
        case METHODID_GET_PERCENT_OPEN:
          serviceImpl.getPercentOpen((com.viam.component.gripper.v1.Gripper.GetPercentOpenRequest) request,
              (io.grpc.stub.StreamObserver<com.viam.component.gripper.v1.Gripper.GetPercentOpenResponse>) responseObserver);
          break;
        case METHODID_GET_PROPERTIES:
          serviceImpl.getProperties((com.viam.component.gripper.v1.Gripper.GetPropertiesRequest) request,
              (io.grpc.stub.StreamObserver<com.viam.component.gripper.v1.Gripper.GetPropertiesResponse>) responseObserver);
          break;
        case METHODID_DO_COMMAND:
          serviceImpl.doCommand((com.viam.common.v1.Common.DoCommandRequest) request,
              (io.grpc.stub.StreamObserver<com.viam.common.v1.Common.DoCommandResponse>) responseObserver);
          break;
        case METHODID_GET_STATUS:
          serviceImpl.getStatus((com.viam.common.v1.Common.GetStatusRequest) request,
              (io.grpc.stub.StreamObserver<com.viam.common.v1.Common.GetStatusResponse>) responseObserver);
          break;
        case METHODID_GET_GEOMETRIES:
          serviceImpl.getGeometries((com.viam.common.v1.Common.GetGeometriesRequest) request,
              (io.grpc.stub.StreamObserver<com.viam.common.v1.Common.GetGeometriesResponse>) responseObserver);
          break;
        case METHODID_GET3DMODELS:
          serviceImpl.get3DModels((com.viam.common.v1.Common.Get3DModelsRequest) request,
              (io.grpc.stub.StreamObserver<com.viam.common.v1.Common.Get3DModelsResponse>) responseObserver);
          break;
        case METHODID_GET_KINEMATICS:
          serviceImpl.getKinematics((com.viam.common.v1.Common.GetKinematicsRequest) request,
              (io.grpc.stub.StreamObserver<com.viam.common.v1.Common.GetKinematicsResponse>) responseObserver);
          break;
        default:
          throw new AssertionError();
      }
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public io.grpc.stub.StreamObserver<Req> invoke(
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        default:
          throw new AssertionError();
      }
    }
  }

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        .addMethod(
          getOpenMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.viam.component.gripper.v1.Gripper.OpenRequest,
              com.viam.component.gripper.v1.Gripper.OpenResponse>(
                service, METHODID_OPEN)))
        .addMethod(
          getGrabMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.viam.component.gripper.v1.Gripper.GrabRequest,
              com.viam.component.gripper.v1.Gripper.GrabResponse>(
                service, METHODID_GRAB)))
        .addMethod(
          getStopMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.viam.component.gripper.v1.Gripper.StopRequest,
              com.viam.component.gripper.v1.Gripper.StopResponse>(
                service, METHODID_STOP)))
        .addMethod(
          getIsMovingMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.viam.component.gripper.v1.Gripper.IsMovingRequest,
              com.viam.component.gripper.v1.Gripper.IsMovingResponse>(
                service, METHODID_IS_MOVING)))
        .addMethod(
          getIsHoldingSomethingMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.viam.component.gripper.v1.Gripper.IsHoldingSomethingRequest,
              com.viam.component.gripper.v1.Gripper.IsHoldingSomethingResponse>(
                service, METHODID_IS_HOLDING_SOMETHING)))
        .addMethod(
          getGetCurrentInputsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.viam.component.gripper.v1.Gripper.GetCurrentInputsRequest,
              com.viam.component.gripper.v1.Gripper.GetCurrentInputsResponse>(
                service, METHODID_GET_CURRENT_INPUTS)))
        .addMethod(
          getGoToInputsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.viam.component.gripper.v1.Gripper.GoToInputsRequest,
              com.viam.component.gripper.v1.Gripper.GoToInputsResponse>(
                service, METHODID_GO_TO_INPUTS)))
        .addMethod(
          getSetPercentOpenMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.viam.component.gripper.v1.Gripper.SetPercentOpenRequest,
              com.viam.component.gripper.v1.Gripper.SetPercentOpenResponse>(
                service, METHODID_SET_PERCENT_OPEN)))
        .addMethod(
          getGetPercentOpenMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.viam.component.gripper.v1.Gripper.GetPercentOpenRequest,
              com.viam.component.gripper.v1.Gripper.GetPercentOpenResponse>(
                service, METHODID_GET_PERCENT_OPEN)))
        .addMethod(
          getGetPropertiesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.viam.component.gripper.v1.Gripper.GetPropertiesRequest,
              com.viam.component.gripper.v1.Gripper.GetPropertiesResponse>(
                service, METHODID_GET_PROPERTIES)))
        .addMethod(
          getDoCommandMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.viam.common.v1.Common.DoCommandRequest,
              com.viam.common.v1.Common.DoCommandResponse>(
                service, METHODID_DO_COMMAND)))
        .addMethod(
          getGetStatusMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.viam.common.v1.Common.GetStatusRequest,
              com.viam.common.v1.Common.GetStatusResponse>(
                service, METHODID_GET_STATUS)))
        .addMethod(
          getGetGeometriesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.viam.common.v1.Common.GetGeometriesRequest,
              com.viam.common.v1.Common.GetGeometriesResponse>(
                service, METHODID_GET_GEOMETRIES)))
        .addMethod(
          getGet3DModelsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.viam.common.v1.Common.Get3DModelsRequest,
              com.viam.common.v1.Common.Get3DModelsResponse>(
                service, METHODID_GET3DMODELS)))
        .addMethod(
          getGetKinematicsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.viam.common.v1.Common.GetKinematicsRequest,
              com.viam.common.v1.Common.GetKinematicsResponse>(
                service, METHODID_GET_KINEMATICS)))
        .build();
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (GripperServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .addMethod(getOpenMethod())
              .addMethod(getGrabMethod())
              .addMethod(getStopMethod())
              .addMethod(getIsMovingMethod())
              .addMethod(getIsHoldingSomethingMethod())
              .addMethod(getGetCurrentInputsMethod())
              .addMethod(getGoToInputsMethod())
              .addMethod(getSetPercentOpenMethod())
              .addMethod(getGetPercentOpenMethod())
              .addMethod(getGetPropertiesMethod())
              .addMethod(getDoCommandMethod())
              .addMethod(getGetStatusMethod())
              .addMethod(getGetGeometriesMethod())
              .addMethod(getGet3DModelsMethod())
              .addMethod(getGetKinematicsMethod())
              .build();
        }
      }
    }
    return result;
  }
}
