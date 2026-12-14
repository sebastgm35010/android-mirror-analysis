package com.google.logging.v2;

import com.google.common.util.concurrent.ListenableFuture;
import com.google.protobuf.Empty;
import io.grpc.BindableService;
import io.grpc.CallOptions;
import io.grpc.Channel;
import io.grpc.ExperimentalApi;
import io.grpc.MethodDescriptor;
import io.grpc.ServerServiceDefinition;
import io.grpc.ServiceDescriptor;
import io.grpc.protobuf.lite.ProtoLiteUtils;
import io.grpc.stub.AbstractStub;
import io.grpc.stub.ClientCalls;
import io.grpc.stub.ServerCalls;
import io.grpc.stub.StreamObserver;

/* JADX INFO: loaded from: classes5.dex */
public final class ConfigServiceV2Grpc {
    private static final int METHODID_CREATE_SINK = 2;
    private static final int METHODID_DELETE_SINK = 4;
    private static final int METHODID_GET_SINK = 1;
    private static final int METHODID_LIST_SINKS = 0;
    private static final int METHODID_UPDATE_SINK = 3;

    @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
    public static final MethodDescriptor<CreateSinkRequest, LogSink> METHOD_CREATE_SINK;

    @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
    public static final MethodDescriptor<DeleteSinkRequest, Empty> METHOD_DELETE_SINK;

    @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
    public static final MethodDescriptor<GetSinkRequest, LogSink> METHOD_GET_SINK;

    @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
    public static final MethodDescriptor<ListSinksRequest, ListSinksResponse> METHOD_LIST_SINKS;

    @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
    public static final MethodDescriptor<UpdateSinkRequest, LogSink> METHOD_UPDATE_SINK;
    public static final String SERVICE_NAME = "google.logging.v2.ConfigServiceV2";
    private static volatile ServiceDescriptor serviceDescriptor;

    public static final class ConfigServiceV2BlockingStub extends AbstractStub<ConfigServiceV2BlockingStub> {
        public LogSink createSink(CreateSinkRequest createSinkRequest) {
            return (LogSink) ClientCalls.blockingUnaryCall(getChannel(), ConfigServiceV2Grpc.METHOD_CREATE_SINK, getCallOptions(), createSinkRequest);
        }

        public Empty deleteSink(DeleteSinkRequest deleteSinkRequest) {
            return (Empty) ClientCalls.blockingUnaryCall(getChannel(), ConfigServiceV2Grpc.METHOD_DELETE_SINK, getCallOptions(), deleteSinkRequest);
        }

        public LogSink getSink(GetSinkRequest getSinkRequest) {
            return (LogSink) ClientCalls.blockingUnaryCall(getChannel(), ConfigServiceV2Grpc.METHOD_GET_SINK, getCallOptions(), getSinkRequest);
        }

        public ListSinksResponse listSinks(ListSinksRequest listSinksRequest) {
            return (ListSinksResponse) ClientCalls.blockingUnaryCall(getChannel(), ConfigServiceV2Grpc.METHOD_LIST_SINKS, getCallOptions(), listSinksRequest);
        }

        public LogSink updateSink(UpdateSinkRequest updateSinkRequest) {
            return (LogSink) ClientCalls.blockingUnaryCall(getChannel(), ConfigServiceV2Grpc.METHOD_UPDATE_SINK, getCallOptions(), updateSinkRequest);
        }

        private ConfigServiceV2BlockingStub(Channel channel) {
            super(channel);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.grpc.stub.AbstractStub
        public ConfigServiceV2BlockingStub build(Channel channel, CallOptions callOptions) {
            return new ConfigServiceV2BlockingStub(channel, callOptions);
        }

        private ConfigServiceV2BlockingStub(Channel channel, CallOptions callOptions) {
            super(channel, callOptions);
        }
    }

