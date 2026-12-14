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
public final class LoggingServiceV2Grpc {
    private static final int METHODID_DELETE_LOG = 0;
    private static final int METHODID_LIST_LOG_ENTRIES = 2;
    private static final int METHODID_LIST_MONITORED_RESOURCE_DESCRIPTORS = 3;
    private static final int METHODID_WRITE_LOG_ENTRIES = 1;

    @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
    public static final MethodDescriptor<DeleteLogRequest, Empty> METHOD_DELETE_LOG;

    @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
    public static final MethodDescriptor<ListLogEntriesRequest, ListLogEntriesResponse> METHOD_LIST_LOG_ENTRIES;

    @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
    public static final MethodDescriptor<ListMonitoredResourceDescriptorsRequest, ListMonitoredResourceDescriptorsResponse> METHOD_LIST_MONITORED_RESOURCE_DESCRIPTORS;

    @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
    public static final MethodDescriptor<WriteLogEntriesRequest, WriteLogEntriesResponse> METHOD_WRITE_LOG_ENTRIES;
    public static final String SERVICE_NAME = "google.logging.v2.LoggingServiceV2";
    private static volatile ServiceDescriptor serviceDescriptor;

    public static final class LoggingServiceV2BlockingStub extends AbstractStub<LoggingServiceV2BlockingStub> {
        public Empty deleteLog(DeleteLogRequest deleteLogRequest) {
            return (Empty) ClientCalls.blockingUnaryCall(getChannel(), LoggingServiceV2Grpc.METHOD_DELETE_LOG, getCallOptions(), deleteLogRequest);
        }

        public ListLogEntriesResponse listLogEntries(ListLogEntriesRequest listLogEntriesRequest) {
            return (ListLogEntriesResponse) ClientCalls.blockingUnaryCall(getChannel(), LoggingServiceV2Grpc.METHOD_LIST_LOG_ENTRIES, getCallOptions(), listLogEntriesRequest);
        }

        public ListMonitoredResourceDescriptorsResponse listMonitoredResourceDescriptors(ListMonitoredResourceDescriptorsRequest listMonitoredResourceDescriptorsRequest) {
            return (ListMonitoredResourceDescriptorsResponse) ClientCalls.blockingUnaryCall(getChannel(), LoggingServiceV2Grpc.METHOD_LIST_MONITORED_RESOURCE_DESCRIPTORS, getCallOptions(), listMonitoredResourceDescriptorsRequest);
        }

        public WriteLogEntriesResponse writeLogEntries(WriteLogEntriesRequest writeLogEntriesRequest) {
            return (WriteLogEntriesResponse) ClientCalls.blockingUnaryCall(getChannel(), LoggingServiceV2Grpc.METHOD_WRITE_LOG_ENTRIES, getCallOptions(), writeLogEntriesRequest);
        }

        private LoggingServiceV2BlockingStub(Channel channel) {
            super(channel);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.grpc.stub.AbstractStub
        public LoggingServiceV2BlockingStub build(Channel channel, CallOptions callOptions) {
            return new LoggingServiceV2BlockingStub(channel, callOptions);
        }

        private LoggingServiceV2BlockingStub(Channel channel, CallOptions callOptions) {
            super(channel, callOptions);
        }
    }

    public static final class LoggingServiceV2FutureStub extends AbstractStub<LoggingServiceV2FutureStub> {
        public ListenableFuture<Empty> deleteLog(DeleteLogRequest deleteLogRequest) {
            return ClientCalls.futureUnaryCall(getChannel().newCall(LoggingServiceV2Grpc.METHOD_DELETE_LOG, getCallOptions()), deleteLogRequest);
        }

        public ListenableFuture<ListLogEntriesResponse> listLogEntries(ListLogEntriesRequest listLogEntriesRequest) {
            return ClientCalls.futureUnaryCall(getChannel().newCall(LoggingServiceV2Grpc.METHOD_LIST_LOG_ENTRIES, getCallOptions()), listLogEntriesRequest);
        }

        public ListenableFuture<ListMonitoredResourceDescriptorsResponse> listMonitoredResourceDescriptors(ListMonitoredResourceDescriptorsRequest listMonitoredResourceDescriptorsRequest) {
            return ClientCalls.futureUnaryCall(getChannel().newCall(LoggingServiceV2Grpc.METHOD_LIST_MONITORED_RESOURCE_DESCRIPTORS, getCallOptions()), listMonitoredResourceDescriptorsRequest);
        }

        public ListenableFuture<WriteLogEntriesResponse> writeLogEntries(WriteLogEntriesRequest writeLogEntriesRequest) {
            return ClientCalls.futureUnaryCall(getChannel().newCall(LoggingServiceV2Grpc.METHOD_WRITE_LOG_ENTRIES, getCallOptions()), writeLogEntriesRequest);
        }

