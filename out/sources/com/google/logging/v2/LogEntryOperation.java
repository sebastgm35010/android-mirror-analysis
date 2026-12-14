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
public final class LogEntryOperation extends GeneratedMessageLite<LogEntryOperation, Builder> implements LogEntryOperationOrBuilder {
    private static final LogEntryOperation DEFAULT_INSTANCE;
    public static final int FIRST_FIELD_NUMBER = 3;
    public static final int ID_FIELD_NUMBER = 1;
    public static final int LAST_FIELD_NUMBER = 4;
    private static volatile Parser<LogEntryOperation> PARSER = null;
    public static final int PRODUCER_FIELD_NUMBER = 2;
    private boolean first_;
    private boolean last_;
    private String id_ = "";
    private String producer_ = "";

    /* JADX INFO: renamed from: com.google.logging.v2.LogEntryOperation$1, reason: invalid class name */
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

    public static final class Builder extends GeneratedMessageLite.Builder<LogEntryOperation, Builder> implements LogEntryOperationOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        public Builder clearFirst() {
            copyOnWrite();
            ((LogEntryOperation) this.instance).clearFirst();
            return this;
        }

        public Builder clearId() {
            copyOnWrite();
            ((LogEntryOperation) this.instance).clearId();
            return this;
        }

        public Builder clearLast() {
            copyOnWrite();
            ((LogEntryOperation) this.instance).clearLast();
            return this;
        }

        public Builder clearProducer() {
            copyOnWrite();
            ((LogEntryOperation) this.instance).clearProducer();
            return this;
        }

        @Override // com.google.logging.v2.LogEntryOperationOrBuilder
        public boolean getFirst() {
            return ((LogEntryOperation) this.instance).getFirst();
        }

        @Override // com.google.logging.v2.LogEntryOperationOrBuilder
        public String getId() {
            return ((LogEntryOperation) this.instance).getId();
        }

        @Override // com.google.logging.v2.LogEntryOperationOrBuilder
        public ByteString getIdBytes() {
            return ((LogEntryOperation) this.instance).getIdBytes();
        }

        @Override // com.google.logging.v2.LogEntryOperationOrBuilder
        public boolean getLast() {
            return ((LogEntryOperation) this.instance).getLast();
        }

        @Override // com.google.logging.v2.LogEntryOperationOrBuilder
        public String getProducer() {
            return ((LogEntryOperation) this.instance).getProducer();
        }

        @Override // com.google.logging.v2.LogEntryOperationOrBuilder
        public ByteString getProducerBytes() {
            return ((LogEntryOperation) this.instance).getProducerBytes();
        }

        public Builder setFirst(boolean z6) {
            copyOnWrite();
            ((LogEntryOperation) this.instance).setFirst(z6);
            return this;
        }

        public Builder setId(String str) {
            copyOnWrite();
            ((LogEntryOperation) this.instance).setId(str);
            return this;
        }

        public Builder setIdBytes(ByteString byteString) {
            copyOnWrite();
            ((LogEntryOperation) this.instance).setIdBytes(byteString);
            return this;
        }

        public Builder setLast(boolean z6) {
            copyOnWrite();
            ((LogEntryOperation) this.instance).setLast(z6);
            return this;
        }

        public Builder setProducer(String str) {
            copyOnWrite();
            ((LogEntryOperation) this.instance).setProducer(str);
            return this;
        }

        public Builder setProducerBytes(ByteString byteString) {
            copyOnWrite();
            ((LogEntryOperation) this.instance).setProducerBytes(byteString);
            return this;
        }

