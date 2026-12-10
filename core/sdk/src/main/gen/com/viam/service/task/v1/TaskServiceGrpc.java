package com.viam.service.task.v1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * A TaskService is a unit of robot work with a clear start, a clear end and an
 * outcome: pick up the glass, pour 150 ml, wait until a glass is empty. A task
 * runs once per call, reports progress while it runs, and returns an outcome
 * plus output data. Tasks emit outcomes; a state machine owns what happens next.
 * </pre>
 */
@io.grpc.stub.annotations.GrpcGenerated
public final class TaskServiceGrpc {

  private TaskServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "viam.service.task.v1.TaskService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.viam.service.task.v1.Task.RunRequest,
      com.viam.service.task.v1.Task.RunResponse> getRunMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Run",
      requestType = com.viam.service.task.v1.Task.RunRequest.class,
      responseType = com.viam.service.task.v1.Task.RunResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.viam.service.task.v1.Task.RunRequest,
      com.viam.service.task.v1.Task.RunResponse> getRunMethod() {
    io.grpc.MethodDescriptor<com.viam.service.task.v1.Task.RunRequest, com.viam.service.task.v1.Task.RunResponse> getRunMethod;
    if ((getRunMethod = TaskServiceGrpc.getRunMethod) == null) {
      synchronized (TaskServiceGrpc.class) {
        if ((getRunMethod = TaskServiceGrpc.getRunMethod) == null) {
          TaskServiceGrpc.getRunMethod = getRunMethod =
              io.grpc.MethodDescriptor.<com.viam.service.task.v1.Task.RunRequest, com.viam.service.task.v1.Task.RunResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Run"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.service.task.v1.Task.RunRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.service.task.v1.Task.RunResponse.getDefaultInstance()))
              .build();
        }
      }
    }
    return getRunMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.viam.service.task.v1.Task.StopRequest,
      com.viam.service.task.v1.Task.StopResponse> getStopMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Stop",
      requestType = com.viam.service.task.v1.Task.StopRequest.class,
      responseType = com.viam.service.task.v1.Task.StopResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.viam.service.task.v1.Task.StopRequest,
      com.viam.service.task.v1.Task.StopResponse> getStopMethod() {
    io.grpc.MethodDescriptor<com.viam.service.task.v1.Task.StopRequest, com.viam.service.task.v1.Task.StopResponse> getStopMethod;
    if ((getStopMethod = TaskServiceGrpc.getStopMethod) == null) {
      synchronized (TaskServiceGrpc.class) {
        if ((getStopMethod = TaskServiceGrpc.getStopMethod) == null) {
          TaskServiceGrpc.getStopMethod = getStopMethod =
              io.grpc.MethodDescriptor.<com.viam.service.task.v1.Task.StopRequest, com.viam.service.task.v1.Task.StopResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Stop"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.service.task.v1.Task.StopRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.service.task.v1.Task.StopResponse.getDefaultInstance()))
              .build();
        }
      }
    }
    return getStopMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.viam.service.task.v1.Task.GetTaskStatusRequest,
      com.viam.service.task.v1.Task.GetTaskStatusResponse> getGetTaskStatusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetTaskStatus",
      requestType = com.viam.service.task.v1.Task.GetTaskStatusRequest.class,
      responseType = com.viam.service.task.v1.Task.GetTaskStatusResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.viam.service.task.v1.Task.GetTaskStatusRequest,
      com.viam.service.task.v1.Task.GetTaskStatusResponse> getGetTaskStatusMethod() {
    io.grpc.MethodDescriptor<com.viam.service.task.v1.Task.GetTaskStatusRequest, com.viam.service.task.v1.Task.GetTaskStatusResponse> getGetTaskStatusMethod;
    if ((getGetTaskStatusMethod = TaskServiceGrpc.getGetTaskStatusMethod) == null) {
      synchronized (TaskServiceGrpc.class) {
        if ((getGetTaskStatusMethod = TaskServiceGrpc.getGetTaskStatusMethod) == null) {
          TaskServiceGrpc.getGetTaskStatusMethod = getGetTaskStatusMethod =
              io.grpc.MethodDescriptor.<com.viam.service.task.v1.Task.GetTaskStatusRequest, com.viam.service.task.v1.Task.GetTaskStatusResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTaskStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.service.task.v1.Task.GetTaskStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.service.task.v1.Task.GetTaskStatusResponse.getDefaultInstance()))
              .build();
        }
      }
    }
    return getGetTaskStatusMethod;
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
    if ((getGetStatusMethod = TaskServiceGrpc.getGetStatusMethod) == null) {
      synchronized (TaskServiceGrpc.class) {
        if ((getGetStatusMethod = TaskServiceGrpc.getGetStatusMethod) == null) {
          TaskServiceGrpc.getGetStatusMethod = getGetStatusMethod =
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
    if ((getDoCommandMethod = TaskServiceGrpc.getDoCommandMethod) == null) {
      synchronized (TaskServiceGrpc.class) {
        if ((getDoCommandMethod = TaskServiceGrpc.getDoCommandMethod) == null) {
          TaskServiceGrpc.getDoCommandMethod = getDoCommandMethod =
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

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static TaskServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<TaskServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<TaskServiceStub>() {
        @java.lang.Override
        public TaskServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new TaskServiceStub(channel, callOptions);
        }
      };
    return TaskServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports all types of calls on the service
   */
  public static TaskServiceBlockingV2Stub newBlockingV2Stub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<TaskServiceBlockingV2Stub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<TaskServiceBlockingV2Stub>() {
        @java.lang.Override
        public TaskServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new TaskServiceBlockingV2Stub(channel, callOptions);
        }
      };
    return TaskServiceBlockingV2Stub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static TaskServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<TaskServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<TaskServiceBlockingStub>() {
        @java.lang.Override
        public TaskServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new TaskServiceBlockingStub(channel, callOptions);
        }
      };
    return TaskServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static TaskServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<TaskServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<TaskServiceFutureStub>() {
        @java.lang.Override
        public TaskServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new TaskServiceFutureStub(channel, callOptions);
        }
      };
    return TaskServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * A TaskService is a unit of robot work with a clear start, a clear end and an
   * outcome: pick up the glass, pour 150 ml, wait until a glass is empty. A task
   * runs once per call, reports progress while it runs, and returns an outcome
   * plus output data. Tasks emit outcomes; a state machine owns what happens next.
   * </pre>
   */
  public interface AsyncService {

    /**
     * <pre>
     * Run performs one execution of the task and returns its result when it is
     * finished. Cancelling the call cancels the task: the task must leave the
     * hardware in a safe state before returning, and returns the outcome
     * "cancelled". Expected failures are outcomes too, e.g. "no_glass", so a
     * state machine can route them; the reserved outcome "error" is for
     * failures no state is expected to handle. A gRPC error from Run is treated
     * by a state machine as the outcome "error" with the message in output
     * under "error". Only one execution may be in flight per task resource; a
     * concurrent Run fails with FAILED_PRECONDITION, which a state machine
     * treats the same way, so two states must not share one task resource.
     * Progress while it runs is read with GetTaskStatus, and any client can end
     * it early with Stop.
     * </pre>
     */
    default void run(com.viam.service.task.v1.Task.RunRequest request,
        io.grpc.stub.StreamObserver<com.viam.service.task.v1.Task.RunResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRunMethod(), responseObserver);
    }

    /**
     * <pre>
     * Stop cancels the execution in flight, if any, exactly as cancelling the
     * Run call would: the task leaves the hardware in a safe state and Run
     * returns the outcome "cancelled". It exists so a client that did not start
     * the run can still end it. Stop on an idle task changes nothing.
     * </pre>
     */
    default void stop(com.viam.service.task.v1.Task.StopRequest request,
        io.grpc.stub.StreamObserver<com.viam.service.task.v1.Task.StopResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getStopMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetTaskStatus reports whether the task is idle or running, its progress
     * and its last result. It never drives lifecycle; it exists so a UI or an
     * agent can ask what is running without holding a Run call open.
     * </pre>
     */
    default void getTaskStatus(com.viam.service.task.v1.Task.GetTaskStatusRequest request,
        io.grpc.stub.StreamObserver<com.viam.service.task.v1.Task.GetTaskStatusResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTaskStatusMethod(), responseObserver);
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
     * DoCommand sends/receives arbitrary commands
     * </pre>
     */
    default void doCommand(com.viam.common.v1.Common.DoCommandRequest request,
        io.grpc.stub.StreamObserver<com.viam.common.v1.Common.DoCommandResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDoCommandMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service TaskService.
   * <pre>
   * A TaskService is a unit of robot work with a clear start, a clear end and an
   * outcome: pick up the glass, pour 150 ml, wait until a glass is empty. A task
   * runs once per call, reports progress while it runs, and returns an outcome
   * plus output data. Tasks emit outcomes; a state machine owns what happens next.
   * </pre>
   */
  public static abstract class TaskServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return TaskServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service TaskService.
   * <pre>
   * A TaskService is a unit of robot work with a clear start, a clear end and an
   * outcome: pick up the glass, pour 150 ml, wait until a glass is empty. A task
   * runs once per call, reports progress while it runs, and returns an outcome
   * plus output data. Tasks emit outcomes; a state machine owns what happens next.
   * </pre>
   */
  public static final class TaskServiceStub
      extends io.grpc.stub.AbstractAsyncStub<TaskServiceStub> {
    private TaskServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TaskServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new TaskServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * Run performs one execution of the task and returns its result when it is
     * finished. Cancelling the call cancels the task: the task must leave the
     * hardware in a safe state before returning, and returns the outcome
     * "cancelled". Expected failures are outcomes too, e.g. "no_glass", so a
     * state machine can route them; the reserved outcome "error" is for
     * failures no state is expected to handle. A gRPC error from Run is treated
     * by a state machine as the outcome "error" with the message in output
     * under "error". Only one execution may be in flight per task resource; a
     * concurrent Run fails with FAILED_PRECONDITION, which a state machine
     * treats the same way, so two states must not share one task resource.
     * Progress while it runs is read with GetTaskStatus, and any client can end
     * it early with Stop.
     * </pre>
     */
    public void run(com.viam.service.task.v1.Task.RunRequest request,
        io.grpc.stub.StreamObserver<com.viam.service.task.v1.Task.RunResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRunMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Stop cancels the execution in flight, if any, exactly as cancelling the
     * Run call would: the task leaves the hardware in a safe state and Run
     * returns the outcome "cancelled". It exists so a client that did not start
     * the run can still end it. Stop on an idle task changes nothing.
     * </pre>
     */
    public void stop(com.viam.service.task.v1.Task.StopRequest request,
        io.grpc.stub.StreamObserver<com.viam.service.task.v1.Task.StopResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getStopMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetTaskStatus reports whether the task is idle or running, its progress
     * and its last result. It never drives lifecycle; it exists so a UI or an
     * agent can ask what is running without holding a Run call open.
     * </pre>
     */
    public void getTaskStatus(com.viam.service.task.v1.Task.GetTaskStatusRequest request,
        io.grpc.stub.StreamObserver<com.viam.service.task.v1.Task.GetTaskStatusResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetTaskStatusMethod(), getCallOptions()), request, responseObserver);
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
     * DoCommand sends/receives arbitrary commands
     * </pre>
     */
    public void doCommand(com.viam.common.v1.Common.DoCommandRequest request,
        io.grpc.stub.StreamObserver<com.viam.common.v1.Common.DoCommandResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDoCommandMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service TaskService.
   * <pre>
   * A TaskService is a unit of robot work with a clear start, a clear end and an
   * outcome: pick up the glass, pour 150 ml, wait until a glass is empty. A task
   * runs once per call, reports progress while it runs, and returns an outcome
   * plus output data. Tasks emit outcomes; a state machine owns what happens next.
   * </pre>
   */
  public static final class TaskServiceBlockingV2Stub
      extends io.grpc.stub.AbstractBlockingStub<TaskServiceBlockingV2Stub> {
    private TaskServiceBlockingV2Stub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TaskServiceBlockingV2Stub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new TaskServiceBlockingV2Stub(channel, callOptions);
    }

    /**
     * <pre>
     * Run performs one execution of the task and returns its result when it is
     * finished. Cancelling the call cancels the task: the task must leave the
     * hardware in a safe state before returning, and returns the outcome
     * "cancelled". Expected failures are outcomes too, e.g. "no_glass", so a
     * state machine can route them; the reserved outcome "error" is for
     * failures no state is expected to handle. A gRPC error from Run is treated
     * by a state machine as the outcome "error" with the message in output
     * under "error". Only one execution may be in flight per task resource; a
     * concurrent Run fails with FAILED_PRECONDITION, which a state machine
     * treats the same way, so two states must not share one task resource.
     * Progress while it runs is read with GetTaskStatus, and any client can end
     * it early with Stop.
     * </pre>
     */
    public com.viam.service.task.v1.Task.RunResponse run(com.viam.service.task.v1.Task.RunRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getRunMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Stop cancels the execution in flight, if any, exactly as cancelling the
     * Run call would: the task leaves the hardware in a safe state and Run
     * returns the outcome "cancelled". It exists so a client that did not start
     * the run can still end it. Stop on an idle task changes nothing.
     * </pre>
     */
    public com.viam.service.task.v1.Task.StopResponse stop(com.viam.service.task.v1.Task.StopRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getStopMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetTaskStatus reports whether the task is idle or running, its progress
     * and its last result. It never drives lifecycle; it exists so a UI or an
     * agent can ask what is running without holding a Run call open.
     * </pre>
     */
    public com.viam.service.task.v1.Task.GetTaskStatusResponse getTaskStatus(com.viam.service.task.v1.Task.GetTaskStatusRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetTaskStatusMethod(), getCallOptions(), request);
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
     * DoCommand sends/receives arbitrary commands
     * </pre>
     */
    public com.viam.common.v1.Common.DoCommandResponse doCommand(com.viam.common.v1.Common.DoCommandRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getDoCommandMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do limited synchronous rpc calls to service TaskService.
   * <pre>
   * A TaskService is a unit of robot work with a clear start, a clear end and an
   * outcome: pick up the glass, pour 150 ml, wait until a glass is empty. A task
   * runs once per call, reports progress while it runs, and returns an outcome
   * plus output data. Tasks emit outcomes; a state machine owns what happens next.
   * </pre>
   */
  public static final class TaskServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<TaskServiceBlockingStub> {
    private TaskServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TaskServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new TaskServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * Run performs one execution of the task and returns its result when it is
     * finished. Cancelling the call cancels the task: the task must leave the
     * hardware in a safe state before returning, and returns the outcome
     * "cancelled". Expected failures are outcomes too, e.g. "no_glass", so a
     * state machine can route them; the reserved outcome "error" is for
     * failures no state is expected to handle. A gRPC error from Run is treated
     * by a state machine as the outcome "error" with the message in output
     * under "error". Only one execution may be in flight per task resource; a
     * concurrent Run fails with FAILED_PRECONDITION, which a state machine
     * treats the same way, so two states must not share one task resource.
     * Progress while it runs is read with GetTaskStatus, and any client can end
     * it early with Stop.
     * </pre>
     */
    public com.viam.service.task.v1.Task.RunResponse run(com.viam.service.task.v1.Task.RunRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRunMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Stop cancels the execution in flight, if any, exactly as cancelling the
     * Run call would: the task leaves the hardware in a safe state and Run
     * returns the outcome "cancelled". It exists so a client that did not start
     * the run can still end it. Stop on an idle task changes nothing.
     * </pre>
     */
    public com.viam.service.task.v1.Task.StopResponse stop(com.viam.service.task.v1.Task.StopRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getStopMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetTaskStatus reports whether the task is idle or running, its progress
     * and its last result. It never drives lifecycle; it exists so a UI or an
     * agent can ask what is running without holding a Run call open.
     * </pre>
     */
    public com.viam.service.task.v1.Task.GetTaskStatusResponse getTaskStatus(com.viam.service.task.v1.Task.GetTaskStatusRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetTaskStatusMethod(), getCallOptions(), request);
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
     * DoCommand sends/receives arbitrary commands
     * </pre>
     */
    public com.viam.common.v1.Common.DoCommandResponse doCommand(com.viam.common.v1.Common.DoCommandRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDoCommandMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service TaskService.
   * <pre>
   * A TaskService is a unit of robot work with a clear start, a clear end and an
   * outcome: pick up the glass, pour 150 ml, wait until a glass is empty. A task
   * runs once per call, reports progress while it runs, and returns an outcome
   * plus output data. Tasks emit outcomes; a state machine owns what happens next.
   * </pre>
   */
  public static final class TaskServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<TaskServiceFutureStub> {
    private TaskServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TaskServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new TaskServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * Run performs one execution of the task and returns its result when it is
     * finished. Cancelling the call cancels the task: the task must leave the
     * hardware in a safe state before returning, and returns the outcome
     * "cancelled". Expected failures are outcomes too, e.g. "no_glass", so a
     * state machine can route them; the reserved outcome "error" is for
     * failures no state is expected to handle. A gRPC error from Run is treated
     * by a state machine as the outcome "error" with the message in output
     * under "error". Only one execution may be in flight per task resource; a
     * concurrent Run fails with FAILED_PRECONDITION, which a state machine
     * treats the same way, so two states must not share one task resource.
     * Progress while it runs is read with GetTaskStatus, and any client can end
     * it early with Stop.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.viam.service.task.v1.Task.RunResponse> run(
        com.viam.service.task.v1.Task.RunRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRunMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Stop cancels the execution in flight, if any, exactly as cancelling the
     * Run call would: the task leaves the hardware in a safe state and Run
     * returns the outcome "cancelled". It exists so a client that did not start
     * the run can still end it. Stop on an idle task changes nothing.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.viam.service.task.v1.Task.StopResponse> stop(
        com.viam.service.task.v1.Task.StopRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getStopMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetTaskStatus reports whether the task is idle or running, its progress
     * and its last result. It never drives lifecycle; it exists so a UI or an
     * agent can ask what is running without holding a Run call open.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.viam.service.task.v1.Task.GetTaskStatusResponse> getTaskStatus(
        com.viam.service.task.v1.Task.GetTaskStatusRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetTaskStatusMethod(), getCallOptions()), request);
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
     * DoCommand sends/receives arbitrary commands
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.viam.common.v1.Common.DoCommandResponse> doCommand(
        com.viam.common.v1.Common.DoCommandRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDoCommandMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_RUN = 0;
  private static final int METHODID_STOP = 1;
  private static final int METHODID_GET_TASK_STATUS = 2;
  private static final int METHODID_GET_STATUS = 3;
  private static final int METHODID_DO_COMMAND = 4;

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
        case METHODID_RUN:
          serviceImpl.run((com.viam.service.task.v1.Task.RunRequest) request,
              (io.grpc.stub.StreamObserver<com.viam.service.task.v1.Task.RunResponse>) responseObserver);
          break;
        case METHODID_STOP:
          serviceImpl.stop((com.viam.service.task.v1.Task.StopRequest) request,
              (io.grpc.stub.StreamObserver<com.viam.service.task.v1.Task.StopResponse>) responseObserver);
          break;
        case METHODID_GET_TASK_STATUS:
          serviceImpl.getTaskStatus((com.viam.service.task.v1.Task.GetTaskStatusRequest) request,
              (io.grpc.stub.StreamObserver<com.viam.service.task.v1.Task.GetTaskStatusResponse>) responseObserver);
          break;
        case METHODID_GET_STATUS:
          serviceImpl.getStatus((com.viam.common.v1.Common.GetStatusRequest) request,
              (io.grpc.stub.StreamObserver<com.viam.common.v1.Common.GetStatusResponse>) responseObserver);
          break;
        case METHODID_DO_COMMAND:
          serviceImpl.doCommand((com.viam.common.v1.Common.DoCommandRequest) request,
              (io.grpc.stub.StreamObserver<com.viam.common.v1.Common.DoCommandResponse>) responseObserver);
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
          getRunMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.viam.service.task.v1.Task.RunRequest,
              com.viam.service.task.v1.Task.RunResponse>(
                service, METHODID_RUN)))
        .addMethod(
          getStopMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.viam.service.task.v1.Task.StopRequest,
              com.viam.service.task.v1.Task.StopResponse>(
                service, METHODID_STOP)))
        .addMethod(
          getGetTaskStatusMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.viam.service.task.v1.Task.GetTaskStatusRequest,
              com.viam.service.task.v1.Task.GetTaskStatusResponse>(
                service, METHODID_GET_TASK_STATUS)))
        .addMethod(
          getGetStatusMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.viam.common.v1.Common.GetStatusRequest,
              com.viam.common.v1.Common.GetStatusResponse>(
                service, METHODID_GET_STATUS)))
        .addMethod(
          getDoCommandMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.viam.common.v1.Common.DoCommandRequest,
              com.viam.common.v1.Common.DoCommandResponse>(
                service, METHODID_DO_COMMAND)))
        .build();
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (TaskServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .addMethod(getRunMethod())
              .addMethod(getStopMethod())
              .addMethod(getGetTaskStatusMethod())
              .addMethod(getGetStatusMethod())
              .addMethod(getDoCommandMethod())
              .build();
        }
      }
    }
    return result;
  }
}