    public static final class ConfigServiceV2FutureStub extends AbstractStub<ConfigServiceV2FutureStub> {
        public ListenableFuture<LogSink> createSink(CreateSinkRequest createSinkRequest) {
            return ClientCalls.futureUnaryCall(getChannel().newCall(ConfigServiceV2Grpc.METHOD_CREATE_SINK, getCallOptions()), createSinkRequest);
        }

        public ListenableFuture<Empty> deleteSink(DeleteSinkRequest deleteSinkRequest) {
            return ClientCalls.futureUnaryCall(getChannel().newCall(ConfigServiceV2Grpc.METHOD_DELETE_SINK, getCallOptions()), deleteSinkRequest);
        }

        public ListenableFuture<LogSink> getSink(GetSinkRequest getSinkRequest) {
            return ClientCalls.futureUnaryCall(getChannel().newCall(ConfigServiceV2Grpc.METHOD_GET_SINK, getCallOptions()), getSinkRequest);
        }

        public ListenableFuture<ListSinksResponse> listSinks(ListSinksRequest listSinksRequest) {
            return ClientCalls.futureUnaryCall(getChannel().newCall(ConfigServiceV2Grpc.METHOD_LIST_SINKS, getCallOptions()), listSinksRequest);
        }

        public ListenableFuture<LogSink> updateSink(UpdateSinkRequest updateSinkRequest) {
            return ClientCalls.futureUnaryCall(getChannel().newCall(ConfigServiceV2Grpc.METHOD_UPDATE_SINK, getCallOptions()), updateSinkRequest);
        }

        private ConfigServiceV2FutureStub(Channel channel) {
            super(channel);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.grpc.stub.AbstractStub
        public ConfigServiceV2FutureStub build(Channel channel, CallOptions callOptions) {
            return new ConfigServiceV2FutureStub(channel, callOptions);
        }

        private ConfigServiceV2FutureStub(Channel channel, CallOptions callOptions) {
            super(channel, callOptions);
        }
    }

    public static abstract class ConfigServiceV2ImplBase implements BindableService {
        @Override // io.grpc.BindableService
        public final ServerServiceDefinition bindService() {
            return ServerServiceDefinition.builder(ConfigServiceV2Grpc.getServiceDescriptor()).addMethod(ConfigServiceV2Grpc.METHOD_LIST_SINKS, ServerCalls.asyncUnaryCall(new MethodHandlers(this, 0))).addMethod(ConfigServiceV2Grpc.METHOD_GET_SINK, ServerCalls.asyncUnaryCall(new MethodHandlers(this, 1))).addMethod(ConfigServiceV2Grpc.METHOD_CREATE_SINK, ServerCalls.asyncUnaryCall(new MethodHandlers(this, 2))).addMethod(ConfigServiceV2Grpc.METHOD_UPDATE_SINK, ServerCalls.asyncUnaryCall(new MethodHandlers(this, 3))).addMethod(ConfigServiceV2Grpc.METHOD_DELETE_SINK, ServerCalls.asyncUnaryCall(new MethodHandlers(this, 4))).build();
        }

        public void createSink(CreateSinkRequest createSinkRequest, StreamObserver<LogSink> streamObserver) {
            ServerCalls.asyncUnimplementedUnaryCall(ConfigServiceV2Grpc.METHOD_CREATE_SINK, streamObserver);
        }

        public void deleteSink(DeleteSinkRequest deleteSinkRequest, StreamObserver<Empty> streamObserver) {
            ServerCalls.asyncUnimplementedUnaryCall(ConfigServiceV2Grpc.METHOD_DELETE_SINK, streamObserver);
        }

        public void getSink(GetSinkRequest getSinkRequest, StreamObserver<LogSink> streamObserver) {
            ServerCalls.asyncUnimplementedUnaryCall(ConfigServiceV2Grpc.METHOD_GET_SINK, streamObserver);
        }

        public void listSinks(ListSinksRequest listSinksRequest, StreamObserver<ListSinksResponse> streamObserver) {
            ServerCalls.asyncUnimplementedUnaryCall(ConfigServiceV2Grpc.METHOD_LIST_SINKS, streamObserver);
        }

