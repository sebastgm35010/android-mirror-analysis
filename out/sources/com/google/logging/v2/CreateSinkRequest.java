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
public final class CreateSinkRequest extends GeneratedMessageLite<CreateSinkRequest, Builder> implements CreateSinkRequestOrBuilder {
    private static final CreateSinkRequest DEFAULT_INSTANCE;
    private static volatile Parser<CreateSinkRequest> PARSER = null;
    public static final int PROJECT_NAME_FIELD_NUMBER = 1;
    public static final int SINK_FIELD_NUMBER = 2;
    private String projectName_ = "";
    private LogSink sink_;

    /* JADX INFO: renamed from: com.google.logging.v2.CreateSinkRequest$1, reason: invalid class name */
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

    public static final class Builder extends GeneratedMessageLite.Builder<CreateSinkRequest, Builder> implements CreateSinkRequestOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        public Builder clearProjectName() {
            copyOnWrite();
            ((CreateSinkRequest) this.instance).clearProjectName();
            return this;
        }

        public Builder clearSink() {
            copyOnWrite();
            ((CreateSinkRequest) this.instance).clearSink();
            return this;
        }

        @Override // com.google.logging.v2.CreateSinkRequestOrBuilder
        public String getProjectName() {
            return ((CreateSinkRequest) this.instance).getProjectName();
        }

        @Override // com.google.logging.v2.CreateSinkRequestOrBuilder
        public ByteString getProjectNameBytes() {
            return ((CreateSinkRequest) this.instance).getProjectNameBytes();
        }

        @Override // com.google.logging.v2.CreateSinkRequestOrBuilder
        public LogSink getSink() {
            return ((CreateSinkRequest) this.instance).getSink();
        }

        @Override // com.google.logging.v2.CreateSinkRequestOrBuilder
        public boolean hasSink() {
            return ((CreateSinkRequest) this.instance).hasSink();
        }

        public Builder mergeSink(LogSink logSink) {
            copyOnWrite();
            ((CreateSinkRequest) this.instance).mergeSink(logSink);
            return this;
        }

        public Builder setProjectName(String str) {
            copyOnWrite();
            ((CreateSinkRequest) this.instance).setProjectName(str);
            return this;
        }

        public Builder setProjectNameBytes(ByteString byteString) {
            copyOnWrite();
            ((CreateSinkRequest) this.instance).setProjectNameBytes(byteString);
            return this;
        }

        public Builder setSink(LogSink logSink) {
            copyOnWrite();
            ((CreateSinkRequest) this.instance).setSink(logSink);
            return this;
        }

        private Builder() {
            super(CreateSinkRequest.DEFAULT_INSTANCE);
        }

        public Builder setSink(LogSink.Builder builder) {
            copyOnWrite();
            ((CreateSinkRequest) this.instance).setSink(builder);
            return this;
        }
    }

    static {
        CreateSinkRequest createSinkRequest = new CreateSinkRequest();
        DEFAULT_INSTANCE = createSinkRequest;
        createSinkRequest.makeImmutable();
    }

    private CreateSinkRequest() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearProjectName() {
        this.projectName_ = getDefaultInstance().getProjectName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSink() {
        this.sink_ = null;
    }

    public static CreateSinkRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeSink(LogSink logSink) {
        LogSink logSink2 = this.sink_;
        if (logSink2 == null || logSink2 == LogSink.getDefaultInstance()) {
            this.sink_ = logSink;
        } else {
            this.sink_ = LogSink.newBuilder(this.sink_).mergeFrom(logSink).buildPartial();
        }
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static CreateSinkRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (CreateSinkRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static CreateSinkRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (CreateSinkRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Parser<CreateSinkRequest> parser() {
        return DEFAULT_INSTANCE.getParserForType();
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

    /* JADX INFO: Access modifiers changed from: private */
    public void setSink(LogSink logSink) {
        logSink.getClass();
        this.sink_ = logSink;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        AnonymousClass1 anonymousClass1 = null;
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new CreateSinkRequest();
            case 2:
                return DEFAULT_INSTANCE;
            case 3:
                return null;
            case 4:
                return new Builder(anonymousClass1);
            case 5:
                GeneratedMessageLite.Visitor visitor = (GeneratedMessageLite.Visitor) obj;
                CreateSinkRequest createSinkRequest = (CreateSinkRequest) obj2;
                this.projectName_ = visitor.visitString(!this.projectName_.isEmpty(), this.projectName_, true ^ createSinkRequest.projectName_.isEmpty(), createSinkRequest.projectName_);
                this.sink_ = (LogSink) visitor.visitMessage(this.sink_, createSinkRequest.sink_);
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
                                LogSink logSink = this.sink_;
                                LogSink.Builder builder = logSink != null ? logSink.toBuilder() : null;
                                LogSink logSink2 = (LogSink) codedInputStream.readMessage(LogSink.parser(), extensionRegistryLite);
                                this.sink_ = logSink2;
                                if (builder != null) {
                                    builder.mergeFrom(logSink2);
                                    this.sink_ = builder.buildPartial();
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
                    synchronized (CreateSinkRequest.class) {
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

    @Override // com.google.logging.v2.CreateSinkRequestOrBuilder
    public String getProjectName() {
        return this.projectName_;
    }

    @Override // com.google.logging.v2.CreateSinkRequestOrBuilder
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
        if (this.sink_ != null) {
            iComputeStringSize += CodedOutputStream.computeMessageSize(2, getSink());
        }
        this.memoizedSerializedSize = iComputeStringSize;
        return iComputeStringSize;
    }

    @Override // com.google.logging.v2.CreateSinkRequestOrBuilder
    public LogSink getSink() {
        LogSink logSink = this.sink_;
        return logSink == null ? LogSink.getDefaultInstance() : logSink;
    }

    @Override // com.google.logging.v2.CreateSinkRequestOrBuilder
    public boolean hasSink() {
        return this.sink_ != null;
    }

    @Override // com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (!this.projectName_.isEmpty()) {
            codedOutputStream.writeString(1, getProjectName());
        }
        if (this.sink_ != null) {
            codedOutputStream.writeMessage(2, getSink());
        }
    }

    public static Builder newBuilder(CreateSinkRequest createSinkRequest) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(createSinkRequest);
    }

    public static CreateSinkRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CreateSinkRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static CreateSinkRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (CreateSinkRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static CreateSinkRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (CreateSinkRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSink(LogSink.Builder builder) {
        this.sink_ = builder.build();
    }

    public static CreateSinkRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (CreateSinkRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static CreateSinkRequest parseFrom(InputStream inputStream) throws IOException {
        return (CreateSinkRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static CreateSinkRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CreateSinkRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static CreateSinkRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (CreateSinkRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static CreateSinkRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CreateSinkRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
