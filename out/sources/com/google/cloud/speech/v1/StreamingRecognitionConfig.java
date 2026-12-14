package com.google.cloud.speech.v1;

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
public final class StreamingRecognitionConfig extends GeneratedMessageLite<StreamingRecognitionConfig, Builder> implements StreamingRecognitionConfigOrBuilder {
    public static final int CONFIG_FIELD_NUMBER = 1;
    private static final StreamingRecognitionConfig DEFAULT_INSTANCE;
    public static final int INTERIM_RESULTS_FIELD_NUMBER = 3;
    private static volatile Parser<StreamingRecognitionConfig> PARSER = null;
    public static final int SINGLE_UTTERANCE_FIELD_NUMBER = 2;
    private RecognitionConfig config_;
    private boolean interimResults_;
    private boolean singleUtterance_;

    /* JADX INFO: renamed from: com.google.cloud.speech.v1.StreamingRecognitionConfig$1, reason: invalid class name */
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

    public static final class Builder extends GeneratedMessageLite.Builder<StreamingRecognitionConfig, Builder> implements StreamingRecognitionConfigOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        public Builder clearConfig() {
            copyOnWrite();
            ((StreamingRecognitionConfig) this.instance).clearConfig();
            return this;
        }

        public Builder clearInterimResults() {
            copyOnWrite();
            ((StreamingRecognitionConfig) this.instance).clearInterimResults();
            return this;
        }

        public Builder clearSingleUtterance() {
            copyOnWrite();
            ((StreamingRecognitionConfig) this.instance).clearSingleUtterance();
            return this;
        }

        @Override // com.google.cloud.speech.v1.StreamingRecognitionConfigOrBuilder
        public RecognitionConfig getConfig() {
            return ((StreamingRecognitionConfig) this.instance).getConfig();
        }

        @Override // com.google.cloud.speech.v1.StreamingRecognitionConfigOrBuilder
        public boolean getInterimResults() {
            return ((StreamingRecognitionConfig) this.instance).getInterimResults();
        }

        @Override // com.google.cloud.speech.v1.StreamingRecognitionConfigOrBuilder
        public boolean getSingleUtterance() {
            return ((StreamingRecognitionConfig) this.instance).getSingleUtterance();
        }

        @Override // com.google.cloud.speech.v1.StreamingRecognitionConfigOrBuilder
        public boolean hasConfig() {
            return ((StreamingRecognitionConfig) this.instance).hasConfig();
        }

        public Builder mergeConfig(RecognitionConfig recognitionConfig) {
            copyOnWrite();
            ((StreamingRecognitionConfig) this.instance).mergeConfig(recognitionConfig);
            return this;
        }

        public Builder setConfig(RecognitionConfig recognitionConfig) {
            copyOnWrite();
            ((StreamingRecognitionConfig) this.instance).setConfig(recognitionConfig);
            return this;
        }

        public Builder setInterimResults(boolean z6) {
            copyOnWrite();
            ((StreamingRecognitionConfig) this.instance).setInterimResults(z6);
            return this;
        }

        public Builder setSingleUtterance(boolean z6) {
            copyOnWrite();
            ((StreamingRecognitionConfig) this.instance).setSingleUtterance(z6);
            return this;
        }

        private Builder() {
            super(StreamingRecognitionConfig.DEFAULT_INSTANCE);
        }

