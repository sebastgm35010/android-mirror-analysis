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
public final class MetricsServiceV2Grpc {
    private static final int METHODID_CREATE_LOG_METRIC = 2;
    private static final int METHODID_DELETE_LOG_METRIC = 4;
    private static final int METHODID_GET_LOG_METRIC = 1;
    private static final int METHODID_LIST_LOG_METRICS = 0;
    private static final int METHODID_UPDATE_LOG_METRIC = 3;

    @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
    public static final MethodDescriptor<CreateLogMetricRequest, LogMetric> METHOD_CREATE_LOG_METRIC;

    @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
    public static final MethodDescriptor<DeleteLogMetricRequest, Empty> METHOD_DELETE_LOG_METRIC;

    @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
    public static final MethodDescriptor<GetLogMetricRequest, LogMetric> METHOD_GET_LOG_METRIC;

    @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
    public static final MethodDescriptor<ListLogMetricsRequest, ListLogMetricsResponse> METHOD_LIST_LOG_METRICS;

    @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
    public static final MethodDescriptor<UpdateLogMetricRequest, LogMetric> METHOD_UPDATE_LOG_METRIC;
    public static final String SERVICE_NAME = "google.logging.v2.MetricsServiceV2";
    private static volatile ServiceDescriptor serviceDescriptor;

    public static final class MetricsServiceV2BlockingStub extends AbstractStub<MetricsServiceV2BlockingStub> {
        public LogMetric createLogMetric(CreateLogMetricRequest createLogMetricRequest) {
            return (LogMetric) ClientCalls.blockingUnaryCall(getChannel(), MetricsServiceV2Grpc.METHOD_CREATE_LOG_METRIC, getCallOptions(), createLogMetricRequest);
        }

        public Empty deleteLogMetric(DeleteLogMetricRequest deleteLogMetricRequest) {
            return (Empty) ClientCalls.blockingUnaryCall(getChannel(), MetricsServiceV2Grpc.METHOD_DELETE_LOG_METRIC, getCallOptions(), deleteLogMetricRequest);
        }

        public LogMetric getLogMetric(GetLogMetricRequest getLogMetricRequest) {
            return (LogMetric) ClientCalls.blockingUnaryCall(getChannel(), MetricsServiceV2Grpc.METHOD_GET_LOG_METRIC, getCallOptions(), getLogMetricRequest);
        }

        public ListLogMetricsResponse listLogMetrics(ListLogMetricsRequest listLogMetricsRequest) {
            return (ListLogMetricsResponse) ClientCalls.blockingUnaryCall(getChannel(), MetricsServiceV2Grpc.METHOD_LIST_LOG_METRICS, getCallOptions(), listLogMetricsRequest);
        }

        public LogMetric updateLogMetric(UpdateLogMetricRequest updateLogMetricRequest) {
            return (LogMetric) ClientCalls.blockingUnaryCall(getChannel(), MetricsServiceV2Grpc.METHOD_UPDATE_LOG_METRIC, getCallOptions(), updateLogMetricRequest);
        }

        private MetricsServiceV2BlockingStub(Channel channel) {
            super(channel);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.grpc.stub.AbstractStub
        public MetricsServiceV2BlockingStub build(Channel channel, CallOptions callOptions) {
            return new MetricsServiceV2BlockingStub(channel, callOptions);
        }

        private MetricsServiceV2BlockingStub(Channel channel, CallOptions callOptions) {
            super(channel, callOptions);
        }
    }

    public static final class MetricsServiceV2FutureStub extends AbstractStub<MetricsServiceV2FutureStub> {
        public ListenableFuture<LogMetric> createLogMetric(CreateLogMetricRequest createLogMetricRequest) {
            return ClientCalls.futureUnaryCall(getChannel().newCall(MetricsServiceV2Grpc.METHOD_CREATE_LOG_METRIC, getCallOptions()), createLogMetricRequest);
        }

