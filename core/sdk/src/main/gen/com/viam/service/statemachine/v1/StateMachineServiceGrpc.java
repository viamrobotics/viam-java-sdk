package com.viam.service.statemachine.v1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * A StateMachineService runs a configured graph of states. Each state may run
 * one task; when that task returns an outcome, or an event arrives, the
 * machine looks up the transition and enters the next state. States nest: a
 * mode is a state that contains a sub-machine. The machine exposes where it
 * is, accepts events, and shows its history.
 * </pre>
 */
@io.grpc.stub.annotations.GrpcGenerated
public final class StateMachineServiceGrpc {

  private StateMachineServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "viam.service.statemachine.v1.StateMachineService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.viam.service.statemachine.v1.StateMachine.GetStateRequest,
      com.viam.service.statemachine.v1.StateMachine.GetStateResponse> getGetStateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetState",
      requestType = com.viam.service.statemachine.v1.StateMachine.GetStateRequest.class,
      responseType = com.viam.service.statemachine.v1.StateMachine.GetStateResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.viam.service.statemachine.v1.StateMachine.GetStateRequest,
      com.viam.service.statemachine.v1.StateMachine.GetStateResponse> getGetStateMethod() {
    io.grpc.MethodDescriptor<com.viam.service.statemachine.v1.StateMachine.GetStateRequest, com.viam.service.statemachine.v1.StateMachine.GetStateResponse> getGetStateMethod;
    if ((getGetStateMethod = StateMachineServiceGrpc.getGetStateMethod) == null) {
      synchronized (StateMachineServiceGrpc.class) {
        if ((getGetStateMethod = StateMachineServiceGrpc.getGetStateMethod) == null) {
          StateMachineServiceGrpc.getGetStateMethod = getGetStateMethod =
              io.grpc.MethodDescriptor.<com.viam.service.statemachine.v1.StateMachine.GetStateRequest, com.viam.service.statemachine.v1.StateMachine.GetStateResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetState"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.service.statemachine.v1.StateMachine.GetStateRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.service.statemachine.v1.StateMachine.GetStateResponse.getDefaultInstance()))
              .build();
        }
      }
    }
    return getGetStateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.viam.service.statemachine.v1.StateMachine.SendEventRequest,
      com.viam.service.statemachine.v1.StateMachine.SendEventResponse> getSendEventMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SendEvent",
      requestType = com.viam.service.statemachine.v1.StateMachine.SendEventRequest.class,
      responseType = com.viam.service.statemachine.v1.StateMachine.SendEventResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.viam.service.statemachine.v1.StateMachine.SendEventRequest,
      com.viam.service.statemachine.v1.StateMachine.SendEventResponse> getSendEventMethod() {
    io.grpc.MethodDescriptor<com.viam.service.statemachine.v1.StateMachine.SendEventRequest, com.viam.service.statemachine.v1.StateMachine.SendEventResponse> getSendEventMethod;
    if ((getSendEventMethod = StateMachineServiceGrpc.getSendEventMethod) == null) {
      synchronized (StateMachineServiceGrpc.class) {
        if ((getSendEventMethod = StateMachineServiceGrpc.getSendEventMethod) == null) {
          StateMachineServiceGrpc.getSendEventMethod = getSendEventMethod =
              io.grpc.MethodDescriptor.<com.viam.service.statemachine.v1.StateMachine.SendEventRequest, com.viam.service.statemachine.v1.StateMachine.SendEventResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SendEvent"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.service.statemachine.v1.StateMachine.SendEventRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.service.statemachine.v1.StateMachine.SendEventResponse.getDefaultInstance()))
              .build();
        }
      }
    }
    return getSendEventMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.viam.service.statemachine.v1.StateMachine.GetHistoryRequest,
      com.viam.service.statemachine.v1.StateMachine.GetHistoryResponse> getGetHistoryMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetHistory",
      requestType = com.viam.service.statemachine.v1.StateMachine.GetHistoryRequest.class,
      responseType = com.viam.service.statemachine.v1.StateMachine.GetHistoryResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.viam.service.statemachine.v1.StateMachine.GetHistoryRequest,
      com.viam.service.statemachine.v1.StateMachine.GetHistoryResponse> getGetHistoryMethod() {
    io.grpc.MethodDescriptor<com.viam.service.statemachine.v1.StateMachine.GetHistoryRequest, com.viam.service.statemachine.v1.StateMachine.GetHistoryResponse> getGetHistoryMethod;
    if ((getGetHistoryMethod = StateMachineServiceGrpc.getGetHistoryMethod) == null) {
      synchronized (StateMachineServiceGrpc.class) {
        if ((getGetHistoryMethod = StateMachineServiceGrpc.getGetHistoryMethod) == null) {
          StateMachineServiceGrpc.getGetHistoryMethod = getGetHistoryMethod =
              io.grpc.MethodDescriptor.<com.viam.service.statemachine.v1.StateMachine.GetHistoryRequest, com.viam.service.statemachine.v1.StateMachine.GetHistoryResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetHistory"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.service.statemachine.v1.StateMachine.GetHistoryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.service.statemachine.v1.StateMachine.GetHistoryResponse.getDefaultInstance()))
              .build();
        }
      }
    }
    return getGetHistoryMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.viam.service.statemachine.v1.StateMachine.GetDefinitionRequest,
      com.viam.service.statemachine.v1.StateMachine.GetDefinitionResponse> getGetDefinitionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetDefinition",
      requestType = com.viam.service.statemachine.v1.StateMachine.GetDefinitionRequest.class,
      responseType = com.viam.service.statemachine.v1.StateMachine.GetDefinitionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.viam.service.statemachine.v1.StateMachine.GetDefinitionRequest,
      com.viam.service.statemachine.v1.StateMachine.GetDefinitionResponse> getGetDefinitionMethod() {
    io.grpc.MethodDescriptor<com.viam.service.statemachine.v1.StateMachine.GetDefinitionRequest, com.viam.service.statemachine.v1.StateMachine.GetDefinitionResponse> getGetDefinitionMethod;
    if ((getGetDefinitionMethod = StateMachineServiceGrpc.getGetDefinitionMethod) == null) {
      synchronized (StateMachineServiceGrpc.class) {
        if ((getGetDefinitionMethod = StateMachineServiceGrpc.getGetDefinitionMethod) == null) {
          StateMachineServiceGrpc.getGetDefinitionMethod = getGetDefinitionMethod =
              io.grpc.MethodDescriptor.<com.viam.service.statemachine.v1.StateMachine.GetDefinitionRequest, com.viam.service.statemachine.v1.StateMachine.GetDefinitionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetDefinition"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.service.statemachine.v1.StateMachine.GetDefinitionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.service.statemachine.v1.StateMachine.GetDefinitionResponse.getDefaultInstance()))
              .build();
        }
      }
    }
    return getGetDefinitionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.viam.service.statemachine.v1.StateMachine.StopRequest,
      com.viam.service.statemachine.v1.StateMachine.StopResponse> getStopMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Stop",
      requestType = com.viam.service.statemachine.v1.StateMachine.StopRequest.class,
      responseType = com.viam.service.statemachine.v1.StateMachine.StopResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.viam.service.statemachine.v1.StateMachine.StopRequest,
      com.viam.service.statemachine.v1.StateMachine.StopResponse> getStopMethod() {
    io.grpc.MethodDescriptor<com.viam.service.statemachine.v1.StateMachine.StopRequest, com.viam.service.statemachine.v1.StateMachine.StopResponse> getStopMethod;
    if ((getStopMethod = StateMachineServiceGrpc.getStopMethod) == null) {
      synchronized (StateMachineServiceGrpc.class) {
        if ((getStopMethod = StateMachineServiceGrpc.getStopMethod) == null) {
          StateMachineServiceGrpc.getStopMethod = getStopMethod =
              io.grpc.MethodDescriptor.<com.viam.service.statemachine.v1.StateMachine.StopRequest, com.viam.service.statemachine.v1.StateMachine.StopResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Stop"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.service.statemachine.v1.StateMachine.StopRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.service.statemachine.v1.StateMachine.StopResponse.getDefaultInstance()))
              .build();
        }
      }
    }
    return getStopMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.viam.service.statemachine.v1.StateMachine.ResetRequest,
      com.viam.service.statemachine.v1.StateMachine.ResetResponse> getResetMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Reset",
      requestType = com.viam.service.statemachine.v1.StateMachine.ResetRequest.class,
      responseType = com.viam.service.statemachine.v1.StateMachine.ResetResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.viam.service.statemachine.v1.StateMachine.ResetRequest,
      com.viam.service.statemachine.v1.StateMachine.ResetResponse> getResetMethod() {
    io.grpc.MethodDescriptor<com.viam.service.statemachine.v1.StateMachine.ResetRequest, com.viam.service.statemachine.v1.StateMachine.ResetResponse> getResetMethod;
    if ((getResetMethod = StateMachineServiceGrpc.getResetMethod) == null) {
      synchronized (StateMachineServiceGrpc.class) {
        if ((getResetMethod = StateMachineServiceGrpc.getResetMethod) == null) {
          StateMachineServiceGrpc.getResetMethod = getResetMethod =
              io.grpc.MethodDescriptor.<com.viam.service.statemachine.v1.StateMachine.ResetRequest, com.viam.service.statemachine.v1.StateMachine.ResetResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Reset"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.service.statemachine.v1.StateMachine.ResetRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.service.statemachine.v1.StateMachine.ResetResponse.getDefaultInstance()))
              .build();
        }
      }
    }
    return getResetMethod;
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
    if ((getDoCommandMethod = StateMachineServiceGrpc.getDoCommandMethod) == null) {
      synchronized (StateMachineServiceGrpc.class) {
        if ((getDoCommandMethod = StateMachineServiceGrpc.getDoCommandMethod) == null) {
          StateMachineServiceGrpc.getDoCommandMethod = getDoCommandMethod =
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
    if ((getGetStatusMethod = StateMachineServiceGrpc.getGetStatusMethod) == null) {
      synchronized (StateMachineServiceGrpc.class) {
        if ((getGetStatusMethod = StateMachineServiceGrpc.getGetStatusMethod) == null) {
          StateMachineServiceGrpc.getGetStatusMethod = getGetStatusMethod =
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

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static StateMachineServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<StateMachineServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<StateMachineServiceStub>() {
        @java.lang.Override
        public StateMachineServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new StateMachineServiceStub(channel, callOptions);
        }
      };
    return StateMachineServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports all types of calls on the service
   */
  public static StateMachineServiceBlockingV2Stub newBlockingV2Stub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<StateMachineServiceBlockingV2Stub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<StateMachineServiceBlockingV2Stub>() {
        @java.lang.Override
        public StateMachineServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new StateMachineServiceBlockingV2Stub(channel, callOptions);
        }
      };
    return StateMachineServiceBlockingV2Stub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static StateMachineServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<StateMachineServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<StateMachineServiceBlockingStub>() {
        @java.lang.Override
        public StateMachineServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new StateMachineServiceBlockingStub(channel, callOptions);
        }
      };
    return StateMachineServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static StateMachineServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<StateMachineServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<StateMachineServiceFutureStub>() {
        @java.lang.Override
        public StateMachineServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new StateMachineServiceFutureStub(channel, callOptions);
        }
      };
    return StateMachineServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * A StateMachineService runs a configured graph of states. Each state may run
   * one task; when that task returns an outcome, or an event arrives, the
   * machine looks up the transition and enters the next state. States nest: a
   * mode is a state that contains a sub-machine. The machine exposes where it
   * is, accepts events, and shows its history.
   * </pre>
   */
  public interface AsyncService {

    /**
     * <pre>
     * GetState returns the active state path, the machine status, the context
     * and the running task's latest progress.
     * </pre>
     */
    default void getState(com.viam.service.statemachine.v1.StateMachine.GetStateRequest request,
        io.grpc.stub.StreamObserver<com.viam.service.statemachine.v1.StateMachine.GetStateResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetStateMethod(), responseObserver);
    }

    /**
     * <pre>
     * SendEvent delivers an external event. An event with no matching transition
     * in the current state or any ancestor is dropped and logged; the response
     * then says handled: false. Events are never queued. A client that acts on
     * a state it has just read sets expected_seq from that read, so an event
     * meant for a state the machine has since left fails with ABORTED instead
     * of matching the new state.
     * </pre>
     */
    default void sendEvent(com.viam.service.statemachine.v1.StateMachine.SendEventRequest request,
        io.grpc.stub.StreamObserver<com.viam.service.statemachine.v1.StateMachine.SendEventResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSendEventMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetHistory returns the retained transitions grouped by job, oldest job
     * first and oldest transition first within a job.
     * </pre>
     */
    default void getHistory(com.viam.service.statemachine.v1.StateMachine.GetHistoryRequest request,
        io.grpc.stub.StreamObserver<com.viam.service.statemachine.v1.StateMachine.GetHistoryResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetHistoryMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetDefinition returns the machine's states and the triggers each one
     * handles, as configured. The app renders it; an agent reads it to learn
     * which events exist.
     * </pre>
     */
    default void getDefinition(com.viam.service.statemachine.v1.StateMachine.GetDefinitionRequest request,
        io.grpc.stub.StreamObserver<com.viam.service.statemachine.v1.StateMachine.GetDefinitionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetDefinitionMethod(), responseObserver);
    }

    /**
     * <pre>
     * Stop cancels the current task, pauses the state's watchers and holds the
     * machine in its current state. Only Reset, or an event sent through
     * SendEvent with a transition out, moves it again. Stop on a machine that
     * is already stopped or faulted changes nothing.
     * </pre>
     */
    default void stop(com.viam.service.statemachine.v1.StateMachine.StopRequest request,
        io.grpc.stub.StreamObserver<com.viam.service.statemachine.v1.StateMachine.StopResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getStopMethod(), responseObserver);
    }

    /**
     * <pre>
     * Reset cancels the current task, clears the context back to its configured
     * value and re-enters the initial state.
     * </pre>
     */
    default void reset(com.viam.service.statemachine.v1.StateMachine.ResetRequest request,
        io.grpc.stub.StreamObserver<com.viam.service.statemachine.v1.StateMachine.ResetResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getResetMethod(), responseObserver);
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
  }

  /**
   * Base class for the server implementation of the service StateMachineService.
   * <pre>
   * A StateMachineService runs a configured graph of states. Each state may run
   * one task; when that task returns an outcome, or an event arrives, the
   * machine looks up the transition and enters the next state. States nest: a
   * mode is a state that contains a sub-machine. The machine exposes where it
   * is, accepts events, and shows its history.
   * </pre>
   */
  public static abstract class StateMachineServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return StateMachineServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service StateMachineService.
   * <pre>
   * A StateMachineService runs a configured graph of states. Each state may run
   * one task; when that task returns an outcome, or an event arrives, the
   * machine looks up the transition and enters the next state. States nest: a
   * mode is a state that contains a sub-machine. The machine exposes where it
   * is, accepts events, and shows its history.
   * </pre>
   */
  public static final class StateMachineServiceStub
      extends io.grpc.stub.AbstractAsyncStub<StateMachineServiceStub> {
    private StateMachineServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected StateMachineServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new StateMachineServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * GetState returns the active state path, the machine status, the context
     * and the running task's latest progress.
     * </pre>
     */
    public void getState(com.viam.service.statemachine.v1.StateMachine.GetStateRequest request,
        io.grpc.stub.StreamObserver<com.viam.service.statemachine.v1.StateMachine.GetStateResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetStateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SendEvent delivers an external event. An event with no matching transition
     * in the current state or any ancestor is dropped and logged; the response
     * then says handled: false. Events are never queued. A client that acts on
     * a state it has just read sets expected_seq from that read, so an event
     * meant for a state the machine has since left fails with ABORTED instead
     * of matching the new state.
     * </pre>
     */
    public void sendEvent(com.viam.service.statemachine.v1.StateMachine.SendEventRequest request,
        io.grpc.stub.StreamObserver<com.viam.service.statemachine.v1.StateMachine.SendEventResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSendEventMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetHistory returns the retained transitions grouped by job, oldest job
     * first and oldest transition first within a job.
     * </pre>
     */
    public void getHistory(com.viam.service.statemachine.v1.StateMachine.GetHistoryRequest request,
        io.grpc.stub.StreamObserver<com.viam.service.statemachine.v1.StateMachine.GetHistoryResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetHistoryMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetDefinition returns the machine's states and the triggers each one
     * handles, as configured. The app renders it; an agent reads it to learn
     * which events exist.
     * </pre>
     */
    public void getDefinition(com.viam.service.statemachine.v1.StateMachine.GetDefinitionRequest request,
        io.grpc.stub.StreamObserver<com.viam.service.statemachine.v1.StateMachine.GetDefinitionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetDefinitionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Stop cancels the current task, pauses the state's watchers and holds the
     * machine in its current state. Only Reset, or an event sent through
     * SendEvent with a transition out, moves it again. Stop on a machine that
     * is already stopped or faulted changes nothing.
     * </pre>
     */
    public void stop(com.viam.service.statemachine.v1.StateMachine.StopRequest request,
        io.grpc.stub.StreamObserver<com.viam.service.statemachine.v1.StateMachine.StopResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getStopMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Reset cancels the current task, clears the context back to its configured
     * value and re-enters the initial state.
     * </pre>
     */
    public void reset(com.viam.service.statemachine.v1.StateMachine.ResetRequest request,
        io.grpc.stub.StreamObserver<com.viam.service.statemachine.v1.StateMachine.ResetResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getResetMethod(), getCallOptions()), request, responseObserver);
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
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service StateMachineService.
   * <pre>
   * A StateMachineService runs a configured graph of states. Each state may run
   * one task; when that task returns an outcome, or an event arrives, the
   * machine looks up the transition and enters the next state. States nest: a
   * mode is a state that contains a sub-machine. The machine exposes where it
   * is, accepts events, and shows its history.
   * </pre>
   */
  public static final class StateMachineServiceBlockingV2Stub
      extends io.grpc.stub.AbstractBlockingStub<StateMachineServiceBlockingV2Stub> {
    private StateMachineServiceBlockingV2Stub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected StateMachineServiceBlockingV2Stub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new StateMachineServiceBlockingV2Stub(channel, callOptions);
    }

    /**
     * <pre>
     * GetState returns the active state path, the machine status, the context
     * and the running task's latest progress.
     * </pre>
     */
    public com.viam.service.statemachine.v1.StateMachine.GetStateResponse getState(com.viam.service.statemachine.v1.StateMachine.GetStateRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetStateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SendEvent delivers an external event. An event with no matching transition
     * in the current state or any ancestor is dropped and logged; the response
     * then says handled: false. Events are never queued. A client that acts on
     * a state it has just read sets expected_seq from that read, so an event
     * meant for a state the machine has since left fails with ABORTED instead
     * of matching the new state.
     * </pre>
     */
    public com.viam.service.statemachine.v1.StateMachine.SendEventResponse sendEvent(com.viam.service.statemachine.v1.StateMachine.SendEventRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getSendEventMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetHistory returns the retained transitions grouped by job, oldest job
     * first and oldest transition first within a job.
     * </pre>
     */
    public com.viam.service.statemachine.v1.StateMachine.GetHistoryResponse getHistory(com.viam.service.statemachine.v1.StateMachine.GetHistoryRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetHistoryMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetDefinition returns the machine's states and the triggers each one
     * handles, as configured. The app renders it; an agent reads it to learn
     * which events exist.
     * </pre>
     */
    public com.viam.service.statemachine.v1.StateMachine.GetDefinitionResponse getDefinition(com.viam.service.statemachine.v1.StateMachine.GetDefinitionRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetDefinitionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Stop cancels the current task, pauses the state's watchers and holds the
     * machine in its current state. Only Reset, or an event sent through
     * SendEvent with a transition out, moves it again. Stop on a machine that
     * is already stopped or faulted changes nothing.
     * </pre>
     */
    public com.viam.service.statemachine.v1.StateMachine.StopResponse stop(com.viam.service.statemachine.v1.StateMachine.StopRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getStopMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Reset cancels the current task, clears the context back to its configured
     * value and re-enters the initial state.
     * </pre>
     */
    public com.viam.service.statemachine.v1.StateMachine.ResetResponse reset(com.viam.service.statemachine.v1.StateMachine.ResetRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getResetMethod(), getCallOptions(), request);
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
  }

  /**
   * A stub to allow clients to do limited synchronous rpc calls to service StateMachineService.
   * <pre>
   * A StateMachineService runs a configured graph of states. Each state may run
   * one task; when that task returns an outcome, or an event arrives, the
   * machine looks up the transition and enters the next state. States nest: a
   * mode is a state that contains a sub-machine. The machine exposes where it
   * is, accepts events, and shows its history.
   * </pre>
   */
  public static final class StateMachineServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<StateMachineServiceBlockingStub> {
    private StateMachineServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected StateMachineServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new StateMachineServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * GetState returns the active state path, the machine status, the context
     * and the running task's latest progress.
     * </pre>
     */
    public com.viam.service.statemachine.v1.StateMachine.GetStateResponse getState(com.viam.service.statemachine.v1.StateMachine.GetStateRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetStateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SendEvent delivers an external event. An event with no matching transition
     * in the current state or any ancestor is dropped and logged; the response
     * then says handled: false. Events are never queued. A client that acts on
     * a state it has just read sets expected_seq from that read, so an event
     * meant for a state the machine has since left fails with ABORTED instead
     * of matching the new state.
     * </pre>
     */
    public com.viam.service.statemachine.v1.StateMachine.SendEventResponse sendEvent(com.viam.service.statemachine.v1.StateMachine.SendEventRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSendEventMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetHistory returns the retained transitions grouped by job, oldest job
     * first and oldest transition first within a job.
     * </pre>
     */
    public com.viam.service.statemachine.v1.StateMachine.GetHistoryResponse getHistory(com.viam.service.statemachine.v1.StateMachine.GetHistoryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetHistoryMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetDefinition returns the machine's states and the triggers each one
     * handles, as configured. The app renders it; an agent reads it to learn
     * which events exist.
     * </pre>
     */
    public com.viam.service.statemachine.v1.StateMachine.GetDefinitionResponse getDefinition(com.viam.service.statemachine.v1.StateMachine.GetDefinitionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetDefinitionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Stop cancels the current task, pauses the state's watchers and holds the
     * machine in its current state. Only Reset, or an event sent through
     * SendEvent with a transition out, moves it again. Stop on a machine that
     * is already stopped or faulted changes nothing.
     * </pre>
     */
    public com.viam.service.statemachine.v1.StateMachine.StopResponse stop(com.viam.service.statemachine.v1.StateMachine.StopRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getStopMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Reset cancels the current task, clears the context back to its configured
     * value and re-enters the initial state.
     * </pre>
     */
    public com.viam.service.statemachine.v1.StateMachine.ResetResponse reset(com.viam.service.statemachine.v1.StateMachine.ResetRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getResetMethod(), getCallOptions(), request);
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
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service StateMachineService.
   * <pre>
   * A StateMachineService runs a configured graph of states. Each state may run
   * one task; when that task returns an outcome, or an event arrives, the
   * machine looks up the transition and enters the next state. States nest: a
   * mode is a state that contains a sub-machine. The machine exposes where it
   * is, accepts events, and shows its history.
   * </pre>
   */
  public static final class StateMachineServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<StateMachineServiceFutureStub> {
    private StateMachineServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected StateMachineServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new StateMachineServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * GetState returns the active state path, the machine status, the context
     * and the running task's latest progress.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.viam.service.statemachine.v1.StateMachine.GetStateResponse> getState(
        com.viam.service.statemachine.v1.StateMachine.GetStateRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetStateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * SendEvent delivers an external event. An event with no matching transition
     * in the current state or any ancestor is dropped and logged; the response
     * then says handled: false. Events are never queued. A client that acts on
     * a state it has just read sets expected_seq from that read, so an event
     * meant for a state the machine has since left fails with ABORTED instead
     * of matching the new state.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.viam.service.statemachine.v1.StateMachine.SendEventResponse> sendEvent(
        com.viam.service.statemachine.v1.StateMachine.SendEventRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSendEventMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetHistory returns the retained transitions grouped by job, oldest job
     * first and oldest transition first within a job.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.viam.service.statemachine.v1.StateMachine.GetHistoryResponse> getHistory(
        com.viam.service.statemachine.v1.StateMachine.GetHistoryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetHistoryMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetDefinition returns the machine's states and the triggers each one
     * handles, as configured. The app renders it; an agent reads it to learn
     * which events exist.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.viam.service.statemachine.v1.StateMachine.GetDefinitionResponse> getDefinition(
        com.viam.service.statemachine.v1.StateMachine.GetDefinitionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetDefinitionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Stop cancels the current task, pauses the state's watchers and holds the
     * machine in its current state. Only Reset, or an event sent through
     * SendEvent with a transition out, moves it again. Stop on a machine that
     * is already stopped or faulted changes nothing.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.viam.service.statemachine.v1.StateMachine.StopResponse> stop(
        com.viam.service.statemachine.v1.StateMachine.StopRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getStopMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Reset cancels the current task, clears the context back to its configured
     * value and re-enters the initial state.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.viam.service.statemachine.v1.StateMachine.ResetResponse> reset(
        com.viam.service.statemachine.v1.StateMachine.ResetRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getResetMethod(), getCallOptions()), request);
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
  }

  private static final int METHODID_GET_STATE = 0;
  private static final int METHODID_SEND_EVENT = 1;
  private static final int METHODID_GET_HISTORY = 2;
  private static final int METHODID_GET_DEFINITION = 3;
  private static final int METHODID_STOP = 4;
  private static final int METHODID_RESET = 5;
  private static final int METHODID_DO_COMMAND = 6;
  private static final int METHODID_GET_STATUS = 7;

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
        case METHODID_GET_STATE:
          serviceImpl.getState((com.viam.service.statemachine.v1.StateMachine.GetStateRequest) request,
              (io.grpc.stub.StreamObserver<com.viam.service.statemachine.v1.StateMachine.GetStateResponse>) responseObserver);
          break;
        case METHODID_SEND_EVENT:
          serviceImpl.sendEvent((com.viam.service.statemachine.v1.StateMachine.SendEventRequest) request,
              (io.grpc.stub.StreamObserver<com.viam.service.statemachine.v1.StateMachine.SendEventResponse>) responseObserver);
          break;
        case METHODID_GET_HISTORY:
          serviceImpl.getHistory((com.viam.service.statemachine.v1.StateMachine.GetHistoryRequest) request,
              (io.grpc.stub.StreamObserver<com.viam.service.statemachine.v1.StateMachine.GetHistoryResponse>) responseObserver);
          break;
        case METHODID_GET_DEFINITION:
          serviceImpl.getDefinition((com.viam.service.statemachine.v1.StateMachine.GetDefinitionRequest) request,
              (io.grpc.stub.StreamObserver<com.viam.service.statemachine.v1.StateMachine.GetDefinitionResponse>) responseObserver);
          break;
        case METHODID_STOP:
          serviceImpl.stop((com.viam.service.statemachine.v1.StateMachine.StopRequest) request,
              (io.grpc.stub.StreamObserver<com.viam.service.statemachine.v1.StateMachine.StopResponse>) responseObserver);
          break;
        case METHODID_RESET:
          serviceImpl.reset((com.viam.service.statemachine.v1.StateMachine.ResetRequest) request,
              (io.grpc.stub.StreamObserver<com.viam.service.statemachine.v1.StateMachine.ResetResponse>) responseObserver);
          break;
        case METHODID_DO_COMMAND:
          serviceImpl.doCommand((com.viam.common.v1.Common.DoCommandRequest) request,
              (io.grpc.stub.StreamObserver<com.viam.common.v1.Common.DoCommandResponse>) responseObserver);
          break;
        case METHODID_GET_STATUS:
          serviceImpl.getStatus((com.viam.common.v1.Common.GetStatusRequest) request,
              (io.grpc.stub.StreamObserver<com.viam.common.v1.Common.GetStatusResponse>) responseObserver);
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
          getGetStateMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.viam.service.statemachine.v1.StateMachine.GetStateRequest,
              com.viam.service.statemachine.v1.StateMachine.GetStateResponse>(
                service, METHODID_GET_STATE)))
        .addMethod(
          getSendEventMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.viam.service.statemachine.v1.StateMachine.SendEventRequest,
              com.viam.service.statemachine.v1.StateMachine.SendEventResponse>(
                service, METHODID_SEND_EVENT)))
        .addMethod(
          getGetHistoryMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.viam.service.statemachine.v1.StateMachine.GetHistoryRequest,
              com.viam.service.statemachine.v1.StateMachine.GetHistoryResponse>(
                service, METHODID_GET_HISTORY)))
        .addMethod(
          getGetDefinitionMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.viam.service.statemachine.v1.StateMachine.GetDefinitionRequest,
              com.viam.service.statemachine.v1.StateMachine.GetDefinitionResponse>(
                service, METHODID_GET_DEFINITION)))
        .addMethod(
          getStopMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.viam.service.statemachine.v1.StateMachine.StopRequest,
              com.viam.service.statemachine.v1.StateMachine.StopResponse>(
                service, METHODID_STOP)))
        .addMethod(
          getResetMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.viam.service.statemachine.v1.StateMachine.ResetRequest,
              com.viam.service.statemachine.v1.StateMachine.ResetResponse>(
                service, METHODID_RESET)))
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
        .build();
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (StateMachineServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .addMethod(getGetStateMethod())
              .addMethod(getSendEventMethod())
              .addMethod(getGetHistoryMethod())
              .addMethod(getGetDefinitionMethod())
              .addMethod(getStopMethod())
              .addMethod(getResetMethod())
              .addMethod(getDoCommandMethod())
              .addMethod(getGetStatusMethod())
              .build();
        }
      }
    }
    return result;
  }
}