        private LoggingServiceV2FutureStub(Channel channel) {
            super(channel);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.grpc.stub.AbstractStub
        public LoggingServiceV2FutureStub build(Channel channel, CallOptions callOptions) {
            return new LoggingServiceV2FutureStub(channel, callOptions);
        }

        private LoggingServiceV2FutureStub(Channel channel, CallOptions callOptions) {
            super(channel, callOptions);
        }
    }

    public static abstract class LoggingServiceV2ImplBase implements BindableService {
        @Override // io.grpc.BindableService
        public final ServerServiceDefinition bindService() {
            return ServerServiceDefinition.builder(LoggingServiceV2Grpc.getServiceDescriptor()).addMethod(LoggingServiceV2Grpc.METHOD_DELETE_LOG, ServerCalls.asyncUnaryCall(new MethodHandlers(this, 0))).addMethod(LoggingServiceV2Grpc.METHOD_WRITE_LOG_ENTRIES, ServerCalls.asyncUnaryCall(new MethodHandlers(this, 1))).addMethod(LoggingServiceV2Grpc.METHOD_LIST_LOG_ENTRIES, ServerCalls.asyncUnaryCall(new MethodHandlers(this, 2))).addMethod(LoggingServiceV2Grpc.METHOD_LIST_MONITORED_RESOURCE_DESCRIPTORS, ServerCalls.asyncUnaryCall(new MethodHandlers(this, 3))).build();
        }

        public void deleteLog(DeleteLogRequest deleteLogRequest, StreamObserver<Empty> streamObserver) {
            ServerCalls.asyncUnimplementedUnaryCall(LoggingServiceV2Grpc.METHOD_DELETE_LOG, streamObserver);
        }

        public void listLogEntries(ListLogEntriesRequest listLogEntriesRequest, StreamObserver<ListLogEntriesResponse> streamObserver) {
            ServerCalls.asyncUnimplementedUnaryCall(LoggingServiceV2Grpc.METHOD_LIST_LOG_ENTRIES, streamObserver);
        }

        public void listMonitoredResourceDescriptors(ListMonitoredResourceDescriptorsRequest listMonitoredResourceDescriptorsRequest, StreamObserver<ListMonitoredResourceDescriptorsResponse> streamObserver) {
            ServerCalls.asyncUnimplementedUnaryCall(LoggingServiceV2Grpc.METHOD_LIST_MONITORED_RESOURCE_DESCRIPTORS, streamObserver);
        }

        public void writeLogEntries(WriteLogEntriesRequest writeLogEntriesRequest, StreamObserver<WriteLogEntriesResponse> streamObserver) {
            ServerCalls.asyncUnimplementedUnaryCall(LoggingServiceV2Grpc.METHOD_WRITE_LOG_ENTRIES, streamObserver);
        }
    }

    public static final class LoggingServiceV2Stub extends AbstractStub<LoggingServiceV2Stub> {
        public void deleteLog(DeleteLogRequest deleteLogRequest, StreamObserver<Empty> streamObserver) {
            ClientCalls.asyncUnaryCall(getChannel().newCall(LoggingServiceV2Grpc.METHOD_DELETE_LOG, getCallOptions()), deleteLogRequest, streamObserver);
        }

        public void listLogEntries(ListLogEntriesRequest listLogEntriesRequest, StreamObserver<ListLogEntriesResponse> streamObserver) {
            ClientCalls.asyncUnaryCall(getChannel().newCall(LoggingServiceV2Grpc.METHOD_LIST_LOG_ENTRIES, getCallOptions()), listLogEntriesRequest, streamObserver);
        }

        public void listMonitoredResourceDescriptors(ListMonitoredResourceDescriptorsRequest listMonitoredResourceDescriptorsRequest, StreamObserver<ListMonitoredResourceDescriptorsResponse> streamObserver) {
            ClientCalls.asyncUnaryCall(getChannel().newCall(LoggingServiceV2Grpc.METHOD_LIST_MONITORED_RESOURCE_DESCRIPTORS, getCallOptions()), listMonitoredResourceDescriptorsRequest, streamObserver);
        }

        public void writeLogEntries(WriteLogEntriesRequest writeLogEntriesRequest, StreamObserver<WriteLogEntriesResponse> streamObserver) {
            ClientCalls.asyncUnaryCall(getChannel().newCall(LoggingServiceV2Grpc.METHOD_WRITE_LOG_ENTRIES, getCallOptions()), writeLogEntriesRequest, streamObserver);
        }

        private LoggingServiceV2Stub(Channel channel) {
            super(channel);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.grpc.stub.AbstractStub
        public LoggingServiceV2Stub build(Channel channel, CallOptions callOptions) {
            return new LoggingServiceV2Stub(channel, callOptions);
        }

        private LoggingServiceV2Stub(Channel channel, CallOptions callOptions) {
            super(channel, callOptions);
        }
    }

