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
public final class CreateLogMetricRequest extends GeneratedMessageLite<CreateLogMetricRequest, Builder> implements CreateLogMetricRequestOrBuilder {
    private static final CreateLogMetricRequest DEFAULT_INSTANCE;
    public static final int METRIC_FIELD_NUMBER = 2;
    private static volatile Parser<CreateLogMetricRequest> PARSER = null;
    public static final int PROJECT_NAME_FIELD_NUMBER = 1;
    private LogMetric metric_;
    private String projectName_ = "";

    /* JADX INFO: renamed from: com.google.logging.v2.CreateLogMetricRequest$1, reason: invalid class name */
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

    public static final class Builder extends GeneratedMessageLite.Builder<CreateLogMetricRequest, Builder> implements CreateLogMetricRequestOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        public Builder clearMetric() {
            copyOnWrite();
            ((CreateLogMetricRequest) this.instance).clearMetric();
            return this;
        }

        public Builder clearProjectName() {
            copyOnWrite();
            ((CreateLogMetricRequest) this.instance).clearProjectName();
            return this;
        }

        @Override // com.google.logging.v2.CreateLogMetricRequestOrBuilder
        public LogMetric getMetric() {
            return ((CreateLogMetricRequest) this.instance).getMetric();
        }

        @Override // com.google.logging.v2.CreateLogMetricRequestOrBuilder
        public String getProjectName() {
            return ((CreateLogMetricRequest) this.instance).getProjectName();
        }

        @Override // com.google.logging.v2.CreateLogMetricRequestOrBuilder
        public ByteString getProjectNameBytes() {
            return ((CreateLogMetricRequest) this.instance).getProjectNameBytes();
        }

        @Override // com.google.logging.v2.CreateLogMetricRequestOrBuilder
        public boolean hasMetric() {
            return ((CreateLogMetricRequest) this.instance).hasMetric();
        }

        public Builder mergeMetric(LogMetric logMetric) {
            copyOnWrite();
            ((CreateLogMetricRequest) this.instance).mergeMetric(logMetric);
            return this;
        }

        public Builder setMetric(LogMetric logMetric) {
            copyOnWrite();
            ((CreateLogMetricRequest) this.instance).setMetric(logMetric);
            return this;
        }

        public Builder setProjectName(String str) {
            copyOnWrite();
            ((CreateLogMetricRequest) this.instance).setProjectName(str);
            return this;
        }

        public Builder setProjectNameBytes(ByteString byteString) {
            copyOnWrite();
            ((CreateLogMetricRequest) this.instance).setProjectNameBytes(byteString);
            return this;
        }

        private Builder() {
            super(CreateLogMetricRequest.DEFAULT_INSTANCE);
        }

        public Builder setMetric(LogMetric.Builder builder) {
            copyOnWrite();
            ((CreateLogMetricRequest) this.instance).setMetric(builder);
            return this;
        }
    }

    static {
        CreateLogMetricRequest createLogMetricRequest = new CreateLogMetricRequest();
        DEFAULT_INSTANCE = createLogMetricRequest;
        createLogMetricRequest.makeImmutable();
    }

    private CreateLogMetricRequest() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMetric() {
        this.metric_ = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearProjectName() {
        this.projectName_ = getDefaultInstance().getProjectName();
    }

    public static CreateLogMetricRequest getDefaultInstance() {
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

    public static CreateLogMetricRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (CreateLogMetricRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static CreateLogMetricRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (CreateLogMetricRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Parser<CreateLogMetricRequest> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMetric(LogMetric logMetric) {
        logMetric.getClass();
        this.metric_ = logMetric;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProjectName(String str) {
        str.getClass();
        this.projectName_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProjectNameBytes(ByteString byteString) {
        byteString.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.projectName_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        AnonymousClass1 anonymousClass1 = null;
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new CreateLogMetricRequest();
            case 2:
                return DEFAULT_INSTANCE;
            case 3:
                return null;
            case 4:
                return new Builder(anonymousClass1);
            case 5:
                GeneratedMessageLite.Visitor visitor = (GeneratedMessageLite.Visitor) obj;
                CreateLogMetricRequest createLogMetricRequest = (CreateLogMetricRequest) obj2;
                this.projectName_ = visitor.visitString(!this.projectName_.isEmpty(), this.projectName_, true ^ createLogMetricRequest.projectName_.isEmpty(), createLogMetricRequest.projectName_);
                this.metric_ = (LogMetric) visitor.visitMessage(this.metric_, createLogMetricRequest.metric_);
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
                                this.projectName_ = codedInputStream.readStringRequireUtf8();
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
                    synchronized (CreateLogMetricRequest.class) {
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

    @Override // com.google.logging.v2.CreateLogMetricRequestOrBuilder
    public LogMetric getMetric() {
        LogMetric logMetric = this.metric_;
        return logMetric == null ? LogMetric.getDefaultInstance() : logMetric;
    }

    @Override // com.google.logging.v2.CreateLogMetricRequestOrBuilder
    public String getProjectName() {
        return this.projectName_;
    }

    @Override // com.google.logging.v2.CreateLogMetricRequestOrBuilder
    public ByteString getProjectNameBytes() {
        return ByteString.copyFromUtf8(this.projectName_);
    }

    @Override // com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i7 = this.memoizedSerializedSize;
        if (i7 != -1) {
            return i7;
        }
        int iComputeStringSize = !this.projectName_.isEmpty() ? CodedOutputStream.computeStringSize(1, getProjectName()) : 0;
        if (this.metric_ != null) {
            iComputeStringSize += CodedOutputStream.computeMessageSize(2, getMetric());
        }
        this.memoizedSerializedSize = iComputeStringSize;
        return iComputeStringSize;
    }

    @Override // com.google.logging.v2.CreateLogMetricRequestOrBuilder
    public boolean hasMetric() {
        return this.metric_ != null;
    }

    @Override // com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (!this.projectName_.isEmpty()) {
            codedOutputStream.writeString(1, getProjectName());
        }
        if (this.metric_ != null) {
            codedOutputStream.writeMessage(2, getMetric());
        }
    }

    public static Builder newBuilder(CreateLogMetricRequest createLogMetricRequest) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(createLogMetricRequest);
    }

    public static CreateLogMetricRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CreateLogMetricRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static CreateLogMetricRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (CreateLogMetricRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static CreateLogMetricRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (CreateLogMetricRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMetric(LogMetric.Builder builder) {
        this.metric_ = builder.build();
    }

    public static CreateLogMetricRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (CreateLogMetricRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static CreateLogMetricRequest parseFrom(InputStream inputStream) throws IOException {
        return (CreateLogMetricRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static CreateLogMetricRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CreateLogMetricRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static CreateLogMetricRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (CreateLogMetricRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static CreateLogMetricRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CreateLogMetricRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