        public Builder setConfig(RecognitionConfig.Builder builder) {
            copyOnWrite();
            ((StreamingRecognitionConfig) this.instance).setConfig(builder);
            return this;
        }
    }

    static {
        StreamingRecognitionConfig streamingRecognitionConfig = new StreamingRecognitionConfig();
        DEFAULT_INSTANCE = streamingRecognitionConfig;
        streamingRecognitionConfig.makeImmutable();
    }

    private StreamingRecognitionConfig() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearConfig() {
        this.config_ = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearInterimResults() {
        this.interimResults_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSingleUtterance() {
        this.singleUtterance_ = false;
    }

    public static StreamingRecognitionConfig getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeConfig(RecognitionConfig recognitionConfig) {
        RecognitionConfig recognitionConfig2 = this.config_;
        if (recognitionConfig2 == null || recognitionConfig2 == RecognitionConfig.getDefaultInstance()) {
            this.config_ = recognitionConfig;
        } else {
            this.config_ = RecognitionConfig.newBuilder(this.config_).mergeFrom(recognitionConfig).buildPartial();
        }
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static StreamingRecognitionConfig parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (StreamingRecognitionConfig) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static StreamingRecognitionConfig parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (StreamingRecognitionConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Parser<StreamingRecognitionConfig> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setConfig(RecognitionConfig recognitionConfig) {
        recognitionConfig.getClass();
        this.config_ = recognitionConfig;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setInterimResults(boolean z6) {
        this.interimResults_ = z6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSingleUtterance(boolean z6) {
        this.singleUtterance_ = z6;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        AnonymousClass1 anonymousClass1 = null;
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new StreamingRecognitionConfig();
            case 2:
                return DEFAULT_INSTANCE;
            case 3:
                return null;
            case 4:
                return new Builder(anonymousClass1);
            case 5:
                GeneratedMessageLite.Visitor visitor = (GeneratedMessageLite.Visitor) obj;
                StreamingRecognitionConfig streamingRecognitionConfig = (StreamingRecognitionConfig) obj2;
                this.config_ = (RecognitionConfig) visitor.visitMessage(this.config_, streamingRecognitionConfig.config_);
                boolean z6 = this.singleUtterance_;
                boolean z7 = streamingRecognitionConfig.singleUtterance_;
                this.singleUtterance_ = visitor.visitBoolean(z6, z6, z7, z7);
                boolean z8 = this.interimResults_;
                boolean z9 = streamingRecognitionConfig.interimResults_;
                this.interimResults_ = visitor.visitBoolean(z8, z8, z9, z9);
                GeneratedMessageLite.MergeFromVisitor mergeFromVisitor = GeneratedMessageLite.MergeFromVisitor.INSTANCE;
                return this;
            case 6:
                CodedInputStream codedInputStream = (CodedInputStream) obj;
                ExtensionRegistryLite extensionRegistryLite = (ExtensionRegistryLite) obj2;
                boolean z10 = false;
                while (!z10) {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag != 0) {
                            if (tag == 10) {
                                RecognitionConfig recognitionConfig = this.config_;
                                RecognitionConfig.Builder builder = recognitionConfig != null ? recognitionConfig.toBuilder() : null;
                                RecognitionConfig recognitionConfig2 = (RecognitionConfig) codedInputStream.readMessage(RecognitionConfig.parser(), extensionRegistryLite);
                                this.config_ = recognitionConfig2;
                                if (builder != null) {
                                    builder.mergeFrom(recognitionConfig2);
                                    this.config_ = builder.buildPartial();
                                }
                            } else if (tag == 16) {
                                this.singleUtterance_ = codedInputStream.readBool();
                            } else if (tag == 24) {
                                this.interimResults_ = codedInputStream.readBool();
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
                    synchronized (StreamingRecognitionConfig.class) {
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

    @Override // com.google.cloud.speech.v1.StreamingRecognitionConfigOrBuilder
    public RecognitionConfig getConfig() {
        RecognitionConfig recognitionConfig = this.config_;
        return recognitionConfig == null ? RecognitionConfig.getDefaultInstance() : recognitionConfig;
    }

    @Override // com.google.cloud.speech.v1.StreamingRecognitionConfigOrBuilder
    public boolean getInterimResults() {
        return this.interimResults_;
    }

    @Override // com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i7 = this.memoizedSerializedSize;
        if (i7 != -1) {
            return i7;
        }
        int iComputeMessageSize = this.config_ != null ? CodedOutputStream.computeMessageSize(1, getConfig()) : 0;
        boolean z6 = this.singleUtterance_;
        if (z6) {
            iComputeMessageSize += CodedOutputStream.computeBoolSize(2, z6);
        }
        boolean z7 = this.interimResults_;
        if (z7) {
            iComputeMessageSize += CodedOutputStream.computeBoolSize(3, z7);
        }
        this.memoizedSerializedSize = iComputeMessageSize;
        return iComputeMessageSize;
    }

    @Override // com.google.cloud.speech.v1.StreamingRecognitionConfigOrBuilder
    public boolean getSingleUtterance() {
        return this.singleUtterance_;
    }

    @Override // com.google.cloud.speech.v1.StreamingRecognitionConfigOrBuilder
    public boolean hasConfig() {
        return this.config_ != null;
    }

    @Override // com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (this.config_ != null) {
            codedOutputStream.writeMessage(1, getConfig());
        }
        boolean z6 = this.singleUtterance_;
        if (z6) {
            codedOutputStream.writeBool(2, z6);
        }
        boolean z7 = this.interimResults_;
        if (z7) {
            codedOutputStream.writeBool(3, z7);
        }
    }

    public static Builder newBuilder(StreamingRecognitionConfig streamingRecognitionConfig) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(streamingRecognitionConfig);
    }

    public static StreamingRecognitionConfig parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (StreamingRecognitionConfig) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static StreamingRecognitionConfig parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (StreamingRecognitionConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static StreamingRecognitionConfig parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (StreamingRecognitionConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setConfig(RecognitionConfig.Builder builder) {
        this.config_ = builder.build();
    }

    public static StreamingRecognitionConfig parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (StreamingRecognitionConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static StreamingRecognitionConfig parseFrom(InputStream inputStream) throws IOException {
        return (StreamingRecognitionConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static StreamingRecognitionConfig parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (StreamingRecognitionConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static StreamingRecognitionConfig parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (StreamingRecognitionConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static StreamingRecognitionConfig parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (StreamingRecognitionConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
