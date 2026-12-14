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
public final class LongRunningRecognizeRequest extends GeneratedMessageLite<LongRunningRecognizeRequest, Builder> implements LongRunningRecognizeRequestOrBuilder {
    public static final int AUDIO_FIELD_NUMBER = 2;
    public static final int CONFIG_FIELD_NUMBER = 1;
    private static final LongRunningRecognizeRequest DEFAULT_INSTANCE;
    private static volatile Parser<LongRunningRecognizeRequest> PARSER;
    private RecognitionAudio audio_;
    private RecognitionConfig config_;

    /* JADX INFO: renamed from: com.google.cloud.speech.v1.LongRunningRecognizeRequest$1, reason: invalid class name */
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

    public static final class Builder extends GeneratedMessageLite.Builder<LongRunningRecognizeRequest, Builder> implements LongRunningRecognizeRequestOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        public Builder clearAudio() {
            copyOnWrite();
            ((LongRunningRecognizeRequest) this.instance).clearAudio();
            return this;
        }

        public Builder clearConfig() {
            copyOnWrite();
            ((LongRunningRecognizeRequest) this.instance).clearConfig();
            return this;
        }

        @Override // com.google.cloud.speech.v1.LongRunningRecognizeRequestOrBuilder
        public RecognitionAudio getAudio() {
            return ((LongRunningRecognizeRequest) this.instance).getAudio();
        }

        @Override // com.google.cloud.speech.v1.LongRunningRecognizeRequestOrBuilder
        public RecognitionConfig getConfig() {
            return ((LongRunningRecognizeRequest) this.instance).getConfig();
        }

        @Override // com.google.cloud.speech.v1.LongRunningRecognizeRequestOrBuilder
        public boolean hasAudio() {
            return ((LongRunningRecognizeRequest) this.instance).hasAudio();
        }

        @Override // com.google.cloud.speech.v1.LongRunningRecognizeRequestOrBuilder
        public boolean hasConfig() {
            return ((LongRunningRecognizeRequest) this.instance).hasConfig();
        }

        public Builder mergeAudio(RecognitionAudio recognitionAudio) {
            copyOnWrite();
            ((LongRunningRecognizeRequest) this.instance).mergeAudio(recognitionAudio);
            return this;
        }

        public Builder mergeConfig(RecognitionConfig recognitionConfig) {
            copyOnWrite();
            ((LongRunningRecognizeRequest) this.instance).mergeConfig(recognitionConfig);
            return this;
        }

        public Builder setAudio(RecognitionAudio recognitionAudio) {
            copyOnWrite();
            ((LongRunningRecognizeRequest) this.instance).setAudio(recognitionAudio);
            return this;
        }

        public Builder setConfig(RecognitionConfig recognitionConfig) {
            copyOnWrite();
            ((LongRunningRecognizeRequest) this.instance).setConfig(recognitionConfig);
            return this;
        }

        private Builder() {
            super(LongRunningRecognizeRequest.DEFAULT_INSTANCE);
        }

        public Builder setAudio(RecognitionAudio.Builder builder) {
            copyOnWrite();
            ((LongRunningRecognizeRequest) this.instance).setAudio(builder);
            return this;
        }

