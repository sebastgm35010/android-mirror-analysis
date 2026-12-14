package com.google.logging.v2;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public final class DeleteLogMetricRequest extends GeneratedMessageLite<DeleteLogMetricRequest, Builder> implements DeleteLogMetricRequestOrBuilder {
    private static final DeleteLogMetricRequest DEFAULT_INSTANCE;
    public static final int METRIC_NAME_FIELD_NUMBER = 1;
    private static volatile Parser<DeleteLogMetricRequest> PARSER;
    private String metricName_ = "";

    /* JADX INFO: renamed from: com.google.logging.v2.DeleteLogMetricRequest$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.IS_INITIALIZED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.MAKE_IMMUTABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.VISIT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.MERGE_FROM_STREAM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public static final class Builder extends GeneratedMessageLite.Builder<DeleteLogMetricRequest, Builder> implements DeleteLogMetricRequestOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        public Builder clearMetricName() {
            copyOnWrite();
            ((DeleteLogMetricRequest) this.instance).clearMetricName();
            return this;
        }

        @Override // com.google.logging.v2.DeleteLogMetricRequestOrBuilder
        public String getMetricName() {
            return ((DeleteLogMetricRequest) this.instance).getMetricName();
        }

        @Override // com.google.logging.v2.DeleteLogMetricRequestOrBuilder
        public ByteString getMetricNameBytes() {
            return ((DeleteLogMetricRequest) this.instance).getMetricNameBytes();
        }

        public Builder setMetricName(String str) {
            copyOnWrite();
            ((DeleteLogMetricRequest) this.instance).setMetricName(str);
            return this;
        }

        public Builder setMetricNameBytes(ByteString byteString) {
            copyOnWrite();
            ((DeleteLogMetricRequest) this.instance).setMetricNameBytes(byteString);
            return this;
        }

        private Builder() {
            super(DeleteLogMetricRequest.DEFAULT_INSTANCE);
        }
    }

    static {
        DeleteLogMetricRequest deleteLogMetricRequest = new DeleteLogMetricRequest();
        DEFAULT_INSTANCE = deleteLogMetricRequest;
        deleteLogMetricRequest.makeImmutable();
    }

    private DeleteLogMetricRequest() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMetricName() {
        this.metricName_ = getDefaultInstance().getMetricName();
    }

    public static DeleteLogMetricRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static DeleteLogMetricRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DeleteLogMetricRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DeleteLogMetricRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DeleteLogMetricRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Parser<DeleteLogMetricRequest> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMetricName(String str) {
        str.getClass();
        this.metricName_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMetricNameBytes(ByteString byteString) {
        byteString.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.metricName_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        AnonymousClass1 anonymousClass1 = null;
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new DeleteLogMetricRequest();
            case 2:
                return DEFAULT_INSTANCE;
            case 3:
                return null;
            case 4:
                return new Builder(anonymousClass1);
            case 5:
                DeleteLogMetricRequest deleteLogMetricRequest = (DeleteLogMetricRequest) obj2;
                this.metricName_ = ((GeneratedMessageLite.Visitor) obj).visitString(!this.metricName_.isEmpty(), this.metricName_, true ^ deleteLogMetricRequest.metricName_.isEmpty(), deleteLogMetricRequest.metricName_);
                GeneratedMessageLite.MergeFromVisitor mergeFromVisitor = GeneratedMessageLite.MergeFromVisitor.INSTANCE;
                return this;
            case 6:
                CodedInputStream codedInputStream = (CodedInputStream) obj;
                boolean z6 = false;
                while (!z6) {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag != 0) {
                            if (tag == 10) {
                                this.metricName_ = codedInputStream.readStringRequireUtf8();
                            } else if (!codedInputStream.skipField(tag)) {
                            }
                        }
                        z6 = true;
                    } catch (InvalidProtocolBufferException e7) {
                        throw new RuntimeException(e7.setUnfinishedMessage(this));
                    } catch (IOException e8) {
                        throw new RuntimeException(new InvalidProtocolBufferException(e8.getMessage()).setUnfinishedMessage(this));
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                break;
            case 7:
                break;
            case 8:
                if (PARSER == null) {
                    synchronized (DeleteLogMetricRequest.class) {
                        try {
                            if (PARSER == null) {
                                PARSER = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                        break;
                    }
                }
                return PARSER;
            default:
                throw new UnsupportedOperationException();
        }
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.logging.v2.DeleteLogMetricRequestOrBuilder
    public String getMetricName() {
        return this.metricName_;
    }

    @Override // com.google.logging.v2.DeleteLogMetricRequestOrBuilder
    public ByteString getMetricNameBytes() {
        return ByteString.copyFromUtf8(this.metricName_);
    }

    @Override // com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i7 = this.memoizedSerializedSize;
        if (i7 != -1) {
            return i7;
        }
        int iComputeStringSize = !this.metricName_.isEmpty() ? CodedOutputStream.computeStringSize(1, getMetricName()) : 0;
        this.memoizedSerializedSize = iComputeStringSize;
        return iComputeStringSize;
    }

    @Override // com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (this.metricName_.isEmpty()) {
            return;
        }
        codedOutputStream.writeString(1, getMetricName());
    }

    public static Builder newBuilder(DeleteLogMetricRequest deleteLogMetricRequest) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(deleteLogMetricRequest);
    }

    public static DeleteLogMetricRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DeleteLogMetricRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DeleteLogMetricRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DeleteLogMetricRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static DeleteLogMetricRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DeleteLogMetricRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DeleteLogMetricRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DeleteLogMetricRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static DeleteLogMetricRequest parseFrom(InputStream inputStream) throws IOException {
        return (DeleteLogMetricRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DeleteLogMetricRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DeleteLogMetricRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DeleteLogMetricRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DeleteLogMetricRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static DeleteLogMetricRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DeleteLogMetricRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