        public ListenableFuture<Empty> deleteLogMetric(DeleteLogMetricRequest deleteLogMetricRequest) {
            return ClientCalls.futureUnaryCall(getChannel().newCall(MetricsServiceV2Grpc.METHOD_DELETE_LOG_METRIC, getCallOptions()), deleteLogMetricRequest);
        }

        public ListenableFuture<LogMetric> getLogMetric(GetLogMetricRequest getLogMetricRequest) {
            return ClientCalls.futureUnaryCall(getChannel().newCall(MetricsServiceV2Grpc.METHOD_GET_LOG_METRIC, getCallOptions()), getLogMetricRequest);
        }

        public ListenableFuture<ListLogMetricsResponse> listLogMetrics(ListLogMetricsRequest listLogMetricsRequest) {
            return ClientCalls.futureUnaryCall(getChannel().newCall(MetricsServiceV2Grpc.METHOD_LIST_LOG_METRICS, getCallOptions()), listLogMetricsRequest);
        }

        public ListenableFuture<LogMetric> updateLogMetric(UpdateLogMetricRequest updateLogMetricRequest) {
            return ClientCalls.futureUnaryCall(getChannel().newCall(MetricsServiceV2Grpc.METHOD_UPDATE_LOG_METRIC, getCallOptions()), updateLogMetricRequest);
        }

        private MetricsServiceV2FutureStub(Channel channel) {
            super(channel);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.grpc.stub.AbstractStub
        public MetricsServiceV2FutureStub build(Channel channel, CallOptions callOptions) {
            return new MetricsServiceV2FutureStub(channel, callOptions);
        }

        private MetricsServiceV2FutureStub(Channel channel, CallOptions callOptions) {
            super(channel, callOptions);
        }
    }

    public static abstract class MetricsServiceV2ImplBase implements BindableService {
        @Override // io.grpc.BindableService
        public final ServerServiceDefinition bindService() {
            return ServerServiceDefinition.builder(MetricsServiceV2Grpc.getServiceDescriptor()).addMethod(MetricsServiceV2Grpc.METHOD_LIST_LOG_METRICS, ServerCalls.asyncUnaryCall(new MethodHandlers(this, 0))).addMethod(MetricsServiceV2Grpc.METHOD_GET_LOG_METRIC, ServerCalls.asyncUnaryCall(new MethodHandlers(this, 1))).addMethod(MetricsServiceV2Grpc.METHOD_CREATE_LOG_METRIC, ServerCalls.asyncUnaryCall(new MethodHandlers(this, 2))).addMethod(MetricsServiceV2Grpc.METHOD_UPDATE_LOG_METRIC, ServerCalls.asyncUnaryCall(new MethodHandlers(this, 3))).addMethod(MetricsServiceV2Grpc.METHOD_DELETE_LOG_METRIC, ServerCalls.asyncUnaryCall(new MethodHandlers(this, 4))).build();
        }

        public void createLogMetric(CreateLogMetricRequest createLogMetricRequest, StreamObserver<LogMetric> streamObserver) {
            ServerCalls.asyncUnimplementedUnaryCall(MetricsServiceV2Grpc.METHOD_CREATE_LOG_METRIC, streamObserver);
        }

        public void deleteLogMetric(DeleteLogMetricRequest deleteLogMetricRequest, StreamObserver<Empty> streamObserver) {
            ServerCalls.asyncUnimplementedUnaryCall(MetricsServiceV2Grpc.METHOD_DELETE_LOG_METRIC, streamObserver);
        }

        public void getLogMetric(GetLogMetricRequest getLogMetricRequest, StreamObserver<LogMetric> streamObserver) {
            ServerCalls.asyncUnimplementedUnaryCall(MetricsServiceV2Grpc.METHOD_GET_LOG_METRIC, streamObserver);
        }

        public void listLogMetrics(ListLogMetricsRequest listLogMetricsRequest, StreamObserver<ListLogMetricsResponse> streamObserver) {
            ServerCalls.asyncUnimplementedUnaryCall(MetricsServiceV2Grpc.METHOD_LIST_LOG_METRICS, streamObserver);
        }

