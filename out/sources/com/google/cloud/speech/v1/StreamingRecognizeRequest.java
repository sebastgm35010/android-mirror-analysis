package com.google.cloud.speech.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLite;
import com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public final class StreamingRecognizeRequest extends GeneratedMessageLite<StreamingRecognizeRequest, Builder> implements StreamingRecognizeRequestOrBuilder {
    public static final int AUDIO_CONTENT_FIELD_NUMBER = 2;
    private static final StreamingRecognizeRequest DEFAULT_INSTANCE;
    private static volatile Parser<StreamingRecognizeRequest> PARSER = null;
    public static final int STREAMING_CONFIG_FIELD_NUMBER = 1;
    private int streamingRequestCase_ = 0;
    private Object streamingRequest_;

    /* JADX INFO: renamed from: com.google.cloud.speech.v1.StreamingRecognizeRequest$1, reason: invalid class name */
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

    public static final class Builder extends GeneratedMessageLite.Builder<StreamingRecognizeRequest, Builder> implements StreamingRecognizeRequestOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        public Builder clearAudioContent() {
            copyOnWrite();
            ((StreamingRecognizeRequest) this.instance).clearAudioContent();
            return this;
        }

        public Builder clearStreamingConfig() {
            copyOnWrite();
            ((StreamingRecognizeRequest) this.instance).clearStreamingConfig();
            return this;
        }

        public Builder clearStreamingRequest() {
            copyOnWrite();
            ((StreamingRecognizeRequest) this.instance).clearStreamingRequest();
            return this;
        }

        @Override // com.google.cloud.speech.v1.StreamingRecognizeRequestOrBuilder
        public ByteString getAudioContent() {
            return ((StreamingRecognizeRequest) this.instance).getAudioContent();
        }

        @Override // com.google.cloud.speech.v1.StreamingRecognizeRequestOrBuilder
        public StreamingRecognitionConfig getStreamingConfig() {
            return ((StreamingRecognizeRequest) this.instance).getStreamingConfig();
        }

        @Override // com.google.cloud.speech.v1.StreamingRecognizeRequestOrBuilder
        public StreamingRequestCase getStreamingRequestCase() {
            return ((StreamingRecognizeRequest) this.instance).getStreamingRequestCase();
        }

        public Builder mergeStreamingConfig(StreamingRecognitionConfig streamingRecognitionConfig) {
            copyOnWrite();
            ((StreamingRecognizeRequest) this.instance).mergeStreamingConfig(streamingRecognitionConfig);
            return this;
        }

        public Builder setAudioContent(ByteString byteString) {
            copyOnWrite();
            ((StreamingRecognizeRequest) this.instance).setAudioContent(byteString);
            return this;
        }

        public Builder setStreamingConfig(StreamingRecognitionConfig streamingRecognitionConfig) {
            copyOnWrite();
            ((StreamingRecognizeRequest) this.instance).setStreamingConfig(streamingRecognitionConfig);
            return this;
        }

        private Builder() {
            super(StreamingRecognizeRequest.DEFAULT_INSTANCE);
        }

        public Builder setStreamingConfig(StreamingRecognitionConfig.Builder builder) {
            copyOnWrite();
            ((StreamingRecognizeRequest) this.instance).setStreamingConfig(builder);
            return this;
        }
    }

    public enum StreamingRequestCase implements Internal.EnumLite {
        STREAMING_CONFIG(1),
        AUDIO_CONTENT(2),
        STREAMINGREQUEST_NOT_SET(0);

        private final int value;

        StreamingRequestCase(int i7) {
            this.value = i7;
        }

        public static StreamingRequestCase forNumber(int i7) {
            if (i7 == 0) {
                return STREAMINGREQUEST_NOT_SET;
            }
            if (i7 == 1) {
                return STREAMING_CONFIG;
            }
            if (i7 != 2) {
                return null;
            }
            return AUDIO_CONTENT;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public int getNumber() {
            return this.value;
        }

        @Deprecated
        public static StreamingRequestCase valueOf(int i7) {
            return forNumber(i7);
        }
    }

    static {
        StreamingRecognizeRequest streamingRecognizeRequest = new StreamingRecognizeRequest();
        DEFAULT_INSTANCE = streamingRecognizeRequest;
        streamingRecognizeRequest.makeImmutable();
    }

    private StreamingRecognizeRequest() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAudioContent() {
        if (this.streamingRequestCase_ == 2) {
            this.streamingRequestCase_ = 0;
            this.streamingRequest_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStreamingConfig() {
        if (this.streamingRequestCase_ == 1) {
            this.streamingRequestCase_ = 0;
            this.streamingRequest_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStreamingRequest() {
        this.streamingRequestCase_ = 0;
        this.streamingRequest_ = null;
    }

    public static StreamingRecognizeRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeStreamingConfig(StreamingRecognitionConfig streamingRecognitionConfig) {
        if (this.streamingRequestCase_ != 1 || this.streamingRequest_ == StreamingRecognitionConfig.getDefaultInstance()) {
            this.streamingRequest_ = streamingRecognitionConfig;
        } else {
            this.streamingRequest_ = StreamingRecognitionConfig.newBuilder((StreamingRecognitionConfig) this.streamingRequest_).mergeFrom(streamingRecognitionConfig).buildPartial();
        }
        this.streamingRequestCase_ = 1;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static StreamingRecognizeRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (StreamingRecognizeRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static StreamingRecognizeRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (StreamingRecognizeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Parser<StreamingRecognizeRequest> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAudioContent(ByteString byteString) {
        byteString.getClass();
        this.streamingRequestCase_ = 2;
        this.streamingRequest_ = byteString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStreamingConfig(StreamingRecognitionConfig streamingRecognitionConfig) {
        streamingRecognitionConfig.getClass();
        this.streamingRequest_ = streamingRecognitionConfig;
        this.streamingRequestCase_ = 1;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        int i7;
        AnonymousClass1 anonymousClass1 = null;
        boolean z6 = false;
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new StreamingRecognizeRequest();
            case 2:
                return DEFAULT_INSTANCE;
            case 3:
                return null;
            case 4:
                return new Builder(anonymousClass1);
            case 5:
                GeneratedMessageLite.Visitor visitor = (GeneratedMessageLite.Visitor) obj;
                StreamingRecognizeRequest streamingRecognizeRequest = (StreamingRecognizeRequest) obj2;
                int iOrdinal = streamingRecognizeRequest.getStreamingRequestCase().ordinal();
                if (iOrdinal == 0) {
                    this.streamingRequest_ = visitor.visitOneofMessage(this.streamingRequestCase_ == 1, this.streamingRequest_, streamingRecognizeRequest.streamingRequest_);
                } else if (iOrdinal == 1) {
                    this.streamingRequest_ = visitor.visitOneofByteString(this.streamingRequestCase_ == 2, this.streamingRequest_, streamingRecognizeRequest.streamingRequest_);
                } else if (iOrdinal == 2) {
                    visitor.visitOneofNotSet(this.streamingRequestCase_ != 0);
                }
                if (visitor == GeneratedMessageLite.MergeFromVisitor.INSTANCE && (i7 = streamingRecognizeRequest.streamingRequestCase_) != 0) {
                    this.streamingRequestCase_ = i7;
                }
                return this;
            case 6:
                CodedInputStream codedInputStream = (CodedInputStream) obj;
                ExtensionRegistryLite extensionRegistryLite = (ExtensionRegistryLite) obj2;
                while (!z6) {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag != 0) {
                            if (tag == 10) {
                                StreamingRecognitionConfig.Builder builder = this.streamingRequestCase_ == 1 ? ((StreamingRecognitionConfig) this.streamingRequest_).toBuilder() : null;
                                MessageLite message = codedInputStream.readMessage(StreamingRecognitionConfig.parser(), extensionRegistryLite);
                                this.streamingRequest_ = message;
                                if (builder != null) {
                                    builder.mergeFrom((StreamingRecognitionConfig) message);
                                    this.streamingRequest_ = builder.buildPartial();
                                }
                                this.streamingRequestCase_ = 1;
                            } else if (tag == 18) {
                                this.streamingRequestCase_ = 2;
                                this.streamingRequest_ = codedInputStream.readBytes();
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
                    synchronized (StreamingRecognizeRequest.class) {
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

    @Override // com.google.cloud.speech.v1.StreamingRecognizeRequestOrBuilder
    public ByteString getAudioContent() {
        return this.streamingRequestCase_ == 2 ? (ByteString) this.streamingRequest_ : ByteString.EMPTY;
    }

    @Override // com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i7 = this.memoizedSerializedSize;
        if (i7 != -1) {
            return i7;
        }
        int iComputeMessageSize = this.streamingRequestCase_ == 1 ? CodedOutputStream.computeMessageSize(1, (StreamingRecognitionConfig) this.streamingRequest_) : 0;
        if (this.streamingRequestCase_ == 2) {
            iComputeMessageSize += CodedOutputStream.computeBytesSize(2, (ByteString) this.streamingRequest_);
        }
        this.memoizedSerializedSize = iComputeMessageSize;
        return iComputeMessageSize;
    }

    @Override // com.google.cloud.speech.v1.StreamingRecognizeRequestOrBuilder
    public StreamingRecognitionConfig getStreamingConfig() {
        return this.streamingRequestCase_ == 1 ? (StreamingRecognitionConfig) this.streamingRequest_ : StreamingRecognitionConfig.getDefaultInstance();
    }

    @Override // com.google.cloud.speech.v1.StreamingRecognizeRequestOrBuilder
    public StreamingRequestCase getStreamingRequestCase() {
        return StreamingRequestCase.forNumber(this.streamingRequestCase_);
    }

    @Override // com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (this.streamingRequestCase_ == 1) {
            codedOutputStream.writeMessage(1, (StreamingRecognitionConfig) this.streamingRequest_);
        }
        if (this.streamingRequestCase_ == 2) {
            codedOutputStream.writeBytes(2, (ByteString) this.streamingRequest_);
        }
    }

    public static Builder newBuilder(StreamingRecognizeRequest streamingRecognizeRequest) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(streamingRecognizeRequest);
    }

    public static StreamingRecognizeRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (StreamingRecognizeRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static StreamingRecognizeRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (StreamingRecognizeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static StreamingRecognizeRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (StreamingRecognizeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static StreamingRecognizeRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (StreamingRecognizeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStreamingConfig(StreamingRecognitionConfig.Builder builder) {
        this.streamingRequest_ = builder.build();
        this.streamingRequestCase_ = 1;
    }

    public static StreamingRecognizeRequest parseFrom(InputStream inputStream) throws IOException {
        return (StreamingRecognizeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static StreamingRecognizeRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (StreamingRecognizeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static StreamingRecognizeRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (StreamingRecognizeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static StreamingRecognizeRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (StreamingRecognizeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