        public void updateSink(UpdateSinkRequest updateSinkRequest, StreamObserver<LogSink> streamObserver) {
            ServerCalls.asyncUnimplementedUnaryCall(ConfigServiceV2Grpc.METHOD_UPDATE_SINK, streamObserver);
        }
    }

    public static final class ConfigServiceV2Stub extends AbstractStub<ConfigServiceV2Stub> {
        public void createSink(CreateSinkRequest createSinkRequest, StreamObserver<LogSink> streamObserver) {
            ClientCalls.asyncUnaryCall(getChannel().newCall(ConfigServiceV2Grpc.METHOD_CREATE_SINK, getCallOptions()), createSinkRequest, streamObserver);
        }

        public void deleteSink(DeleteSinkRequest deleteSinkRequest, StreamObserver<Empty> streamObserver) {
            ClientCalls.asyncUnaryCall(getChannel().newCall(ConfigServiceV2Grpc.METHOD_DELETE_SINK, getCallOptions()), deleteSinkRequest, streamObserver);
        }

        public void getSink(GetSinkRequest getSinkRequest, StreamObserver<LogSink> streamObserver) {
            ClientCalls.asyncUnaryCall(getChannel().newCall(ConfigServiceV2Grpc.METHOD_GET_SINK, getCallOptions()), getSinkRequest, streamObserver);
        }

        public void listSinks(ListSinksRequest listSinksRequest, StreamObserver<ListSinksResponse> streamObserver) {
            ClientCalls.asyncUnaryCall(getChannel().newCall(ConfigServiceV2Grpc.METHOD_LIST_SINKS, getCallOptions()), listSinksRequest, streamObserver);
        }

        public void updateSink(UpdateSinkRequest updateSinkRequest, StreamObserver<LogSink> streamObserver) {
            ClientCalls.asyncUnaryCall(getChannel().newCall(ConfigServiceV2Grpc.METHOD_UPDATE_SINK, getCallOptions()), updateSinkRequest, streamObserver);
        }

        private ConfigServiceV2Stub(Channel channel) {
            super(channel);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.grpc.stub.AbstractStub
        public ConfigServiceV2Stub build(Channel channel, CallOptions callOptions) {
            return new ConfigServiceV2Stub(channel, callOptions);
        }

        private ConfigServiceV2Stub(Channel channel, CallOptions callOptions) {
            super(channel, callOptions);
        }
    }

    static {
        MethodDescriptor.Builder builderNewBuilder = MethodDescriptor.newBuilder();
        MethodDescriptor.MethodType methodType = MethodDescriptor.MethodType.UNARY;
        METHOD_LIST_SINKS = builderNewBuilder.setType(methodType).setFullMethodName(MethodDescriptor.generateFullMethodName(SERVICE_NAME, "ListSinks")).setRequestMarshaller(ProtoLiteUtils.marshaller(ListSinksRequest.getDefaultInstance())).setResponseMarshaller(ProtoLiteUtils.marshaller(ListSinksResponse.getDefaultInstance())).build();
        METHOD_GET_SINK = MethodDescriptor.newBuilder().setType(methodType).setFullMethodName(MethodDescriptor.generateFullMethodName(SERVICE_NAME, "GetSink")).setRequestMarshaller(ProtoLiteUtils.marshaller(GetSinkRequest.getDefaultInstance())).setResponseMarshaller(ProtoLiteUtils.marshaller(LogSink.getDefaultInstance())).build();
        METHOD_CREATE_SINK = MethodDescriptor.newBuilder().setType(methodType).setFullMethodName(MethodDescriptor.generateFullMethodName(SERVICE_NAME, "CreateSink")).setRequestMarshaller(ProtoLiteUtils.marshaller(CreateSinkRequest.getDefaultInstance())).setResponseMarshaller(ProtoLiteUtils.marshaller(LogSink.getDefaultInstance())).build();
        METHOD_UPDATE_SINK = MethodDescriptor.newBuilder().setType(methodType).setFullMethodName(MethodDescriptor.generateFullMethodName(SERVICE_NAME, "UpdateSink")).setRequestMarshaller(ProtoLiteUtils.marshaller(UpdateSinkRequest.getDefaultInstance())).setResponseMarshaller(ProtoLiteUtils.marshaller(LogSink.getDefaultInstance())).build();
        METHOD_DELETE_SINK = MethodDescriptor.newBuilder().setType(methodType).setFullMethodName(MethodDescriptor.generateFullMethodName(SERVICE_NAME, "DeleteSink")).setRequestMarshaller(ProtoLiteUtils.marshaller(DeleteSinkRequest.getDefaultInstance())).setResponseMarshaller(ProtoLiteUtils.marshaller(Empty.getDefaultInstance())).build();
    }

