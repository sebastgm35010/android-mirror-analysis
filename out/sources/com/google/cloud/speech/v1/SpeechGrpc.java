package com.google.cloud.speech.v1;

import com.google.common.util.concurrent.ListenableFuture;
import com.google.longrunning.Operation;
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
public final class SpeechGrpc {
    private static final int METHODID_LONG_RUNNING_RECOGNIZE = 1;
    private static final int METHODID_RECOGNIZE = 0;
    private static final int METHODID_STREAMING_RECOGNIZE = 2;

    @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
    public static final MethodDescriptor<LongRunningRecognizeRequest, Operation> METHOD_LONG_RUNNING_RECOGNIZE;

    @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
    public static final MethodDescriptor<RecognizeRequest, RecognizeResponse> METHOD_RECOGNIZE;

    @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
    public static final MethodDescriptor<StreamingRecognizeRequest, StreamingRecognizeResponse> METHOD_STREAMING_RECOGNIZE;
    public static final String SERVICE_NAME = "google.cloud.speech.v1.Speech";
    private static volatile ServiceDescriptor serviceDescriptor;

    public static final class SpeechBlockingStub extends AbstractStub<SpeechBlockingStub> {
        public Operation longRunningRecognize(LongRunningRecognizeRequest longRunningRecognizeRequest) {
            return (Operation) ClientCalls.blockingUnaryCall(getChannel(), SpeechGrpc.METHOD_LONG_RUNNING_RECOGNIZE, getCallOptions(), longRunningRecognizeRequest);
        }

        public RecognizeResponse recognize(RecognizeRequest recognizeRequest) {
            return (RecognizeResponse) ClientCalls.blockingUnaryCall(getChannel(), SpeechGrpc.METHOD_RECOGNIZE, getCallOptions(), recognizeRequest);
        }

        private SpeechBlockingStub(Channel channel) {
            super(channel);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.grpc.stub.AbstractStub
        public SpeechBlockingStub build(Channel channel, CallOptions callOptions) {
            return new SpeechBlockingStub(channel, callOptions);
        }

        private SpeechBlockingStub(Channel channel, CallOptions callOptions) {
            super(channel, callOptions);
        }
    }

    public static final class SpeechFutureStub extends AbstractStub<SpeechFutureStub> {
        public ListenableFuture<Operation> longRunningRecognize(LongRunningRecognizeRequest longRunningRecognizeRequest) {
            return ClientCalls.futureUnaryCall(getChannel().newCall(SpeechGrpc.METHOD_LONG_RUNNING_RECOGNIZE, getCallOptions()), longRunningRecognizeRequest);
        }

        public ListenableFuture<RecognizeResponse> recognize(RecognizeRequest recognizeRequest) {
            return ClientCalls.futureUnaryCall(getChannel().newCall(SpeechGrpc.METHOD_RECOGNIZE, getCallOptions()), recognizeRequest);
        }

        private SpeechFutureStub(Channel channel) {
            super(channel);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.grpc.stub.AbstractStub
        public SpeechFutureStub build(Channel channel, CallOptions callOptions) {
            return new SpeechFutureStub(channel, callOptions);
        }

        private SpeechFutureStub(Channel channel, CallOptions callOptions) {
            super(channel, callOptions);
        }
    }

    public static abstract class SpeechImplBase implements BindableService {
        @Override // io.grpc.BindableService
        public final ServerServiceDefinition bindService() {
            return ServerServiceDefinition.builder(SpeechGrpc.getServiceDescriptor()).addMethod(SpeechGrpc.METHOD_RECOGNIZE, ServerCalls.asyncUnaryCall(new MethodHandlers(this, 0))).addMethod(SpeechGrpc.METHOD_LONG_RUNNING_RECOGNIZE, ServerCalls.asyncUnaryCall(new MethodHandlers(this, 1))).addMethod(SpeechGrpc.METHOD_STREAMING_RECOGNIZE, ServerCalls.asyncBidiStreamingCall(new MethodHandlers(this, 2))).build();
        }

        public void longRunningRecognize(LongRunningRecognizeRequest longRunningRecognizeRequest, StreamObserver<Operation> streamObserver) {
            ServerCalls.asyncUnimplementedUnaryCall(SpeechGrpc.METHOD_LONG_RUNNING_RECOGNIZE, streamObserver);
        }

        public void recognize(RecognizeRequest recognizeRequest, StreamObserver<RecognizeResponse> streamObserver) {
            ServerCalls.asyncUnimplementedUnaryCall(SpeechGrpc.METHOD_RECOGNIZE, streamObserver);
        }

        public StreamObserver<StreamingRecognizeRequest> streamingRecognize(StreamObserver<StreamingRecognizeResponse> streamObserver) {
            return ServerCalls.asyncUnimplementedStreamingCall(SpeechGrpc.METHOD_STREAMING_RECOGNIZE, streamObserver);
        }
    }

    public static final class SpeechStub extends AbstractStub<SpeechStub> {
        public void longRunningRecognize(LongRunningRecognizeRequest longRunningRecognizeRequest, StreamObserver<Operation> streamObserver) {
            ClientCalls.asyncUnaryCall(getChannel().newCall(SpeechGrpc.METHOD_LONG_RUNNING_RECOGNIZE, getCallOptions()), longRunningRecognizeRequest, streamObserver);
        }