        private Builder() {
            super(LogEntryOperation.DEFAULT_INSTANCE);
        }
    }

    static {
        LogEntryOperation logEntryOperation = new LogEntryOperation();
        DEFAULT_INSTANCE = logEntryOperation;
        logEntryOperation.makeImmutable();
    }

    private LogEntryOperation() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFirst() {
        this.first_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearId() {
        this.id_ = getDefaultInstance().getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLast() {
        this.last_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearProducer() {
        this.producer_ = getDefaultInstance().getProducer();
    }

    public static LogEntryOperation getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static LogEntryOperation parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (LogEntryOperation) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LogEntryOperation parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (LogEntryOperation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Parser<LogEntryOperation> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFirst(boolean z6) {
        this.first_ = z6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setId(String str) {
        str.getClass();
        this.id_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIdBytes(ByteString byteString) {
        byteString.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.id_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLast(boolean z6) {
        this.last_ = z6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProducer(String str) {
        str.getClass();
        this.producer_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProducerBytes(ByteString byteString) {
        byteString.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.producer_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        AnonymousClass1 anonymousClass1 = null;
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new LogEntryOperation();
            case 2:
                return DEFAULT_INSTANCE;
            case 3:
                return null;
            case 4:
                return new Builder(anonymousClass1);
            case 5:
                GeneratedMessageLite.Visitor visitor = (GeneratedMessageLite.Visitor) obj;
                LogEntryOperation logEntryOperation = (LogEntryOperation) obj2;
                this.id_ = visitor.visitString(!this.id_.isEmpty(), this.id_, !logEntryOperation.id_.isEmpty(), logEntryOperation.id_);
                this.producer_ = visitor.visitString(!this.producer_.isEmpty(), this.producer_, true ^ logEntryOperation.producer_.isEmpty(), logEntryOperation.producer_);
                boolean z6 = this.first_;
                boolean z7 = logEntryOperation.first_;
                this.first_ = visitor.visitBoolean(z6, z6, z7, z7);
                boolean z8 = this.last_;
                boolean z9 = logEntryOperation.last_;
                this.last_ = visitor.visitBoolean(z8, z8, z9, z9);
                GeneratedMessageLite.MergeFromVisitor mergeFromVisitor = GeneratedMessageLite.MergeFromVisitor.INSTANCE;
                return this;
            case 6:
                CodedInputStream codedInputStream = (CodedInputStream) obj;
                boolean z10 = false;
                while (!z10) {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag != 0) {
                            if (tag == 10) {
                                this.id_ = codedInputStream.readStringRequireUtf8();
                            } else if (tag == 18) {
                                this.producer_ = codedInputStream.readStringRequireUtf8();
                            } else if (tag == 24) {
                                this.first_ = codedInputStream.readBool();
                            } else if (tag == 32) {
                                this.last_ = codedInputStream.readBool();
                            } else if (!codedInputStream.skipField(tag)) {
                            }
                        }
                        z10 = true;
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
                    synchronized (LogEntryOperation.class) {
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

    @Override // com.google.logging.v2.LogEntryOperationOrBuilder
    public boolean getFirst() {
        return this.first_;
    }

    @Override // com.google.logging.v2.LogEntryOperationOrBuilder
    public String getId() {
        return this.id_;
    }

    @Override // com.google.logging.v2.LogEntryOperationOrBuilder
    public ByteString getIdBytes() {
        return ByteString.copyFromUtf8(this.id_);
    }

    @Override // com.google.logging.v2.LogEntryOperationOrBuilder
    public boolean getLast() {
        return this.last_;
    }

    @Override // com.google.logging.v2.LogEntryOperationOrBuilder
    public String getProducer() {
        return this.producer_;
    }

    @Override // com.google.logging.v2.LogEntryOperationOrBuilder
    public ByteString getProducerBytes() {
        return ByteString.copyFromUtf8(this.producer_);
    }

    @Override // com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i7 = this.memoizedSerializedSize;
        if (i7 != -1) {
            return i7;
        }
        int iComputeStringSize = !this.id_.isEmpty() ? CodedOutputStream.computeStringSize(1, getId()) : 0;
        if (!this.producer_.isEmpty()) {
            iComputeStringSize += CodedOutputStream.computeStringSize(2, getProducer());
        }
        boolean z6 = this.first_;
        if (z6) {
            iComputeStringSize += CodedOutputStream.computeBoolSize(3, z6);
        }
        boolean z7 = this.last_;
        if (z7) {
            iComputeStringSize += CodedOutputStream.computeBoolSize(4, z7);
        }
        this.memoizedSerializedSize = iComputeStringSize;
        return iComputeStringSize;
    }

    @Override // com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (!this.id_.isEmpty()) {
            codedOutputStream.writeString(1, getId());
        }
        if (!this.producer_.isEmpty()) {
            codedOutputStream.writeString(2, getProducer());
        }
        boolean z6 = this.first_;
        if (z6) {
            codedOutputStream.writeBool(3, z6);
        }
        boolean z7 = this.last_;
        if (z7) {
            codedOutputStream.writeBool(4, z7);
        }
    }

    public static Builder newBuilder(LogEntryOperation logEntryOperation) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(logEntryOperation);
    }

    public static LogEntryOperation parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LogEntryOperation) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static LogEntryOperation parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LogEntryOperation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static LogEntryOperation parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (LogEntryOperation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static LogEntryOperation parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LogEntryOperation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static LogEntryOperation parseFrom(InputStream inputStream) throws IOException {
        return (LogEntryOperation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LogEntryOperation parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LogEntryOperation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static LogEntryOperation parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (LogEntryOperation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static LogEntryOperation parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LogEntryOperation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