    static {
        MethodDescriptor.Builder builderNewBuilder = MethodDescriptor.newBuilder();
        MethodDescriptor.MethodType methodType = MethodDescriptor.MethodType.UNARY;
        METHOD_DELETE_LOG = builderNewBuilder.setType(methodType).setFullMethodName(MethodDescriptor.generateFullMethodName(SERVICE_NAME, "DeleteLog")).setRequestMarshaller(ProtoLiteUtils.marshaller(DeleteLogRequest.getDefaultInstance())).setResponseMarshaller(ProtoLiteUtils.marshaller(Empty.getDefaultInstance())).build();
        METHOD_WRITE_LOG_ENTRIES = MethodDescriptor.newBuilder().setType(methodType).setFullMethodName(MethodDescriptor.generateFullMethodName(SERVICE_NAME, "WriteLogEntries")).setRequestMarshaller(ProtoLiteUtils.marshaller(WriteLogEntriesRequest.getDefaultInstance())).setResponseMarshaller(ProtoLiteUtils.marshaller(WriteLogEntriesResponse.getDefaultInstance())).build();
        METHOD_LIST_LOG_ENTRIES = MethodDescriptor.newBuilder().setType(methodType).setFullMethodName(MethodDescriptor.generateFullMethodName(SERVICE_NAME, "ListLogEntries")).setRequestMarshaller(ProtoLiteUtils.marshaller(ListLogEntriesRequest.getDefaultInstance())).setResponseMarshaller(ProtoLiteUtils.marshaller(ListLogEntriesResponse.getDefaultInstance())).build();
        METHOD_LIST_MONITORED_RESOURCE_DESCRIPTORS = MethodDescriptor.newBuilder().setType(methodType).setFullMethodName(MethodDescriptor.generateFullMethodName(SERVICE_NAME, "ListMonitoredResourceDescriptors")).setRequestMarshaller(ProtoLiteUtils.marshaller(ListMonitoredResourceDescriptorsRequest.getDefaultInstance())).setResponseMarshaller(ProtoLiteUtils.marshaller(ListMonitoredResourceDescriptorsResponse.getDefaultInstance())).build();
    }

    private LoggingServiceV2Grpc() {
    }

    public static ServiceDescriptor getServiceDescriptor() {
        ServiceDescriptor serviceDescriptorBuild = serviceDescriptor;
        if (serviceDescriptorBuild == null) {
            synchronized (LoggingServiceV2Grpc.class) {
                try {
                    serviceDescriptorBuild = serviceDescriptor;
                    if (serviceDescriptorBuild == null) {
                        serviceDescriptorBuild = ServiceDescriptor.newBuilder(SERVICE_NAME).addMethod(METHOD_DELETE_LOG).addMethod(METHOD_WRITE_LOG_ENTRIES).addMethod(METHOD_LIST_LOG_ENTRIES).addMethod(METHOD_LIST_MONITORED_RESOURCE_DESCRIPTORS).build();
                        serviceDescriptor = serviceDescriptorBuild;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return serviceDescriptorBuild;
    }

    public static LoggingServiceV2BlockingStub newBlockingStub(Channel channel) {
        return new LoggingServiceV2BlockingStub(channel);
    }

    public static LoggingServiceV2FutureStub newFutureStub(Channel channel) {
        return new LoggingServiceV2FutureStub(channel);
    }

    public static LoggingServiceV2Stub newStub(Channel channel) {
        return new LoggingServiceV2Stub(channel);
    }

    private static final class MethodHandlers<Req, Resp> implements ServerCalls.UnaryMethod<Req, Resp>, ServerCalls.ServerStreamingMethod<Req, Resp>, ServerCalls.ClientStreamingMethod<Req, Resp>, ServerCalls.BidiStreamingMethod<Req, Resp> {
        private final int methodId;
        private final LoggingServiceV2ImplBase serviceImpl;

        MethodHandlers(LoggingServiceV2ImplBase loggingServiceV2ImplBase, int i7) {
            this.serviceImpl = loggingServiceV2ImplBase;
            this.methodId = i7;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.grpc.stub.ServerCalls.UnaryRequestMethod
        public void invoke(Req req, StreamObserver<Resp> streamObserver) {
            int i7 = this.methodId;
            if (i7 == 0) {
                this.serviceImpl.deleteLog((DeleteLogRequest) req, streamObserver);
                return;
            }
            if (i7 == 1) {
                this.serviceImpl.writeLogEntries((WriteLogEntriesRequest) req, streamObserver);
            } else if (i7 == 2) {
                this.serviceImpl.listLogEntries((ListLogEntriesRequest) req, streamObserver);
            } else {
                if (i7 != 3) {
                    throw new AssertionError();
                }
                this.serviceImpl.listMonitoredResourceDescriptors((ListMonitoredResourceDescriptorsRequest) req, streamObserver);
            }
        }

        @Override // io.grpc.stub.ServerCalls.StreamingRequestMethod
        public StreamObserver<Req> invoke(StreamObserver<Resp> streamObserver) {
            throw new AssertionError();
        }
    }
}
