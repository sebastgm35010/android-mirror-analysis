package com.google.cloud.speech.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.google.protobuf.Timestamp;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public final class LongRunningRecognizeMetadata extends GeneratedMessageLite<LongRunningRecognizeMetadata, Builder> implements LongRunningRecognizeMetadataOrBuilder {
    private static final LongRunningRecognizeMetadata DEFAULT_INSTANCE;
    public static final int LAST_UPDATE_TIME_FIELD_NUMBER = 3;
    private static volatile Parser<LongRunningRecognizeMetadata> PARSER = null;
    public static final int PROGRESS_PERCENT_FIELD_NUMBER = 1;
    public static final int START_TIME_FIELD_NUMBER = 2;
    private Timestamp lastUpdateTime_;
    private int progressPercent_;
    private Timestamp startTime_;

    /* JADX INFO: renamed from: com.google.cloud.speech.v1.LongRunningRecognizeMetadata$1, reason: invalid class name */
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

    public static final class Builder extends GeneratedMessageLite.Builder<LongRunningRecognizeMetadata, Builder> implements LongRunningRecognizeMetadataOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        public Builder clearLastUpdateTime() {
            copyOnWrite();
            ((LongRunningRecognizeMetadata) this.instance).clearLastUpdateTime();
            return this;
        }

        public Builder clearProgressPercent() {
            copyOnWrite();
            ((LongRunningRecognizeMetadata) this.instance).clearProgressPercent();
            return this;
        }

        public Builder clearStartTime() {
            copyOnWrite();
            ((LongRunningRecognizeMetadata) this.instance).clearStartTime();
            return this;
        }

        @Override // com.google.cloud.speech.v1.LongRunningRecognizeMetadataOrBuilder
        public Timestamp getLastUpdateTime() {
            return ((LongRunningRecognizeMetadata) this.instance).getLastUpdateTime();
        }

        @Override // com.google.cloud.speech.v1.LongRunningRecognizeMetadataOrBuilder
        public int getProgressPercent() {
            return ((LongRunningRecognizeMetadata) this.instance).getProgressPercent();
        }

        @Override // com.google.cloud.speech.v1.LongRunningRecognizeMetadataOrBuilder
        public Timestamp getStartTime() {
            return ((LongRunningRecognizeMetadata) this.instance).getStartTime();
        }

        @Override // com.google.cloud.speech.v1.LongRunningRecognizeMetadataOrBuilder
        public boolean hasLastUpdateTime() {
            return ((LongRunningRecognizeMetadata) this.instance).hasLastUpdateTime();
        }

        @Override // com.google.cloud.speech.v1.LongRunningRecognizeMetadataOrBuilder
        public boolean hasStartTime() {
            return ((LongRunningRecognizeMetadata) this.instance).hasStartTime();
        }

        public Builder mergeLastUpdateTime(Timestamp timestamp) {
            copyOnWrite();
            ((LongRunningRecognizeMetadata) this.instance).mergeLastUpdateTime(timestamp);
            return this;
        }

        public Builder mergeStartTime(Timestamp timestamp) {
            copyOnWrite();
            ((LongRunningRecognizeMetadata) this.instance).mergeStartTime(timestamp);
            return this;
        }

        public Builder setLastUpdateTime(Timestamp timestamp) {
            copyOnWrite();
            ((LongRunningRecognizeMetadata) this.instance).setLastUpdateTime(timestamp);
            return this;
        }

        public Builder setProgressPercent(int i7) {
            copyOnWrite();
            ((LongRunningRecognizeMetadata) this.instance).setProgressPercent(i7);
            return this;
        }

        public Builder setStartTime(Timestamp timestamp) {
            copyOnWrite();
            ((LongRunningRecognizeMetadata) this.instance).setStartTime(timestamp);
            return this;
        }

        private Builder() {
            super(LongRunningRecognizeMetadata.DEFAULT_INSTANCE);
        }

        public Builder setLastUpdateTime(Timestamp.Builder builder) {
            copyOnWrite();
            ((LongRunningRecognizeMetadata) this.instance).setLastUpdateTime(builder);
            return this;
        }

        public Builder setStartTime(Timestamp.Builder builder) {
            copyOnWrite();
            ((LongRunningRecognizeMetadata) this.instance).setStartTime(builder);
            return this;
        }
    }

    static {
        LongRunningRecognizeMetadata longRunningRecognizeMetadata = new LongRunningRecognizeMetadata();
        DEFAULT_INSTANCE = longRunningRecognizeMetadata;
        longRunningRecognizeMetadata.makeImmutable();
    }

    private LongRunningRecognizeMetadata() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLastUpdateTime() {
        this.lastUpdateTime_ = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearProgressPercent() {
        this.progressPercent_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStartTime() {
        this.startTime_ = null;
    }

    public static LongRunningRecognizeMetadata getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeLastUpdateTime(Timestamp timestamp) {
        Timestamp timestamp2 = this.lastUpdateTime_;
        if (timestamp2 == null || timestamp2 == Timestamp.getDefaultInstance()) {
            this.lastUpdateTime_ = timestamp;
        } else {
            this.lastUpdateTime_ = Timestamp.newBuilder(this.lastUpdateTime_).mergeFrom(timestamp).buildPartial();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeStartTime(Timestamp timestamp) {
        Timestamp timestamp2 = this.startTime_;
        if (timestamp2 == null || timestamp2 == Timestamp.getDefaultInstance()) {
            this.startTime_ = timestamp;
        } else {
            this.startTime_ = Timestamp.newBuilder(this.startTime_).mergeFrom(timestamp).buildPartial();
        }
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static LongRunningRecognizeMetadata parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (LongRunningRecognizeMetadata) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LongRunningRecognizeMetadata parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (LongRunningRecognizeMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Parser<LongRunningRecognizeMetadata> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLastUpdateTime(Timestamp timestamp) {
        timestamp.getClass();
        this.lastUpdateTime_ = timestamp;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProgressPercent(int i7) {
        this.progressPercent_ = i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStartTime(Timestamp timestamp) {
        timestamp.getClass();
        this.startTime_ = timestamp;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        boolean z6 = false;
        AnonymousClass1 anonymousClass1 = null;
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new LongRunningRecognizeMetadata();
            case 2:
                return DEFAULT_INSTANCE;
            case 3:
                return null;
            case 4:
                return new Builder(anonymousClass1);
            case 5:
                GeneratedMessageLite.Visitor visitor = (GeneratedMessageLite.Visitor) obj;
                LongRunningRecognizeMetadata longRunningRecognizeMetadata = (LongRunningRecognizeMetadata) obj2;
                int i7 = this.progressPercent_;
                boolean z7 = i7 != 0;
                int i8 = longRunningRecognizeMetadata.progressPercent_;
                this.progressPercent_ = visitor.visitInt(z7, i7, i8 != 0, i8);
                this.startTime_ = (Timestamp) visitor.visitMessage(this.startTime_, longRunningRecognizeMetadata.startTime_);
                this.lastUpdateTime_ = (Timestamp) visitor.visitMessage(this.lastUpdateTime_, longRunningRecognizeMetadata.lastUpdateTime_);
                GeneratedMessageLite.MergeFromVisitor mergeFromVisitor = GeneratedMessageLite.MergeFromVisitor.INSTANCE;
                return this;
            case 6:
                CodedInputStream codedInputStream = (CodedInputStream) obj;
                ExtensionRegistryLite extensionRegistryLite = (ExtensionRegistryLite) obj2;
                while (!z6) {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag != 0) {
                            if (tag == 8) {
                                this.progressPercent_ = codedInputStream.readInt32();
                            } else if (tag == 18) {
                                Timestamp timestamp = this.startTime_;
                                Timestamp.Builder builder = timestamp != null ? timestamp.toBuilder() : null;
                                Timestamp timestamp2 = (Timestamp) codedInputStream.readMessage(Timestamp.parser(), extensionRegistryLite);
                                this.startTime_ = timestamp2;
                                if (builder != null) {
                                    builder.mergeFrom(timestamp2);
                                    this.startTime_ = builder.buildPartial();
                                }
                            } else if (tag == 26) {
                                Timestamp timestamp3 = this.lastUpdateTime_;
                                Timestamp.Builder builder2 = timestamp3 != null ? timestamp3.toBuilder() : null;
                                Timestamp timestamp4 = (Timestamp) codedInputStream.readMessage(Timestamp.parser(), extensionRegistryLite);
                                this.lastUpdateTime_ = timestamp4;
                                if (builder2 != null) {
                                    builder2.mergeFrom(timestamp4);
                                    this.lastUpdateTime_ = builder2.buildPartial();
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
                    synchronized (LongRunningRecognizeMetadata.class) {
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

    @Override // com.google.cloud.speech.v1.LongRunningRecognizeMetadataOrBuilder
    public Timestamp getLastUpdateTime() {
        Timestamp timestamp = this.lastUpdateTime_;
        return timestamp == null ? Timestamp.getDefaultInstance() : timestamp;
    }

    @Override // com.google.cloud.speech.v1.LongRunningRecognizeMetadataOrBuilder
    public int getProgressPercent() {
        return this.progressPercent_;
    }

    @Override // com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i7 = this.memoizedSerializedSize;
        if (i7 != -1) {
            return i7;
        }
        int i8 = this.progressPercent_;
        int iComputeInt32Size = i8 != 0 ? CodedOutputStream.computeInt32Size(1, i8) : 0;
        if (this.startTime_ != null) {
            iComputeInt32Size += CodedOutputStream.computeMessageSize(2, getStartTime());
        }
        if (this.lastUpdateTime_ != null) {
            iComputeInt32Size += CodedOutputStream.computeMessageSize(3, getLastUpdateTime());
        }
        this.memoizedSerializedSize = iComputeInt32Size;
        return iComputeInt32Size;
    }

    @Override // com.google.cloud.speech.v1.LongRunningRecognizeMetadataOrBuilder
    public Timestamp getStartTime() {
        Timestamp timestamp = this.startTime_;
        return timestamp == null ? Timestamp.getDefaultInstance() : timestamp;
    }

    @Override // com.google.cloud.speech.v1.LongRunningRecognizeMetadataOrBuilder
    public boolean hasLastUpdateTime() {
        return this.lastUpdateTime_ != null;
    }

    @Override // com.google.cloud.speech.v1.LongRunningRecognizeMetadataOrBuilder
    public boolean hasStartTime() {
        return this.startTime_ != null;
    }

    @Override // com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        int i7 = this.progressPercent_;
        if (i7 != 0) {
            codedOutputStream.writeInt32(1, i7);
        }
        if (this.startTime_ != null) {
            codedOutputStream.writeMessage(2, getStartTime());
        }
        if (this.lastUpdateTime_ != null) {
            codedOutputStream.writeMessage(3, getLastUpdateTime());
        }
    }

    public static Builder newBuilder(LongRunningRecognizeMetadata longRunningRecognizeMetadata) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(longRunningRecognizeMetadata);
    }

    public static LongRunningRecognizeMetadata parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LongRunningRecognizeMetadata) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static LongRunningRecognizeMetadata parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LongRunningRecognizeMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static LongRunningRecognizeMetadata parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (LongRunningRecognizeMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLastUpdateTime(Timestamp.Builder builder) {
        this.lastUpdateTime_ = builder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStartTime(Timestamp.Builder builder) {
        this.startTime_ = builder.build();
    }

    public static LongRunningRecognizeMetadata parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LongRunningRecognizeMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static LongRunningRecognizeMetadata parseFrom(InputStream inputStream) throws IOException {
        return (LongRunningRecognizeMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LongRunningRecognizeMetadata parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LongRunningRecognizeMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static LongRunningRecognizeMetadata parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (LongRunningRecognizeMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static LongRunningRecognizeMetadata parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LongRunningRecognizeMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