    private ConfigServiceV2Grpc() {
    }

    public static ServiceDescriptor getServiceDescriptor() {
        ServiceDescriptor serviceDescriptorBuild = serviceDescriptor;
        if (serviceDescriptorBuild == null) {
            synchronized (ConfigServiceV2Grpc.class) {
                try {
                    serviceDescriptorBuild = serviceDescriptor;
                    if (serviceDescriptorBuild == null) {
                        serviceDescriptorBuild = ServiceDescriptor.newBuilder(SERVICE_NAME).addMethod(METHOD_LIST_SINKS).addMethod(METHOD_GET_SINK).addMethod(METHOD_CREATE_SINK).addMethod(METHOD_UPDATE_SINK).addMethod(METHOD_DELETE_SINK).build();
                        serviceDescriptor = serviceDescriptorBuild;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return serviceDescriptorBuild;
    }

    public static ConfigServiceV2BlockingStub newBlockingStub(Channel channel) {
        return new ConfigServiceV2BlockingStub(channel);
    }

    public static ConfigServiceV2FutureStub newFutureStub(Channel channel) {
        return new ConfigServiceV2FutureStub(channel);
    }

    public static ConfigServiceV2Stub newStub(Channel channel) {
        return new ConfigServiceV2Stub(channel);
    }

    private static final class MethodHandlers<Req, Resp> implements ServerCalls.UnaryMethod<Req, Resp>, ServerCalls.ServerStreamingMethod<Req, Resp>, ServerCalls.ClientStreamingMethod<Req, Resp>, ServerCalls.BidiStreamingMethod<Req, Resp> {
        private final int methodId;
        private final ConfigServiceV2ImplBase serviceImpl;

        MethodHandlers(ConfigServiceV2ImplBase configServiceV2ImplBase, int i7) {
            this.serviceImpl = configServiceV2ImplBase;
            this.methodId = i7;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.grpc.stub.ServerCalls.UnaryRequestMethod
        public void invoke(Req req, StreamObserver<Resp> streamObserver) {
            int i7 = this.methodId;
            if (i7 == 0) {
                this.serviceImpl.listSinks((ListSinksRequest) req, streamObserver);
                return;
            }
            if (i7 == 1) {
                this.serviceImpl.getSink((GetSinkRequest) req, streamObserver);
                return;
            }
            if (i7 == 2) {
                this.serviceImpl.createSink((CreateSinkRequest) req, streamObserver);
            } else if (i7 == 3) {
                this.serviceImpl.updateSink((UpdateSinkRequest) req, streamObserver);
            } else {
                if (i7 != 4) {
                    throw new AssertionError();
                }
                this.serviceImpl.deleteSink((DeleteSinkRequest) req, streamObserver);
            }
        }

        @Override // io.grpc.stub.ServerCalls.StreamingRequestMethod
        public StreamObserver<Req> invoke(StreamObserver<Resp> streamObserver) {
            throw new AssertionError();
        }
    }
}
