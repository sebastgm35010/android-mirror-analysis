package com.google.longrunning;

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
public final class OperationsGrpc {
    private static final int METHODID_CANCEL_OPERATION = 2;
    private static final int METHODID_DELETE_OPERATION = 3;
    private static final int METHODID_GET_OPERATION = 0;
    private static final int METHODID_LIST_OPERATIONS = 1;

    @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
    public static final MethodDescriptor<CancelOperationRequest, Empty> METHOD_CANCEL_OPERATION;

    @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
    public static final MethodDescriptor<DeleteOperationRequest, Empty> METHOD_DELETE_OPERATION;

    @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
    public static final MethodDescriptor<GetOperationRequest, Operation> METHOD_GET_OPERATION;

    @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
    public static final MethodDescriptor<ListOperationsRequest, ListOperationsResponse> METHOD_LIST_OPERATIONS;
    public static final String SERVICE_NAME = "google.longrunning.Operations";
    private static volatile ServiceDescriptor serviceDescriptor;

    public static final class OperationsBlockingStub extends AbstractStub<OperationsBlockingStub> {
        public Empty cancelOperation(CancelOperationRequest cancelOperationRequest) {
            return (Empty) ClientCalls.blockingUnaryCall(getChannel(), OperationsGrpc.METHOD_CANCEL_OPERATION, getCallOptions(), cancelOperationRequest);
        }

        public Empty deleteOperation(DeleteOperationRequest deleteOperationRequest) {
            return (Empty) ClientCalls.blockingUnaryCall(getChannel(), OperationsGrpc.METHOD_DELETE_OPERATION, getCallOptions(), deleteOperationRequest);
        }

        public Operation getOperation(GetOperationRequest getOperationRequest) {
            return (Operation) ClientCalls.blockingUnaryCall(getChannel(), OperationsGrpc.METHOD_GET_OPERATION, getCallOptions(), getOperationRequest);
        }

        public ListOperationsResponse listOperations(ListOperationsRequest listOperationsRequest) {
            return (ListOperationsResponse) ClientCalls.blockingUnaryCall(getChannel(), OperationsGrpc.METHOD_LIST_OPERATIONS, getCallOptions(), listOperationsRequest);
        }

        private OperationsBlockingStub(Channel channel) {
            super(channel);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.grpc.stub.AbstractStub
        public OperationsBlockingStub build(Channel channel, CallOptions callOptions) {
            return new OperationsBlockingStub(channel, callOptions);
        }

        private OperationsBlockingStub(Channel channel, CallOptions callOptions) {
            super(channel, callOptions);
        }
    }

    public static final class OperationsFutureStub extends AbstractStub<OperationsFutureStub> {
        public ListenableFuture<Empty> cancelOperation(CancelOperationRequest cancelOperationRequest) {
            return ClientCalls.futureUnaryCall(getChannel().newCall(OperationsGrpc.METHOD_CANCEL_OPERATION, getCallOptions()), cancelOperationRequest);
        }

        public ListenableFuture<Empty> deleteOperation(DeleteOperationRequest deleteOperationRequest) {
            return ClientCalls.futureUnaryCall(getChannel().newCall(OperationsGrpc.METHOD_DELETE_OPERATION, getCallOptions()), deleteOperationRequest);
        }

        public ListenableFuture<Operation> getOperation(GetOperationRequest getOperationRequest) {
            return ClientCalls.futureUnaryCall(getChannel().newCall(OperationsGrpc.METHOD_GET_OPERATION, getCallOptions()), getOperationRequest);
        }

        public ListenableFuture<ListOperationsResponse> listOperations(ListOperationsRequest listOperationsRequest) {
            return ClientCalls.futureUnaryCall(getChannel().newCall(OperationsGrpc.METHOD_LIST_OPERATIONS, getCallOptions()), listOperationsRequest);
        }

        private OperationsFutureStub(Channel channel) {
            super(channel);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.grpc.stub.AbstractStub
        public OperationsFutureStub build(Channel channel, CallOptions callOptions) {
            return new OperationsFutureStub(channel, callOptions);
        }

        private OperationsFutureStub(Channel channel, CallOptions callOptions) {
            super(channel, callOptions);
        }
    }

