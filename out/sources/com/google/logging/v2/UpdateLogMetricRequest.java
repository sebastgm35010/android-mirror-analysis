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
public final class UpdateLogMetricRequest extends GeneratedMessageLite<UpdateLogMetricRequest, Builder> implements UpdateLogMetricRequestOrBuilder {
    private static final UpdateLogMetricRequest DEFAULT_INSTANCE;
    public static final int METRIC_FIELD_NUMBER = 2;
    public static final int METRIC_NAME_FIELD_NUMBER = 1;
    private static volatile Parser<UpdateLogMetricRequest> PARSER;
    private String metricName_ = "";
    private LogMetric metric_;

    /* JADX INFO: renamed from: com.google.logging.v2.UpdateLogMetricRequest$1, reason: invalid class name */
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

    public static final class Builder extends GeneratedMessageLite.Builder<UpdateLogMetricRequest, Builder> implements UpdateLogMetricRequestOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        public Builder clearMetric() {
            copyOnWrite();
            ((UpdateLogMetricRequest) this.instance).clearMetric();
            return this;
        }

        public Builder clearMetricName() {
            copyOnWrite();
            ((UpdateLogMetricRequest) this.instance).clearMetricName();
            return this;
        }

        @Override // com.google.logging.v2.UpdateLogMetricRequestOrBuilder
        public LogMetric getMetric() {
            return ((UpdateLogMetricRequest) this.instance).getMetric();
        }

        @Override // com.google.logging.v2.UpdateLogMetricRequestOrBuilder
        public String getMetricName() {
            return ((UpdateLogMetricRequest) this.instance).getMetricName();
        }

        @Override // com.google.logging.v2.UpdateLogMetricRequestOrBuilder
        public ByteString getMetricNameBytes() {
            return ((UpdateLogMetricRequest) this.instance).getMetricNameBytes();
        }

        @Override // com.google.logging.v2.UpdateLogMetricRequestOrBuilder
        public boolean hasMetric() {
            return ((UpdateLogMetricRequest) this.instance).hasMetric();
        }

        public Builder mergeMetric(LogMetric logMetric) {
            copyOnWrite();
            ((UpdateLogMetricRequest) this.instance).mergeMetric(logMetric);
            return this;
        }

        public Builder setMetric(LogMetric logMetric) {
            copyOnWrite();
            ((UpdateLogMetricRequest) this.instance).setMetric(logMetric);
            return this;
        }

        public Builder setMetricName(String str) {
            copyOnWrite();
            ((UpdateLogMetricRequest) this.instance).setMetricName(str);
            return this;
        }

        public Builder setMetricNameBytes(ByteString byteString) {
            copyOnWrite();
            ((UpdateLogMetricRequest) this.instance).setMetricNameBytes(byteString);
            return this;
        }

        private Builder() {
            super(UpdateLogMetricRequest.DEFAULT_INSTANCE);
        }