        public void updateLogMetric(UpdateLogMetricRequest updateLogMetricRequest, StreamObserver<LogMetric> streamObserver) {
            ServerCalls.asyncUnimplementedUnaryCall(MetricsServiceV2Grpc.METHOD_UPDATE_LOG_METRIC, streamObserver);
        }
    }

    public static final class MetricsServiceV2Stub extends AbstractStub<MetricsServiceV2Stub> {
        public void createLogMetric(CreateLogMetricRequest createLogMetricRequest, StreamObserver<LogMetric> streamObserver) {
            ClientCalls.asyncUnaryCall(getChannel().newCall(MetricsServiceV2Grpc.METHOD_CREATE_LOG_METRIC, getCallOptions()), createLogMetricRequest, streamObserver);
        }

        public void deleteLogMetric(DeleteLogMetricRequest deleteLogMetricRequest, StreamObserver<Empty> streamObserver) {
            ClientCalls.asyncUnaryCall(getChannel().newCall(MetricsServiceV2Grpc.METHOD_DELETE_LOG_METRIC, getCallOptions()), deleteLogMetricRequest, streamObserver);
        }

        public void getLogMetric(GetLogMetricRequest getLogMetricRequest, StreamObserver<LogMetric> streamObserver) {
            ClientCalls.asyncUnaryCall(getChannel().newCall(MetricsServiceV2Grpc.METHOD_GET_LOG_METRIC, getCallOptions()), getLogMetricRequest, streamObserver);
        }

        public void listLogMetrics(ListLogMetricsRequest listLogMetricsRequest, StreamObserver<ListLogMetricsResponse> streamObserver) {
            ClientCalls.asyncUnaryCall(getChannel().newCall(MetricsServiceV2Grpc.METHOD_LIST_LOG_METRICS, getCallOptions()), listLogMetricsRequest, streamObserver);
        }

        public void updateLogMetric(UpdateLogMetricRequest updateLogMetricRequest, StreamObserver<LogMetric> streamObserver) {
            ClientCalls.asyncUnaryCall(getChannel().newCall(MetricsServiceV2Grpc.METHOD_UPDATE_LOG_METRIC, getCallOptions()), updateLogMetricRequest, streamObserver);
        }

        private MetricsServiceV2Stub(Channel channel) {
            super(channel);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.grpc.stub.AbstractStub
        public MetricsServiceV2Stub build(Channel channel, CallOptions callOptions) {
            return new MetricsServiceV2Stub(channel, callOptions);
        }

        private MetricsServiceV2Stub(Channel channel, CallOptions callOptions) {
            super(channel, callOptions);
        }
    }

    static {
        MethodDescriptor.Builder builderNewBuilder = MethodDescriptor.newBuilder();
        MethodDescriptor.MethodType methodType = MethodDescriptor.MethodType.UNARY;
        METHOD_LIST_LOG_METRICS = builderNewBuilder.setType(methodType).setFullMethodName(MethodDescriptor.generateFullMethodName(SERVICE_NAME, "ListLogMetrics")).setRequestMarshaller(ProtoLiteUtils.marshaller(ListLogMetricsRequest.getDefaultInstance())).setResponseMarshaller(ProtoLiteUtils.marshaller(ListLogMetricsResponse.getDefaultInstance())).build();
        METHOD_GET_LOG_METRIC = MethodDescriptor.newBuilder().setType(methodType).setFullMethodName(MethodDescriptor.generateFullMethodName(SERVICE_NAME, "GetLogMetric")).setRequestMarshaller(ProtoLiteUtils.marshaller(GetLogMetricRequest.getDefaultInstance())).setResponseMarshaller(ProtoLiteUtils.marshaller(LogMetric.getDefaultInstance())).build();
        METHOD_CREATE_LOG_METRIC = MethodDescriptor.newBuilder().setType(methodType).setFullMethodName(MethodDescriptor.generateFullMethodName(SERVICE_NAME, "CreateLogMetric")).setRequestMarshaller(ProtoLiteUtils.marshaller(CreateLogMetricRequest.getDefaultInstance())).setResponseMarshaller(ProtoLiteUtils.marshaller(LogMetric.getDefaultInstance())).build();
        METHOD_UPDATE_LOG_METRIC = MethodDescriptor.newBuilder().setType(methodType).setFullMethodName(MethodDescriptor.generateFullMethodName(SERVICE_NAME, "UpdateLogMetric")).setRequestMarshaller(ProtoLiteUtils.marshaller(UpdateLogMetricRequest.getDefaultInstance())).setResponseMarshaller(ProtoLiteUtils.marshaller(LogMetric.getDefaultInstance())).build();
        METHOD_DELETE_LOG_METRIC = MethodDescriptor.newBuilder().setType(methodType).setFullMethodName(MethodDescriptor.generateFullMethodName(SERVICE_NAME, "DeleteLogMetric")).setRequestMarshaller(ProtoLiteUtils.marshaller(DeleteLogMetricRequest.getDefaultInstance())).setResponseMarshaller(ProtoLiteUtils.marshaller(Empty.getDefaultInstance())).build();
    }