    public static abstract class OperationsImplBase implements BindableService {
        @Override // io.grpc.BindableService
        public final ServerServiceDefinition bindService() {
            return ServerServiceDefinition.builder(OperationsGrpc.getServiceDescriptor()).addMethod(OperationsGrpc.METHOD_GET_OPERATION, ServerCalls.asyncUnaryCall(new MethodHandlers(this, 0))).addMethod(OperationsGrpc.METHOD_LIST_OPERATIONS, ServerCalls.asyncUnaryCall(new MethodHandlers(this, 1))).addMethod(OperationsGrpc.METHOD_CANCEL_OPERATION, ServerCalls.asyncUnaryCall(new MethodHandlers(this, 2))).addMethod(OperationsGrpc.METHOD_DELETE_OPERATION, ServerCalls.asyncUnaryCall(new MethodHandlers(this, 3))).build();
        }

        public void cancelOperation(CancelOperationRequest cancelOperationRequest, StreamObserver<Empty> streamObserver) {
            ServerCalls.asyncUnimplementedUnaryCall(OperationsGrpc.METHOD_CANCEL_OPERATION, streamObserver);
        }

        public void deleteOperation(DeleteOperationRequest deleteOperationRequest, StreamObserver<Empty> streamObserver) {
            ServerCalls.asyncUnimplementedUnaryCall(OperationsGrpc.METHOD_DELETE_OPERATION, streamObserver);
        }

        public void getOperation(GetOperationRequest getOperationRequest, StreamObserver<Operation> streamObserver) {
            ServerCalls.asyncUnimplementedUnaryCall(OperationsGrpc.METHOD_GET_OPERATION, streamObserver);
        }

        public void listOperations(ListOperationsRequest listOperationsRequest, StreamObserver<ListOperationsResponse> streamObserver) {
            ServerCalls.asyncUnimplementedUnaryCall(OperationsGrpc.METHOD_LIST_OPERATIONS, streamObserver);
        }
    }

    public static final class OperationsStub extends AbstractStub<OperationsStub> {
        public void cancelOperation(CancelOperationRequest cancelOperationRequest, StreamObserver<Empty> streamObserver) {
            ClientCalls.asyncUnaryCall(getChannel().newCall(OperationsGrpc.METHOD_CANCEL_OPERATION, getCallOptions()), cancelOperationRequest, streamObserver);
        }

        public void deleteOperation(DeleteOperationRequest deleteOperationRequest, StreamObserver<Empty> streamObserver) {
            ClientCalls.asyncUnaryCall(getChannel().newCall(OperationsGrpc.METHOD_DELETE_OPERATION, getCallOptions()), deleteOperationRequest, streamObserver);
        }

        public void getOperation(GetOperationRequest getOperationRequest, StreamObserver<Operation> streamObserver) {
            ClientCalls.asyncUnaryCall(getChannel().newCall(OperationsGrpc.METHOD_GET_OPERATION, getCallOptions()), getOperationRequest, streamObserver);
        }

        public void listOperations(ListOperationsRequest listOperationsRequest, StreamObserver<ListOperationsResponse> streamObserver) {
            ClientCalls.asyncUnaryCall(getChannel().newCall(OperationsGrpc.METHOD_LIST_OPERATIONS, getCallOptions()), listOperationsRequest, streamObserver);
        }

        private OperationsStub(Channel channel) {
            super(channel);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.grpc.stub.AbstractStub
        public OperationsStub build(Channel channel, CallOptions callOptions) {
            return new OperationsStub(channel, callOptions);
        }

        private OperationsStub(Channel channel, CallOptions callOptions) {
            super(channel, callOptions);
        }
    }