        public Builder setMetric(LogMetric.Builder builder) {
            copyOnWrite();
            ((UpdateLogMetricRequest) this.instance).setMetric(builder);
            return this;
        }
    }

    static {
        UpdateLogMetricRequest updateLogMetricRequest = new UpdateLogMetricRequest();
        DEFAULT_INSTANCE = updateLogMetricRequest;
        updateLogMetricRequest.makeImmutable();
    }

    private UpdateLogMetricRequest() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMetric() {
        this.metric_ = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMetricName() {
        this.metricName_ = getDefaultInstance().getMetricName();
    }

    public static UpdateLogMetricRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeMetric(LogMetric logMetric) {
        LogMetric logMetric2 = this.metric_;
        if (logMetric2 == null || logMetric2 == LogMetric.getDefaultInstance()) {
            this.metric_ = logMetric;
        } else {
            this.metric_ = LogMetric.newBuilder(this.metric_).mergeFrom(logMetric).buildPartial();
        }
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static UpdateLogMetricRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (UpdateLogMetricRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static UpdateLogMetricRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (UpdateLogMetricRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Parser<UpdateLogMetricRequest> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMetric(LogMetric logMetric) {
        logMetric.getClass();
        this.metric_ = logMetric;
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
                return new UpdateLogMetricRequest();
            case 2:
                return DEFAULT_INSTANCE;
            case 3:
                return null;
            case 4:
                return new Builder(anonymousClass1);
            case 5:
                GeneratedMessageLite.Visitor visitor = (GeneratedMessageLite.Visitor) obj;
                UpdateLogMetricRequest updateLogMetricRequest = (UpdateLogMetricRequest) obj2;
                this.metricName_ = visitor.visitString(!this.metricName_.isEmpty(), this.metricName_, true ^ updateLogMetricRequest.metricName_.isEmpty(), updateLogMetricRequest.metricName_);
                this.metric_ = (LogMetric) visitor.visitMessage(this.metric_, updateLogMetricRequest.metric_);
                GeneratedMessageLite.MergeFromVisitor mergeFromVisitor = GeneratedMessageLite.MergeFromVisitor.INSTANCE;
                return this;
            case 6:
                CodedInputStream codedInputStream = (CodedInputStream) obj;
                ExtensionRegistryLite extensionRegistryLite = (ExtensionRegistryLite) obj2;
                boolean z6 = false;
                while (!z6) {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag != 0) {
                            if (tag == 10) {
                                this.metricName_ = codedInputStream.readStringRequireUtf8();
                            } else if (tag == 18) {
                                LogMetric logMetric = this.metric_;
                                LogMetric.Builder builder = logMetric != null ? logMetric.toBuilder() : null;
                                LogMetric logMetric2 = (LogMetric) codedInputStream.readMessage(LogMetric.parser(), extensionRegistryLite);
                                this.metric_ = logMetric2;
                                if (builder != null) {
                                    builder.mergeFrom(logMetric2);
                                    this.metric_ = builder.buildPartial();
                                }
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
                    synchronized (UpdateLogMetricRequest.class) {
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

    @Override // com.google.logging.v2.UpdateLogMetricRequestOrBuilder
    public LogMetric getMetric() {
        LogMetric logMetric = this.metric_;
        return logMetric == null ? LogMetric.getDefaultInstance() : logMetric;
    }

    @Override // com.google.logging.v2.UpdateLogMetricRequestOrBuilder
    public String getMetricName() {
        return this.metricName_;
    }

    @Override // com.google.logging.v2.UpdateLogMetricRequestOrBuilder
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
        if (this.metric_ != null) {
            iComputeStringSize += CodedOutputStream.computeMessageSize(2, getMetric());
        }
        this.memoizedSerializedSize = iComputeStringSize;
        return iComputeStringSize;
    }

    @Override // com.google.logging.v2.UpdateLogMetricRequestOrBuilder
    public boolean hasMetric() {
        return this.metric_ != null;
    }

    @Override // com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (!this.metricName_.isEmpty()) {
            codedOutputStream.writeString(1, getMetricName());
        }
        if (this.metric_ != null) {
            codedOutputStream.writeMessage(2, getMetric());
        }
    }

    public static Builder newBuilder(UpdateLogMetricRequest updateLogMetricRequest) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(updateLogMetricRequest);
    }

    public static UpdateLogMetricRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (UpdateLogMetricRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static UpdateLogMetricRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (UpdateLogMetricRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static UpdateLogMetricRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (UpdateLogMetricRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMetric(LogMetric.Builder builder) {
        this.metric_ = builder.build();
    }

    public static UpdateLogMetricRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (UpdateLogMetricRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static UpdateLogMetricRequest parseFrom(InputStream inputStream) throws IOException {
        return (UpdateLogMetricRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static UpdateLogMetricRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (UpdateLogMetricRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static UpdateLogMetricRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (UpdateLogMetricRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static UpdateLogMetricRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (UpdateLogMetricRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
