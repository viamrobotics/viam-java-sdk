package com.viam.service.chatmodel.v1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * ChatModelService declares the gRPC contract for a service that serves one or more
 * large language models: chat completion with tool calling, token counting, embeddings,
 * and hot-swappable LoRA adapters.
 * Request and response shapes deliberately mirror the OpenAI Chat Completions API so an
 * implementation that wraps an OpenAI-compatible server (vLLM, llama.cpp, Ollama, SGLang)
 * can be a thin pass-through.
 * </pre>
 */
@io.grpc.stub.annotations.GrpcGenerated
public final class ChatModelServiceGrpc {

  private ChatModelServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "viam.service.chatmodel.v1.ChatModelService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.viam.service.chatmodel.v1.Chatmodel.ChatRequest,
      com.viam.service.chatmodel.v1.Chatmodel.ChatResponse> getChatMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Chat",
      requestType = com.viam.service.chatmodel.v1.Chatmodel.ChatRequest.class,
      responseType = com.viam.service.chatmodel.v1.Chatmodel.ChatResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<com.viam.service.chatmodel.v1.Chatmodel.ChatRequest,
      com.viam.service.chatmodel.v1.Chatmodel.ChatResponse> getChatMethod() {
    io.grpc.MethodDescriptor<com.viam.service.chatmodel.v1.Chatmodel.ChatRequest, com.viam.service.chatmodel.v1.Chatmodel.ChatResponse> getChatMethod;
    if ((getChatMethod = ChatModelServiceGrpc.getChatMethod) == null) {
      synchronized (ChatModelServiceGrpc.class) {
        if ((getChatMethod = ChatModelServiceGrpc.getChatMethod) == null) {
          ChatModelServiceGrpc.getChatMethod = getChatMethod =
              io.grpc.MethodDescriptor.<com.viam.service.chatmodel.v1.Chatmodel.ChatRequest, com.viam.service.chatmodel.v1.Chatmodel.ChatResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Chat"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.service.chatmodel.v1.Chatmodel.ChatRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.service.chatmodel.v1.Chatmodel.ChatResponse.getDefaultInstance()))
              .build();
        }
      }
    }
    return getChatMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.viam.service.chatmodel.v1.Chatmodel.ListModelsRequest,
      com.viam.service.chatmodel.v1.Chatmodel.ListModelsResponse> getListModelsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListModels",
      requestType = com.viam.service.chatmodel.v1.Chatmodel.ListModelsRequest.class,
      responseType = com.viam.service.chatmodel.v1.Chatmodel.ListModelsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.viam.service.chatmodel.v1.Chatmodel.ListModelsRequest,
      com.viam.service.chatmodel.v1.Chatmodel.ListModelsResponse> getListModelsMethod() {
    io.grpc.MethodDescriptor<com.viam.service.chatmodel.v1.Chatmodel.ListModelsRequest, com.viam.service.chatmodel.v1.Chatmodel.ListModelsResponse> getListModelsMethod;
    if ((getListModelsMethod = ChatModelServiceGrpc.getListModelsMethod) == null) {
      synchronized (ChatModelServiceGrpc.class) {
        if ((getListModelsMethod = ChatModelServiceGrpc.getListModelsMethod) == null) {
          ChatModelServiceGrpc.getListModelsMethod = getListModelsMethod =
              io.grpc.MethodDescriptor.<com.viam.service.chatmodel.v1.Chatmodel.ListModelsRequest, com.viam.service.chatmodel.v1.Chatmodel.ListModelsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListModels"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.service.chatmodel.v1.Chatmodel.ListModelsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.service.chatmodel.v1.Chatmodel.ListModelsResponse.getDefaultInstance()))
              .build();
        }
      }
    }
    return getListModelsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.viam.service.chatmodel.v1.Chatmodel.CountTokensRequest,
      com.viam.service.chatmodel.v1.Chatmodel.CountTokensResponse> getCountTokensMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CountTokens",
      requestType = com.viam.service.chatmodel.v1.Chatmodel.CountTokensRequest.class,
      responseType = com.viam.service.chatmodel.v1.Chatmodel.CountTokensResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.viam.service.chatmodel.v1.Chatmodel.CountTokensRequest,
      com.viam.service.chatmodel.v1.Chatmodel.CountTokensResponse> getCountTokensMethod() {
    io.grpc.MethodDescriptor<com.viam.service.chatmodel.v1.Chatmodel.CountTokensRequest, com.viam.service.chatmodel.v1.Chatmodel.CountTokensResponse> getCountTokensMethod;
    if ((getCountTokensMethod = ChatModelServiceGrpc.getCountTokensMethod) == null) {
      synchronized (ChatModelServiceGrpc.class) {
        if ((getCountTokensMethod = ChatModelServiceGrpc.getCountTokensMethod) == null) {
          ChatModelServiceGrpc.getCountTokensMethod = getCountTokensMethod =
              io.grpc.MethodDescriptor.<com.viam.service.chatmodel.v1.Chatmodel.CountTokensRequest, com.viam.service.chatmodel.v1.Chatmodel.CountTokensResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CountTokens"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.service.chatmodel.v1.Chatmodel.CountTokensRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.service.chatmodel.v1.Chatmodel.CountTokensResponse.getDefaultInstance()))
              .build();
        }
      }
    }
    return getCountTokensMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.viam.service.chatmodel.v1.Chatmodel.EmbedRequest,
      com.viam.service.chatmodel.v1.Chatmodel.EmbedResponse> getEmbedMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Embed",
      requestType = com.viam.service.chatmodel.v1.Chatmodel.EmbedRequest.class,
      responseType = com.viam.service.chatmodel.v1.Chatmodel.EmbedResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.viam.service.chatmodel.v1.Chatmodel.EmbedRequest,
      com.viam.service.chatmodel.v1.Chatmodel.EmbedResponse> getEmbedMethod() {
    io.grpc.MethodDescriptor<com.viam.service.chatmodel.v1.Chatmodel.EmbedRequest, com.viam.service.chatmodel.v1.Chatmodel.EmbedResponse> getEmbedMethod;
    if ((getEmbedMethod = ChatModelServiceGrpc.getEmbedMethod) == null) {
      synchronized (ChatModelServiceGrpc.class) {
        if ((getEmbedMethod = ChatModelServiceGrpc.getEmbedMethod) == null) {
          ChatModelServiceGrpc.getEmbedMethod = getEmbedMethod =
              io.grpc.MethodDescriptor.<com.viam.service.chatmodel.v1.Chatmodel.EmbedRequest, com.viam.service.chatmodel.v1.Chatmodel.EmbedResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Embed"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.service.chatmodel.v1.Chatmodel.EmbedRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.service.chatmodel.v1.Chatmodel.EmbedResponse.getDefaultInstance()))
              .build();
        }
      }
    }
    return getEmbedMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.viam.service.chatmodel.v1.Chatmodel.LoadAdapterRequest,
      com.viam.service.chatmodel.v1.Chatmodel.LoadAdapterResponse> getLoadAdapterMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "LoadAdapter",
      requestType = com.viam.service.chatmodel.v1.Chatmodel.LoadAdapterRequest.class,
      responseType = com.viam.service.chatmodel.v1.Chatmodel.LoadAdapterResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.viam.service.chatmodel.v1.Chatmodel.LoadAdapterRequest,
      com.viam.service.chatmodel.v1.Chatmodel.LoadAdapterResponse> getLoadAdapterMethod() {
    io.grpc.MethodDescriptor<com.viam.service.chatmodel.v1.Chatmodel.LoadAdapterRequest, com.viam.service.chatmodel.v1.Chatmodel.LoadAdapterResponse> getLoadAdapterMethod;
    if ((getLoadAdapterMethod = ChatModelServiceGrpc.getLoadAdapterMethod) == null) {
      synchronized (ChatModelServiceGrpc.class) {
        if ((getLoadAdapterMethod = ChatModelServiceGrpc.getLoadAdapterMethod) == null) {
          ChatModelServiceGrpc.getLoadAdapterMethod = getLoadAdapterMethod =
              io.grpc.MethodDescriptor.<com.viam.service.chatmodel.v1.Chatmodel.LoadAdapterRequest, com.viam.service.chatmodel.v1.Chatmodel.LoadAdapterResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "LoadAdapter"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.service.chatmodel.v1.Chatmodel.LoadAdapterRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.service.chatmodel.v1.Chatmodel.LoadAdapterResponse.getDefaultInstance()))
              .build();
        }
      }
    }
    return getLoadAdapterMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.viam.service.chatmodel.v1.Chatmodel.UnloadAdapterRequest,
      com.viam.service.chatmodel.v1.Chatmodel.UnloadAdapterResponse> getUnloadAdapterMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UnloadAdapter",
      requestType = com.viam.service.chatmodel.v1.Chatmodel.UnloadAdapterRequest.class,
      responseType = com.viam.service.chatmodel.v1.Chatmodel.UnloadAdapterResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.viam.service.chatmodel.v1.Chatmodel.UnloadAdapterRequest,
      com.viam.service.chatmodel.v1.Chatmodel.UnloadAdapterResponse> getUnloadAdapterMethod() {
    io.grpc.MethodDescriptor<com.viam.service.chatmodel.v1.Chatmodel.UnloadAdapterRequest, com.viam.service.chatmodel.v1.Chatmodel.UnloadAdapterResponse> getUnloadAdapterMethod;
    if ((getUnloadAdapterMethod = ChatModelServiceGrpc.getUnloadAdapterMethod) == null) {
      synchronized (ChatModelServiceGrpc.class) {
        if ((getUnloadAdapterMethod = ChatModelServiceGrpc.getUnloadAdapterMethod) == null) {
          ChatModelServiceGrpc.getUnloadAdapterMethod = getUnloadAdapterMethod =
              io.grpc.MethodDescriptor.<com.viam.service.chatmodel.v1.Chatmodel.UnloadAdapterRequest, com.viam.service.chatmodel.v1.Chatmodel.UnloadAdapterResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UnloadAdapter"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.service.chatmodel.v1.Chatmodel.UnloadAdapterRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  com.viam.service.chatmodel.v1.Chatmodel.UnloadAdapterResponse.getDefaultInstance()))
              .build();
        }
      }
    }
    return getUnloadAdapterMethod;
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
    if ((getDoCommandMethod = ChatModelServiceGrpc.getDoCommandMethod) == null) {
      synchronized (ChatModelServiceGrpc.class) {
        if ((getDoCommandMethod = ChatModelServiceGrpc.getDoCommandMethod) == null) {
          ChatModelServiceGrpc.getDoCommandMethod = getDoCommandMethod =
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
    if ((getGetStatusMethod = ChatModelServiceGrpc.getGetStatusMethod) == null) {
      synchronized (ChatModelServiceGrpc.class) {
        if ((getGetStatusMethod = ChatModelServiceGrpc.getGetStatusMethod) == null) {
          ChatModelServiceGrpc.getGetStatusMethod = getGetStatusMethod =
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
  public static ChatModelServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ChatModelServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ChatModelServiceStub>() {
        @java.lang.Override
        public ChatModelServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ChatModelServiceStub(channel, callOptions);
        }
      };
    return ChatModelServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports all types of calls on the service
   */
  public static ChatModelServiceBlockingV2Stub newBlockingV2Stub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ChatModelServiceBlockingV2Stub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ChatModelServiceBlockingV2Stub>() {
        @java.lang.Override
        public ChatModelServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ChatModelServiceBlockingV2Stub(channel, callOptions);
        }
      };
    return ChatModelServiceBlockingV2Stub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ChatModelServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ChatModelServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ChatModelServiceBlockingStub>() {
        @java.lang.Override
        public ChatModelServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ChatModelServiceBlockingStub(channel, callOptions);
        }
      };
    return ChatModelServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ChatModelServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ChatModelServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ChatModelServiceFutureStub>() {
        @java.lang.Override
        public ChatModelServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ChatModelServiceFutureStub(channel, callOptions);
        }
      };
    return ChatModelServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * ChatModelService declares the gRPC contract for a service that serves one or more
   * large language models: chat completion with tool calling, token counting, embeddings,
   * and hot-swappable LoRA adapters.
   * Request and response shapes deliberately mirror the OpenAI Chat Completions API so an
   * implementation that wraps an OpenAI-compatible server (vLLM, llama.cpp, Ollama, SGLang)
   * can be a thin pass-through.
   * </pre>
   */
  public interface AsyncService {

    /**
     * <pre>
     * Chat generates the next assistant message for a conversation. The reply is streamed
     * as a series of deltas; the final response carries the finish reason and token usage.
     * Clients that do not want streaming can concatenate the deltas.
     * </pre>
     */
    default void chat(com.viam.service.chatmodel.v1.Chatmodel.ChatRequest request,
        io.grpc.stub.StreamObserver<com.viam.service.chatmodel.v1.Chatmodel.ChatResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getChatMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListModels returns the models this service can serve, including loaded adapters.
     * </pre>
     */
    default void listModels(com.viam.service.chatmodel.v1.Chatmodel.ListModelsRequest request,
        io.grpc.stub.StreamObserver<com.viam.service.chatmodel.v1.Chatmodel.ListModelsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListModelsMethod(), responseObserver);
    }

    /**
     * <pre>
     * CountTokens returns how many prompt tokens the given conversation would use for a
     * model, after the model's chat template is applied. Agents use this to decide when to
     * compact a conversation.
     * </pre>
     */
    default void countTokens(com.viam.service.chatmodel.v1.Chatmodel.CountTokensRequest request,
        io.grpc.stub.StreamObserver<com.viam.service.chatmodel.v1.Chatmodel.CountTokensResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCountTokensMethod(), responseObserver);
    }

    /**
     * <pre>
     * Embed returns an embedding vector for each input text.
     * </pre>
     */
    default void embed(com.viam.service.chatmodel.v1.Chatmodel.EmbedRequest request,
        io.grpc.stub.StreamObserver<com.viam.service.chatmodel.v1.Chatmodel.EmbedResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getEmbedMethod(), responseObserver);
    }

    /**
     * <pre>
     * LoadAdapter loads a LoRA adapter on top of a base model without restarting the
     * service. Once loaded, the adapter is addressable by its name as a model.
     * </pre>
     */
    default void loadAdapter(com.viam.service.chatmodel.v1.Chatmodel.LoadAdapterRequest request,
        io.grpc.stub.StreamObserver<com.viam.service.chatmodel.v1.Chatmodel.LoadAdapterResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getLoadAdapterMethod(), responseObserver);
    }

    /**
     * <pre>
     * UnloadAdapter unloads a previously loaded LoRA adapter.
     * </pre>
     */
    default void unloadAdapter(com.viam.service.chatmodel.v1.Chatmodel.UnloadAdapterRequest request,
        io.grpc.stub.StreamObserver<com.viam.service.chatmodel.v1.Chatmodel.UnloadAdapterResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUnloadAdapterMethod(), responseObserver);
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
   * Base class for the server implementation of the service ChatModelService.
   * <pre>
   * ChatModelService declares the gRPC contract for a service that serves one or more
   * large language models: chat completion with tool calling, token counting, embeddings,
   * and hot-swappable LoRA adapters.
   * Request and response shapes deliberately mirror the OpenAI Chat Completions API so an
   * implementation that wraps an OpenAI-compatible server (vLLM, llama.cpp, Ollama, SGLang)
   * can be a thin pass-through.
   * </pre>
   */
  public static abstract class ChatModelServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return ChatModelServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service ChatModelService.
   * <pre>
   * ChatModelService declares the gRPC contract for a service that serves one or more
   * large language models: chat completion with tool calling, token counting, embeddings,
   * and hot-swappable LoRA adapters.
   * Request and response shapes deliberately mirror the OpenAI Chat Completions API so an
   * implementation that wraps an OpenAI-compatible server (vLLM, llama.cpp, Ollama, SGLang)
   * can be a thin pass-through.
   * </pre>
   */
  public static final class ChatModelServiceStub
      extends io.grpc.stub.AbstractAsyncStub<ChatModelServiceStub> {
    private ChatModelServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ChatModelServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ChatModelServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * Chat generates the next assistant message for a conversation. The reply is streamed
     * as a series of deltas; the final response carries the finish reason and token usage.
     * Clients that do not want streaming can concatenate the deltas.
     * </pre>
     */
    public void chat(com.viam.service.chatmodel.v1.Chatmodel.ChatRequest request,
        io.grpc.stub.StreamObserver<com.viam.service.chatmodel.v1.Chatmodel.ChatResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getChatMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListModels returns the models this service can serve, including loaded adapters.
     * </pre>
     */
    public void listModels(com.viam.service.chatmodel.v1.Chatmodel.ListModelsRequest request,
        io.grpc.stub.StreamObserver<com.viam.service.chatmodel.v1.Chatmodel.ListModelsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListModelsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * CountTokens returns how many prompt tokens the given conversation would use for a
     * model, after the model's chat template is applied. Agents use this to decide when to
     * compact a conversation.
     * </pre>
     */
    public void countTokens(com.viam.service.chatmodel.v1.Chatmodel.CountTokensRequest request,
        io.grpc.stub.StreamObserver<com.viam.service.chatmodel.v1.Chatmodel.CountTokensResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCountTokensMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Embed returns an embedding vector for each input text.
     * </pre>
     */
    public void embed(com.viam.service.chatmodel.v1.Chatmodel.EmbedRequest request,
        io.grpc.stub.StreamObserver<com.viam.service.chatmodel.v1.Chatmodel.EmbedResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getEmbedMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * LoadAdapter loads a LoRA adapter on top of a base model without restarting the
     * service. Once loaded, the adapter is addressable by its name as a model.
     * </pre>
     */
    public void loadAdapter(com.viam.service.chatmodel.v1.Chatmodel.LoadAdapterRequest request,
        io.grpc.stub.StreamObserver<com.viam.service.chatmodel.v1.Chatmodel.LoadAdapterResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getLoadAdapterMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * UnloadAdapter unloads a previously loaded LoRA adapter.
     * </pre>
     */
    public void unloadAdapter(com.viam.service.chatmodel.v1.Chatmodel.UnloadAdapterRequest request,
        io.grpc.stub.StreamObserver<com.viam.service.chatmodel.v1.Chatmodel.UnloadAdapterResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUnloadAdapterMethod(), getCallOptions()), request, responseObserver);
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
   * A stub to allow clients to do synchronous rpc calls to service ChatModelService.
   * <pre>
   * ChatModelService declares the gRPC contract for a service that serves one or more
   * large language models: chat completion with tool calling, token counting, embeddings,
   * and hot-swappable LoRA adapters.
   * Request and response shapes deliberately mirror the OpenAI Chat Completions API so an
   * implementation that wraps an OpenAI-compatible server (vLLM, llama.cpp, Ollama, SGLang)
   * can be a thin pass-through.
   * </pre>
   */
  public static final class ChatModelServiceBlockingV2Stub
      extends io.grpc.stub.AbstractBlockingStub<ChatModelServiceBlockingV2Stub> {
    private ChatModelServiceBlockingV2Stub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ChatModelServiceBlockingV2Stub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ChatModelServiceBlockingV2Stub(channel, callOptions);
    }

    /**
     * <pre>
     * Chat generates the next assistant message for a conversation. The reply is streamed
     * as a series of deltas; the final response carries the finish reason and token usage.
     * Clients that do not want streaming can concatenate the deltas.
     * </pre>
     */
    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
    public io.grpc.stub.BlockingClientCall<?, com.viam.service.chatmodel.v1.Chatmodel.ChatResponse>
        chat(com.viam.service.chatmodel.v1.Chatmodel.ChatRequest request) {
      return io.grpc.stub.ClientCalls.blockingV2ServerStreamingCall(
          getChannel(), getChatMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListModels returns the models this service can serve, including loaded adapters.
     * </pre>
     */
    public com.viam.service.chatmodel.v1.Chatmodel.ListModelsResponse listModels(com.viam.service.chatmodel.v1.Chatmodel.ListModelsRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getListModelsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CountTokens returns how many prompt tokens the given conversation would use for a
     * model, after the model's chat template is applied. Agents use this to decide when to
     * compact a conversation.
     * </pre>
     */
    public com.viam.service.chatmodel.v1.Chatmodel.CountTokensResponse countTokens(com.viam.service.chatmodel.v1.Chatmodel.CountTokensRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getCountTokensMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Embed returns an embedding vector for each input text.
     * </pre>
     */
    public com.viam.service.chatmodel.v1.Chatmodel.EmbedResponse embed(com.viam.service.chatmodel.v1.Chatmodel.EmbedRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getEmbedMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * LoadAdapter loads a LoRA adapter on top of a base model without restarting the
     * service. Once loaded, the adapter is addressable by its name as a model.
     * </pre>
     */
    public com.viam.service.chatmodel.v1.Chatmodel.LoadAdapterResponse loadAdapter(com.viam.service.chatmodel.v1.Chatmodel.LoadAdapterRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getLoadAdapterMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * UnloadAdapter unloads a previously loaded LoRA adapter.
     * </pre>
     */
    public com.viam.service.chatmodel.v1.Chatmodel.UnloadAdapterResponse unloadAdapter(com.viam.service.chatmodel.v1.Chatmodel.UnloadAdapterRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getUnloadAdapterMethod(), getCallOptions(), request);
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
   * A stub to allow clients to do limited synchronous rpc calls to service ChatModelService.
   * <pre>
   * ChatModelService declares the gRPC contract for a service that serves one or more
   * large language models: chat completion with tool calling, token counting, embeddings,
   * and hot-swappable LoRA adapters.
   * Request and response shapes deliberately mirror the OpenAI Chat Completions API so an
   * implementation that wraps an OpenAI-compatible server (vLLM, llama.cpp, Ollama, SGLang)
   * can be a thin pass-through.
   * </pre>
   */
  public static final class ChatModelServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<ChatModelServiceBlockingStub> {
    private ChatModelServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ChatModelServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ChatModelServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * Chat generates the next assistant message for a conversation. The reply is streamed
     * as a series of deltas; the final response carries the finish reason and token usage.
     * Clients that do not want streaming can concatenate the deltas.
     * </pre>
     */
    public java.util.Iterator<com.viam.service.chatmodel.v1.Chatmodel.ChatResponse> chat(
        com.viam.service.chatmodel.v1.Chatmodel.ChatRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getChatMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListModels returns the models this service can serve, including loaded adapters.
     * </pre>
     */
    public com.viam.service.chatmodel.v1.Chatmodel.ListModelsResponse listModels(com.viam.service.chatmodel.v1.Chatmodel.ListModelsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListModelsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CountTokens returns how many prompt tokens the given conversation would use for a
     * model, after the model's chat template is applied. Agents use this to decide when to
     * compact a conversation.
     * </pre>
     */
    public com.viam.service.chatmodel.v1.Chatmodel.CountTokensResponse countTokens(com.viam.service.chatmodel.v1.Chatmodel.CountTokensRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCountTokensMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Embed returns an embedding vector for each input text.
     * </pre>
     */
    public com.viam.service.chatmodel.v1.Chatmodel.EmbedResponse embed(com.viam.service.chatmodel.v1.Chatmodel.EmbedRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getEmbedMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * LoadAdapter loads a LoRA adapter on top of a base model without restarting the
     * service. Once loaded, the adapter is addressable by its name as a model.
     * </pre>
     */
    public com.viam.service.chatmodel.v1.Chatmodel.LoadAdapterResponse loadAdapter(com.viam.service.chatmodel.v1.Chatmodel.LoadAdapterRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getLoadAdapterMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * UnloadAdapter unloads a previously loaded LoRA adapter.
     * </pre>
     */
    public com.viam.service.chatmodel.v1.Chatmodel.UnloadAdapterResponse unloadAdapter(com.viam.service.chatmodel.v1.Chatmodel.UnloadAdapterRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUnloadAdapterMethod(), getCallOptions(), request);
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
   * A stub to allow clients to do ListenableFuture-style rpc calls to service ChatModelService.
   * <pre>
   * ChatModelService declares the gRPC contract for a service that serves one or more
   * large language models: chat completion with tool calling, token counting, embeddings,
   * and hot-swappable LoRA adapters.
   * Request and response shapes deliberately mirror the OpenAI Chat Completions API so an
   * implementation that wraps an OpenAI-compatible server (vLLM, llama.cpp, Ollama, SGLang)
   * can be a thin pass-through.
   * </pre>
   */
  public static final class ChatModelServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<ChatModelServiceFutureStub> {
    private ChatModelServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ChatModelServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ChatModelServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * ListModels returns the models this service can serve, including loaded adapters.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.viam.service.chatmodel.v1.Chatmodel.ListModelsResponse> listModels(
        com.viam.service.chatmodel.v1.Chatmodel.ListModelsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListModelsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * CountTokens returns how many prompt tokens the given conversation would use for a
     * model, after the model's chat template is applied. Agents use this to decide when to
     * compact a conversation.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.viam.service.chatmodel.v1.Chatmodel.CountTokensResponse> countTokens(
        com.viam.service.chatmodel.v1.Chatmodel.CountTokensRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCountTokensMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Embed returns an embedding vector for each input text.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.viam.service.chatmodel.v1.Chatmodel.EmbedResponse> embed(
        com.viam.service.chatmodel.v1.Chatmodel.EmbedRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getEmbedMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * LoadAdapter loads a LoRA adapter on top of a base model without restarting the
     * service. Once loaded, the adapter is addressable by its name as a model.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.viam.service.chatmodel.v1.Chatmodel.LoadAdapterResponse> loadAdapter(
        com.viam.service.chatmodel.v1.Chatmodel.LoadAdapterRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getLoadAdapterMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * UnloadAdapter unloads a previously loaded LoRA adapter.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.viam.service.chatmodel.v1.Chatmodel.UnloadAdapterResponse> unloadAdapter(
        com.viam.service.chatmodel.v1.Chatmodel.UnloadAdapterRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUnloadAdapterMethod(), getCallOptions()), request);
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

  private static final int METHODID_CHAT = 0;
  private static final int METHODID_LIST_MODELS = 1;
  private static final int METHODID_COUNT_TOKENS = 2;
  private static final int METHODID_EMBED = 3;
  private static final int METHODID_LOAD_ADAPTER = 4;
  private static final int METHODID_UNLOAD_ADAPTER = 5;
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
        case METHODID_CHAT:
          serviceImpl.chat((com.viam.service.chatmodel.v1.Chatmodel.ChatRequest) request,
              (io.grpc.stub.StreamObserver<com.viam.service.chatmodel.v1.Chatmodel.ChatResponse>) responseObserver);
          break;
        case METHODID_LIST_MODELS:
          serviceImpl.listModels((com.viam.service.chatmodel.v1.Chatmodel.ListModelsRequest) request,
              (io.grpc.stub.StreamObserver<com.viam.service.chatmodel.v1.Chatmodel.ListModelsResponse>) responseObserver);
          break;
        case METHODID_COUNT_TOKENS:
          serviceImpl.countTokens((com.viam.service.chatmodel.v1.Chatmodel.CountTokensRequest) request,
              (io.grpc.stub.StreamObserver<com.viam.service.chatmodel.v1.Chatmodel.CountTokensResponse>) responseObserver);
          break;
        case METHODID_EMBED:
          serviceImpl.embed((com.viam.service.chatmodel.v1.Chatmodel.EmbedRequest) request,
              (io.grpc.stub.StreamObserver<com.viam.service.chatmodel.v1.Chatmodel.EmbedResponse>) responseObserver);
          break;
        case METHODID_LOAD_ADAPTER:
          serviceImpl.loadAdapter((com.viam.service.chatmodel.v1.Chatmodel.LoadAdapterRequest) request,
              (io.grpc.stub.StreamObserver<com.viam.service.chatmodel.v1.Chatmodel.LoadAdapterResponse>) responseObserver);
          break;
        case METHODID_UNLOAD_ADAPTER:
          serviceImpl.unloadAdapter((com.viam.service.chatmodel.v1.Chatmodel.UnloadAdapterRequest) request,
              (io.grpc.stub.StreamObserver<com.viam.service.chatmodel.v1.Chatmodel.UnloadAdapterResponse>) responseObserver);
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
          getChatMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              com.viam.service.chatmodel.v1.Chatmodel.ChatRequest,
              com.viam.service.chatmodel.v1.Chatmodel.ChatResponse>(
                service, METHODID_CHAT)))
        .addMethod(
          getListModelsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.viam.service.chatmodel.v1.Chatmodel.ListModelsRequest,
              com.viam.service.chatmodel.v1.Chatmodel.ListModelsResponse>(
                service, METHODID_LIST_MODELS)))
        .addMethod(
          getCountTokensMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.viam.service.chatmodel.v1.Chatmodel.CountTokensRequest,
              com.viam.service.chatmodel.v1.Chatmodel.CountTokensResponse>(
                service, METHODID_COUNT_TOKENS)))
        .addMethod(
          getEmbedMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.viam.service.chatmodel.v1.Chatmodel.EmbedRequest,
              com.viam.service.chatmodel.v1.Chatmodel.EmbedResponse>(
                service, METHODID_EMBED)))
        .addMethod(
          getLoadAdapterMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.viam.service.chatmodel.v1.Chatmodel.LoadAdapterRequest,
              com.viam.service.chatmodel.v1.Chatmodel.LoadAdapterResponse>(
                service, METHODID_LOAD_ADAPTER)))
        .addMethod(
          getUnloadAdapterMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.viam.service.chatmodel.v1.Chatmodel.UnloadAdapterRequest,
              com.viam.service.chatmodel.v1.Chatmodel.UnloadAdapterResponse>(
                service, METHODID_UNLOAD_ADAPTER)))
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
      synchronized (ChatModelServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .addMethod(getChatMethod())
              .addMethod(getListModelsMethod())
              .addMethod(getCountTokensMethod())
              .addMethod(getEmbedMethod())
              .addMethod(getLoadAdapterMethod())
              .addMethod(getUnloadAdapterMethod())
              .addMethod(getDoCommandMethod())
              .addMethod(getGetStatusMethod())
              .build();
        }
      }
    }
    return result;
  }
}