    static {
        MethodDescriptor.Builder builderNewBuilder = MethodDescriptor.newBuilder();
        MethodDescriptor.MethodType methodType = MethodDescriptor.MethodType.UNARY;
        METHOD_GET_OPERATION = builderNewBuilder.setType(methodType).setFullMethodName(MethodDescriptor.generateFullMethodName(SERVICE_NAME, "GetOperation")).setRequestMarshaller(ProtoLiteUtils.marshaller(GetOperationRequest.getDefaultInstance())).setResponseMarshaller(ProtoLiteUtils.marshaller(Operation.getDefaultInstance())).build();
        METHOD_LIST_OPERATIONS = MethodDescriptor.newBuilder().setType(methodType).setFullMethodName(MethodDescriptor.generateFullMethodName(SERVICE_NAME, "ListOperations")).setRequestMarshaller(ProtoLiteUtils.marshaller(ListOperationsRequest.getDefaultInstance())).setResponseMarshaller(ProtoLiteUtils.marshaller(ListOperationsResponse.getDefaultInstance())).build();
        METHOD_CANCEL_OPERATION = MethodDescriptor.newBuilder().setType(methodType).setFullMethodName(MethodDescriptor.generateFullMethodName(SERVICE_NAME, "CancelOperation")).setRequestMarshaller(ProtoLiteUtils.marshaller(CancelOperationRequest.getDefaultInstance())).setResponseMarshaller(ProtoLiteUtils.marshaller(Empty.getDefaultInstance())).build();
        METHOD_DELETE_OPERATION = MethodDescriptor.newBuilder().setType(methodType).setFullMethodName(MethodDescriptor.generateFullMethodName(SERVICE_NAME, "DeleteOperation")).setRequestMarshaller(ProtoLiteUtils.marshaller(DeleteOperationRequest.getDefaultInstance())).setResponseMarshaller(ProtoLiteUtils.marshaller(Empty.getDefaultInstance())).build();
    }

    private OperationsGrpc() {
    }

    public static ServiceDescriptor getServiceDescriptor() {
        ServiceDescriptor serviceDescriptorBuild = serviceDescriptor;
        if (serviceDescriptorBuild == null) {
            synchronized (OperationsGrpc.class) {
                try {
                    serviceDescriptorBuild = serviceDescriptor;
                    if (serviceDescriptorBuild == null) {
                        serviceDescriptorBuild = ServiceDescriptor.newBuilder(SERVICE_NAME).addMethod(METHOD_GET_OPERATION).addMethod(METHOD_LIST_OPERATIONS).addMethod(METHOD_CANCEL_OPERATION).addMethod(METHOD_DELETE_OPERATION).build();
                        serviceDescriptor = serviceDescriptorBuild;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return serviceDescriptorBuild;
    }

    public static OperationsBlockingStub newBlockingStub(Channel channel) {
        return new OperationsBlockingStub(channel);
    }

    public static OperationsFutureStub newFutureStub(Channel channel) {
        return new OperationsFutureStub(channel);
    }

    public static OperationsStub newStub(Channel channel) {
        return new OperationsStub(channel);
    }

    private static final class MethodHandlers<Req, Resp> implements ServerCalls.UnaryMethod<Req, Resp>, ServerCalls.ServerStreamingMethod<Req, Resp>, ServerCalls.ClientStreamingMethod<Req, Resp>, ServerCalls.BidiStreamingMethod<Req, Resp> {
        private final int methodId;
        private final OperationsImplBase serviceImpl;

        MethodHandlers(OperationsImplBase operationsImplBase, int i7) {
            this.serviceImpl = operationsImplBase;
            this.methodId = i7;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.grpc.stub.ServerCalls.UnaryRequestMethod
        public void invoke(Req req, StreamObserver<Resp> streamObserver) {
            int i7 = this.methodId;
            if (i7 == 0) {
                this.serviceImpl.getOperation((GetOperationRequest) req, streamObserver);
                return;
            }
            if (i7 == 1) {
                this.serviceImpl.listOperations((ListOperationsRequest) req, streamObserver);
            } else if (i7 == 2) {
                this.serviceImpl.cancelOperation((CancelOperationRequest) req, streamObserver);
            } else {
                if (i7 != 3) {
                    throw new AssertionError();
                }
                this.serviceImpl.deleteOperation((DeleteOperationRequest) req, streamObserver);
            }
        }

        @Override // io.grpc.stub.ServerCalls.StreamingRequestMethod
        public StreamObserver<Req> invoke(StreamObserver<Resp> streamObserver) {
            throw new AssertionError();
        }
    }
}