    private MetricsServiceV2Grpc() {
    }

    public static ServiceDescriptor getServiceDescriptor() {
        ServiceDescriptor serviceDescriptorBuild = serviceDescriptor;
        if (serviceDescriptorBuild == null) {
            synchronized (MetricsServiceV2Grpc.class) {
                try {
                    serviceDescriptorBuild = serviceDescriptor;
                    if (serviceDescriptorBuild == null) {
                        serviceDescriptorBuild = ServiceDescriptor.newBuilder(SERVICE_NAME).addMethod(METHOD_LIST_LOG_METRICS).addMethod(METHOD_GET_LOG_METRIC).addMethod(METHOD_CREATE_LOG_METRIC).addMethod(METHOD_UPDATE_LOG_METRIC).addMethod(METHOD_DELETE_LOG_METRIC).build();
                        serviceDescriptor = serviceDescriptorBuild;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return serviceDescriptorBuild;
    }

    public static MetricsServiceV2BlockingStub newBlockingStub(Channel channel) {
        return new MetricsServiceV2BlockingStub(channel);
    }

    public static MetricsServiceV2FutureStub newFutureStub(Channel channel) {
        return new MetricsServiceV2FutureStub(channel);
    }

    public static MetricsServiceV2Stub newStub(Channel channel) {
        return new MetricsServiceV2Stub(channel);
    }

    private static final class MethodHandlers<Req, Resp> implements ServerCalls.UnaryMethod<Req, Resp>, ServerCalls.ServerStreamingMethod<Req, Resp>, ServerCalls.ClientStreamingMethod<Req, Resp>, ServerCalls.BidiStreamingMethod<Req, Resp> {
        private final int methodId;
        private final MetricsServiceV2ImplBase serviceImpl;

        MethodHandlers(MetricsServiceV2ImplBase metricsServiceV2ImplBase, int i7) {
            this.serviceImpl = metricsServiceV2ImplBase;
            this.methodId = i7;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.grpc.stub.ServerCalls.UnaryRequestMethod
        public void invoke(Req req, StreamObserver<Resp> streamObserver) {
            int i7 = this.methodId;
            if (i7 == 0) {
                this.serviceImpl.listLogMetrics((ListLogMetricsRequest) req, streamObserver);
                return;
            }
            if (i7 == 1) {
                this.serviceImpl.getLogMetric((GetLogMetricRequest) req, streamObserver);
                return;
            }
            if (i7 == 2) {
                this.serviceImpl.createLogMetric((CreateLogMetricRequest) req, streamObserver);
            } else if (i7 == 3) {
                this.serviceImpl.updateLogMetric((UpdateLogMetricRequest) req, streamObserver);
            } else {
                if (i7 != 4) {
                    throw new AssertionError();
                }
                this.serviceImpl.deleteLogMetric((DeleteLogMetricRequest) req, streamObserver);
            }
        }

        @Override // io.grpc.stub.ServerCalls.StreamingRequestMethod
        public StreamObserver<Req> invoke(StreamObserver<Resp> streamObserver) {
            throw new AssertionError();
        }
    }
}
