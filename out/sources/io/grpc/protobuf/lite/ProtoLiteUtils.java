package io.grpc.protobuf.lite;

import com.google.common.base.Preconditions;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLite;
import com.google.protobuf.Parser;
import io.grpc.KnownLength;
import io.grpc.Metadata;
import io.grpc.MethodDescriptor;
import io.grpc.Status;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes7.dex */
public class ProtoLiteUtils {
    private static volatile ExtensionRegistryLite globalRegistry = ExtensionRegistryLite.getEmptyRegistry();
    private static final ThreadLocal<Reference<byte[]>> bufs = new ThreadLocal<Reference<byte[]>>() { // from class: io.grpc.protobuf.lite.ProtoLiteUtils.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public Reference<byte[]> initialValue() {
            return new WeakReference(new byte[4096]);
        }
    };

    private ProtoLiteUtils() {
    }

    public static <T extends MessageLite> MethodDescriptor.Marshaller<T> marshaller(final T t6) {
        final Parser<? extends MessageLite> parserForType = t6.getParserForType();
        return new MethodDescriptor.PrototypeMarshaller<T>() { // from class: io.grpc.protobuf.lite.ProtoLiteUtils.2
            /* JADX WARN: Incorrect return type in method signature: (Lcom/google/protobuf/CodedInputStream;)TT; */
            private MessageLite parseFrom(CodedInputStream codedInputStream) throws InvalidProtocolBufferException {
                MessageLite messageLite = (MessageLite) parserForType.parseFrom(codedInputStream, ProtoLiteUtils.globalRegistry);
                try {
                    codedInputStream.checkLastTagWas(0);
                    return messageLite;
                } catch (InvalidProtocolBufferException e7) {
                    e7.setUnfinishedMessage(messageLite);
                    throw e7;
                }
            }

            @Override // io.grpc.MethodDescriptor.ReflectableMarshaller
            public Class<T> getMessageClass() {
                return (Class<T>) t6.getClass();
            }

            /* JADX WARN: Incorrect return type in method signature: ()TT; */
            @Override // io.grpc.MethodDescriptor.PrototypeMarshaller
            public MessageLite getMessagePrototype() {
                return t6;
            }

            /* JADX WARN: Incorrect return type in method signature: (Ljava/io/InputStream;)TT; */
            @Override // io.grpc.MethodDescriptor.Marshaller
            public MessageLite parse(InputStream inputStream) {
                CodedInputStream codedInputStreamNewInstance;
                if ((inputStream instanceof ProtoInputStream) && ((ProtoInputStream) inputStream).parser() == parserForType) {
                    try {
                        return ((ProtoInputStream) inputStream).message();
                    } catch (IllegalStateException unused) {
                    }
                }
                try {
                    if (inputStream instanceof KnownLength) {
                        int iAvailable = inputStream.available();
                        if (iAvailable <= 0 || iAvailable > 4194304) {
                            if (iAvailable == 0) {
                                return t6;
                            }
                            codedInputStreamNewInstance = null;
                        } else {
                            byte[] bArr = (byte[]) ((Reference) ProtoLiteUtils.bufs.get()).get();
                            if (bArr == null || bArr.length < iAvailable) {
                                bArr = new byte[iAvailable];
                                ProtoLiteUtils.bufs.set(new WeakReference(bArr));
                            }
                            int i7 = 0;
                            while (true) {
                                int i8 = inputStream.read(bArr, i7, iAvailable - i7);
                                if (i8 == -1) {
                                    break;
                                }
                                i7 += i8;
                            }
                            if (iAvailable != i7) {
                                throw new RuntimeException("size inaccurate: " + iAvailable + " != " + i7);
                            }
                            codedInputStreamNewInstance = CodedInputStream.newInstance(bArr, 0, iAvailable);
                        }
                    } else {
                        codedInputStreamNewInstance = null;
                    }
                    if (codedInputStreamNewInstance == null) {
                        codedInputStreamNewInstance = CodedInputStream.newInstance(inputStream);
                    }
                    codedInputStreamNewInstance.setSizeLimit(Integer.MAX_VALUE);
                    try {
                        return parseFrom(codedInputStreamNewInstance);
                    } catch (InvalidProtocolBufferException e7) {
                        throw Status.INTERNAL.withDescription("Invalid protobuf byte sequence").withCause(e7).asRuntimeException();
                    }
                } catch (IOException e8) {
                    throw new RuntimeException(e8);
                }
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)Ljava/io/InputStream; */
            @Override // io.grpc.MethodDescriptor.Marshaller
            public InputStream stream(MessageLite messageLite) {
                return new ProtoInputStream(messageLite, parserForType);
            }
        };
    }

    public static <T extends MessageLite> Metadata.BinaryMarshaller<T> metadataMarshaller(final T t6) {
        return (Metadata.BinaryMarshaller<T>) new Metadata.BinaryMarshaller<T>() { // from class: io.grpc.protobuf.lite.ProtoLiteUtils.3
            /* JADX WARN: Incorrect return type in method signature: ([B)TT; */
            @Override // io.grpc.Metadata.BinaryMarshaller
            public MessageLite parseBytes(byte[] bArr) {
                try {
                    return t6.getParserForType().parseFrom(bArr, ProtoLiteUtils.globalRegistry);
                } catch (InvalidProtocolBufferException e7) {
                    throw new IllegalArgumentException(e7);
                }
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)[B */
            @Override // io.grpc.Metadata.BinaryMarshaller
            public byte[] toBytes(MessageLite messageLite) {
                return messageLite.toByteArray();
            }
        };
    }

    public static void setExtensionRegistry(ExtensionRegistryLite extensionRegistryLite) {
        globalRegistry = (ExtensionRegistryLite) Preconditions.checkNotNull(extensionRegistryLite, "newRegistry");
    }
}
