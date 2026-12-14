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
public final class UpdateSinkRequest extends GeneratedMessageLite<UpdateSinkRequest, Builder> implements UpdateSinkRequestOrBuilder {
    private static final UpdateSinkRequest DEFAULT_INSTANCE;
    private static volatile Parser<UpdateSinkRequest> PARSER = null;
    public static final int SINK_FIELD_NUMBER = 2;
    public static final int SINK_NAME_FIELD_NUMBER = 1;
    private String sinkName_ = "";
    private LogSink sink_;

    /* JADX INFO: renamed from: com.google.logging.v2.UpdateSinkRequest$1, reason: invalid class name */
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

    public static final class Builder extends GeneratedMessageLite.Builder<UpdateSinkRequest, Builder> implements UpdateSinkRequestOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        public Builder clearSink() {
            copyOnWrite();
            ((UpdateSinkRequest) this.instance).clearSink();
            return this;
        }

        public Builder clearSinkName() {
            copyOnWrite();
            ((UpdateSinkRequest) this.instance).clearSinkName();
            return this;
        }

        @Override // com.google.logging.v2.UpdateSinkRequestOrBuilder
        public LogSink getSink() {
            return ((UpdateSinkRequest) this.instance).getSink();
        }

        @Override // com.google.logging.v2.UpdateSinkRequestOrBuilder
        public String getSinkName() {
            return ((UpdateSinkRequest) this.instance).getSinkName();
        }

        @Override // com.google.logging.v2.UpdateSinkRequestOrBuilder
        public ByteString getSinkNameBytes() {
            return ((UpdateSinkRequest) this.instance).getSinkNameBytes();
        }

        @Override // com.google.logging.v2.UpdateSinkRequestOrBuilder
        public boolean hasSink() {
            return ((UpdateSinkRequest) this.instance).hasSink();
        }

        public Builder mergeSink(LogSink logSink) {
            copyOnWrite();
            ((UpdateSinkRequest) this.instance).mergeSink(logSink);
            return this;
        }

        public Builder setSink(LogSink logSink) {
            copyOnWrite();
            ((UpdateSinkRequest) this.instance).setSink(logSink);
            return this;
        }

        public Builder setSinkName(String str) {
            copyOnWrite();
            ((UpdateSinkRequest) this.instance).setSinkName(str);
            return this;
        }

        public Builder setSinkNameBytes(ByteString byteString) {
            copyOnWrite();
            ((UpdateSinkRequest) this.instance).setSinkNameBytes(byteString);
            return this;
        }

        private Builder() {
            super(UpdateSinkRequest.DEFAULT_INSTANCE);
        }

        public Builder setSink(LogSink.Builder builder) {
            copyOnWrite();
            ((UpdateSinkRequest) this.instance).setSink(builder);
            return this;
        }
    }

    static {
        UpdateSinkRequest updateSinkRequest = new UpdateSinkRequest();
        DEFAULT_INSTANCE = updateSinkRequest;
        updateSinkRequest.makeImmutable();
    }

    private UpdateSinkRequest() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSink() {
        this.sink_ = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSinkName() {
        this.sinkName_ = getDefaultInstance().getSinkName();
    }

    public static UpdateSinkRequest getDefaultInstance() {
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

    public static UpdateSinkRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (UpdateSinkRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static UpdateSinkRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (UpdateSinkRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Parser<UpdateSinkRequest> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSink(LogSink logSink) {
        logSink.getClass();
        this.sink_ = logSink;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSinkName(String str) {
        str.getClass();
        this.sinkName_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSinkNameBytes(ByteString byteString) {
        byteString.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.sinkName_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        AnonymousClass1 anonymousClass1 = null;
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new UpdateSinkRequest();
            case 2:
                return DEFAULT_INSTANCE;
            case 3:
                return null;
            case 4:
                return new Builder(anonymousClass1);
            case 5:
                GeneratedMessageLite.Visitor visitor = (GeneratedMessageLite.Visitor) obj;
                UpdateSinkRequest updateSinkRequest = (UpdateSinkRequest) obj2;
                this.sinkName_ = visitor.visitString(!this.sinkName_.isEmpty(), this.sinkName_, true ^ updateSinkRequest.sinkName_.isEmpty(), updateSinkRequest.sinkName_);
                this.sink_ = (LogSink) visitor.visitMessage(this.sink_, updateSinkRequest.sink_);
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
                                this.sinkName_ = codedInputStream.readStringRequireUtf8();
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
                    synchronized (UpdateSinkRequest.class) {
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

    @Override // com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i7 = this.memoizedSerializedSize;
        if (i7 != -1) {
            return i7;
        }
        int iComputeStringSize = !this.sinkName_.isEmpty() ? CodedOutputStream.computeStringSize(1, getSinkName()) : 0;
        if (this.sink_ != null) {
            iComputeStringSize += CodedOutputStream.computeMessageSize(2, getSink());
        }
        this.memoizedSerializedSize = iComputeStringSize;
        return iComputeStringSize;
    }

    @Override // com.google.logging.v2.UpdateSinkRequestOrBuilder
    public LogSink getSink() {
        LogSink logSink = this.sink_;
        return logSink == null ? LogSink.getDefaultInstance() : logSink;
    }

    @Override // com.google.logging.v2.UpdateSinkRequestOrBuilder
    public String getSinkName() {
        return this.sinkName_;
    }

    @Override // com.google.logging.v2.UpdateSinkRequestOrBuilder
    public ByteString getSinkNameBytes() {
        return ByteString.copyFromUtf8(this.sinkName_);
    }

    @Override // com.google.logging.v2.UpdateSinkRequestOrBuilder
    public boolean hasSink() {
        return this.sink_ != null;
    }

    @Override // com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (!this.sinkName_.isEmpty()) {
            codedOutputStream.writeString(1, getSinkName());
        }
        if (this.sink_ != null) {
            codedOutputStream.writeMessage(2, getSink());
        }
    }

    public static Builder newBuilder(UpdateSinkRequest updateSinkRequest) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(updateSinkRequest);
    }

    public static UpdateSinkRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (UpdateSinkRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static UpdateSinkRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (UpdateSinkRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static UpdateSinkRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (UpdateSinkRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSink(LogSink.Builder builder) {
        this.sink_ = builder.build();
    }

    public static UpdateSinkRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (UpdateSinkRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static UpdateSinkRequest parseFrom(InputStream inputStream) throws IOException {
        return (UpdateSinkRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static UpdateSinkRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (UpdateSinkRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static UpdateSinkRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (UpdateSinkRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static UpdateSinkRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (UpdateSinkRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