        public void recognize(RecognizeRequest recognizeRequest, StreamObserver<RecognizeResponse> streamObserver) {
            ClientCalls.asyncUnaryCall(getChannel().newCall(SpeechGrpc.METHOD_RECOGNIZE, getCallOptions()), recognizeRequest, streamObserver);
        }

        public StreamObserver<StreamingRecognizeRequest> streamingRecognize(StreamObserver<StreamingRecognizeResponse> streamObserver) {
            return ClientCalls.asyncBidiStreamingCall(getChannel().newCall(SpeechGrpc.METHOD_STREAMING_RECOGNIZE, getCallOptions()), streamObserver);
        }

        private SpeechStub(Channel channel) {
            super(channel);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.grpc.stub.AbstractStub
        public SpeechStub build(Channel channel, CallOptions callOptions) {
            return new SpeechStub(channel, callOptions);
        }

        private SpeechStub(Channel channel, CallOptions callOptions) {
            super(channel, callOptions);
        }
    }

    static {
        MethodDescriptor.Builder builderNewBuilder = MethodDescriptor.newBuilder();
        MethodDescriptor.MethodType methodType = MethodDescriptor.MethodType.UNARY;
        METHOD_RECOGNIZE = builderNewBuilder.setType(methodType).setFullMethodName(MethodDescriptor.generateFullMethodName(SERVICE_NAME, "Recognize")).setRequestMarshaller(ProtoLiteUtils.marshaller(RecognizeRequest.getDefaultInstance())).setResponseMarshaller(ProtoLiteUtils.marshaller(RecognizeResponse.getDefaultInstance())).build();
        METHOD_LONG_RUNNING_RECOGNIZE = MethodDescriptor.newBuilder().setType(methodType).setFullMethodName(MethodDescriptor.generateFullMethodName(SERVICE_NAME, "LongRunningRecognize")).setRequestMarshaller(ProtoLiteUtils.marshaller(LongRunningRecognizeRequest.getDefaultInstance())).setResponseMarshaller(ProtoLiteUtils.marshaller(Operation.getDefaultInstance())).build();
        METHOD_STREAMING_RECOGNIZE = MethodDescriptor.newBuilder().setType(MethodDescriptor.MethodType.BIDI_STREAMING).setFullMethodName(MethodDescriptor.generateFullMethodName(SERVICE_NAME, "StreamingRecognize")).setRequestMarshaller(ProtoLiteUtils.marshaller(StreamingRecognizeRequest.getDefaultInstance())).setResponseMarshaller(ProtoLiteUtils.marshaller(StreamingRecognizeResponse.getDefaultInstance())).build();
    }

    private SpeechGrpc() {
    }

    public static ServiceDescriptor getServiceDescriptor() {
        ServiceDescriptor serviceDescriptorBuild = serviceDescriptor;
        if (serviceDescriptorBuild == null) {
            synchronized (SpeechGrpc.class) {
                try {
                    serviceDescriptorBuild = serviceDescriptor;
                    if (serviceDescriptorBuild == null) {
                        serviceDescriptorBuild = ServiceDescriptor.newBuilder(SERVICE_NAME).addMethod(METHOD_RECOGNIZE).addMethod(METHOD_LONG_RUNNING_RECOGNIZE).addMethod(METHOD_STREAMING_RECOGNIZE).build();
                        serviceDescriptor = serviceDescriptorBuild;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return serviceDescriptorBuild;
    }

    public static SpeechBlockingStub newBlockingStub(Channel channel) {
        return new SpeechBlockingStub(channel);
    }

    public static SpeechFutureStub newFutureStub(Channel channel) {
        return new SpeechFutureStub(channel);
    }

    public static SpeechStub newStub(Channel channel) {
        return new SpeechStub(channel);
    }

    private static final class MethodHandlers<Req, Resp> implements ServerCalls.UnaryMethod<Req, Resp>, ServerCalls.ServerStreamingMethod<Req, Resp>, ServerCalls.ClientStreamingMethod<Req, Resp>, ServerCalls.BidiStreamingMethod<Req, Resp> {
        private final int methodId;
        private final SpeechImplBase serviceImpl;

        MethodHandlers(SpeechImplBase speechImplBase, int i7) {
            this.serviceImpl = speechImplBase;
            this.methodId = i7;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.grpc.stub.ServerCalls.UnaryRequestMethod
        public void invoke(Req req, StreamObserver<Resp> streamObserver) {
            int i7 = this.methodId;
            if (i7 == 0) {
                this.serviceImpl.recognize((RecognizeRequest) req, streamObserver);
            } else {
                if (i7 != 1) {
                    throw new AssertionError();
                }
                this.serviceImpl.longRunningRecognize((LongRunningRecognizeRequest) req, streamObserver);
            }
        }

        @Override // io.grpc.stub.ServerCalls.StreamingRequestMethod
        public StreamObserver<Req> invoke(StreamObserver<Resp> streamObserver) {
            if (this.methodId == 2) {
                return (StreamObserver<Req>) this.serviceImpl.streamingRecognize(streamObserver);
            }
            throw new AssertionError();
        }
    }
}