        public Builder setConfig(RecognitionConfig.Builder builder) {
            copyOnWrite();
            ((LongRunningRecognizeRequest) this.instance).setConfig(builder);
            return this;
        }
    }

    static {
        LongRunningRecognizeRequest longRunningRecognizeRequest = new LongRunningRecognizeRequest();
        DEFAULT_INSTANCE = longRunningRecognizeRequest;
        longRunningRecognizeRequest.makeImmutable();
    }

    private LongRunningRecognizeRequest() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAudio() {
        this.audio_ = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearConfig() {
        this.config_ = null;
    }

    public static LongRunningRecognizeRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeAudio(RecognitionAudio recognitionAudio) {
        RecognitionAudio recognitionAudio2 = this.audio_;
        if (recognitionAudio2 == null || recognitionAudio2 == RecognitionAudio.getDefaultInstance()) {
            this.audio_ = recognitionAudio;
        } else {
            this.audio_ = RecognitionAudio.newBuilder(this.audio_).mergeFrom(recognitionAudio).buildPartial();
        }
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

    public static LongRunningRecognizeRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (LongRunningRecognizeRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LongRunningRecognizeRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (LongRunningRecognizeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Parser<LongRunningRecognizeRequest> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAudio(RecognitionAudio recognitionAudio) {
        recognitionAudio.getClass();
        this.audio_ = recognitionAudio;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setConfig(RecognitionConfig recognitionConfig) {
        recognitionConfig.getClass();
        this.config_ = recognitionConfig;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        AnonymousClass1 anonymousClass1 = null;
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new LongRunningRecognizeRequest();
            case 2:
                return DEFAULT_INSTANCE;
            case 3:
                return null;
            case 4:
                return new Builder(anonymousClass1);
            case 5:
                GeneratedMessageLite.Visitor visitor = (GeneratedMessageLite.Visitor) obj;
                LongRunningRecognizeRequest longRunningRecognizeRequest = (LongRunningRecognizeRequest) obj2;
                this.config_ = (RecognitionConfig) visitor.visitMessage(this.config_, longRunningRecognizeRequest.config_);
                this.audio_ = (RecognitionAudio) visitor.visitMessage(this.audio_, longRunningRecognizeRequest.audio_);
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
                                RecognitionConfig recognitionConfig = this.config_;
                                RecognitionConfig.Builder builder = recognitionConfig != null ? recognitionConfig.toBuilder() : null;
                                RecognitionConfig recognitionConfig2 = (RecognitionConfig) codedInputStream.readMessage(RecognitionConfig.parser(), extensionRegistryLite);
                                this.config_ = recognitionConfig2;
                                if (builder != null) {
                                    builder.mergeFrom(recognitionConfig2);
                                    this.config_ = builder.buildPartial();
                                }
                            } else if (tag == 18) {
                                RecognitionAudio recognitionAudio = this.audio_;
                                RecognitionAudio.Builder builder2 = recognitionAudio != null ? recognitionAudio.toBuilder() : null;
                                RecognitionAudio recognitionAudio2 = (RecognitionAudio) codedInputStream.readMessage(RecognitionAudio.parser(), extensionRegistryLite);
                                this.audio_ = recognitionAudio2;
                                if (builder2 != null) {
                                    builder2.mergeFrom(recognitionAudio2);
                                    this.audio_ = builder2.buildPartial();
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
                    synchronized (LongRunningRecognizeRequest.class) {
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

    @Override // com.google.cloud.speech.v1.LongRunningRecognizeRequestOrBuilder
    public RecognitionAudio getAudio() {
        RecognitionAudio recognitionAudio = this.audio_;
        return recognitionAudio == null ? RecognitionAudio.getDefaultInstance() : recognitionAudio;
    }

    @Override // com.google.cloud.speech.v1.LongRunningRecognizeRequestOrBuilder
    public RecognitionConfig getConfig() {
        RecognitionConfig recognitionConfig = this.config_;
        return recognitionConfig == null ? RecognitionConfig.getDefaultInstance() : recognitionConfig;
    }

    @Override // com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i7 = this.memoizedSerializedSize;
        if (i7 != -1) {
            return i7;
        }
        int iComputeMessageSize = this.config_ != null ? CodedOutputStream.computeMessageSize(1, getConfig()) : 0;
        if (this.audio_ != null) {
            iComputeMessageSize += CodedOutputStream.computeMessageSize(2, getAudio());
        }
        this.memoizedSerializedSize = iComputeMessageSize;
        return iComputeMessageSize;
    }

    @Override // com.google.cloud.speech.v1.LongRunningRecognizeRequestOrBuilder
    public boolean hasAudio() {
        return this.audio_ != null;
    }

    @Override // com.google.cloud.speech.v1.LongRunningRecognizeRequestOrBuilder
    public boolean hasConfig() {
        return this.config_ != null;
    }

    @Override // com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (this.config_ != null) {
            codedOutputStream.writeMessage(1, getConfig());
        }
        if (this.audio_ != null) {
            codedOutputStream.writeMessage(2, getAudio());
        }
    }

    public static Builder newBuilder(LongRunningRecognizeRequest longRunningRecognizeRequest) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(longRunningRecognizeRequest);
    }

    public static LongRunningRecognizeRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LongRunningRecognizeRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static LongRunningRecognizeRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LongRunningRecognizeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static LongRunningRecognizeRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (LongRunningRecognizeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAudio(RecognitionAudio.Builder builder) {
        this.audio_ = builder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setConfig(RecognitionConfig.Builder builder) {
        this.config_ = builder.build();
    }

    public static LongRunningRecognizeRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LongRunningRecognizeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static LongRunningRecognizeRequest parseFrom(InputStream inputStream) throws IOException {
        return (LongRunningRecognizeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LongRunningRecognizeRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LongRunningRecognizeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static LongRunningRecognizeRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (LongRunningRecognizeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static LongRunningRecognizeRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LongRunningRecognizeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
