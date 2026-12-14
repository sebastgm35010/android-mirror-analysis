package com.google.cloud.speech.v1;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.google.rpc.Status;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class StreamingRecognizeResponse extends GeneratedMessageLite<StreamingRecognizeResponse, Builder> implements StreamingRecognizeResponseOrBuilder {
    private static final StreamingRecognizeResponse DEFAULT_INSTANCE;
    public static final int ERROR_FIELD_NUMBER = 1;
    private static volatile Parser<StreamingRecognizeResponse> PARSER = null;
    public static final int RESULTS_FIELD_NUMBER = 2;
    public static final int SPEECH_EVENT_TYPE_FIELD_NUMBER = 4;
    private int bitField0_;
    private Status error_;
    private Internal.ProtobufList<StreamingRecognitionResult> results_ = GeneratedMessageLite.emptyProtobufList();
    private int speechEventType_;

    /* JADX INFO: renamed from: com.google.cloud.speech.v1.StreamingRecognizeResponse$1, reason: invalid class name */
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

    public static final class Builder extends GeneratedMessageLite.Builder<StreamingRecognizeResponse, Builder> implements StreamingRecognizeResponseOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        public Builder addAllResults(Iterable<? extends StreamingRecognitionResult> iterable) {
            copyOnWrite();
            ((StreamingRecognizeResponse) this.instance).addAllResults(iterable);
            return this;
        }

        public Builder addResults(StreamingRecognitionResult streamingRecognitionResult) {
            copyOnWrite();
            ((StreamingRecognizeResponse) this.instance).addResults(streamingRecognitionResult);
            return this;
        }

        public Builder clearError() {
            copyOnWrite();
            ((StreamingRecognizeResponse) this.instance).clearError();
            return this;
        }

        public Builder clearResults() {
            copyOnWrite();
            ((StreamingRecognizeResponse) this.instance).clearResults();
            return this;
        }

        public Builder clearSpeechEventType() {
            copyOnWrite();
            ((StreamingRecognizeResponse) this.instance).clearSpeechEventType();
            return this;
        }

        @Override // com.google.cloud.speech.v1.StreamingRecognizeResponseOrBuilder
        public Status getError() {
            return ((StreamingRecognizeResponse) this.instance).getError();
        }

        @Override // com.google.cloud.speech.v1.StreamingRecognizeResponseOrBuilder
        public StreamingRecognitionResult getResults(int i7) {
            return ((StreamingRecognizeResponse) this.instance).getResults(i7);
        }

        @Override // com.google.cloud.speech.v1.StreamingRecognizeResponseOrBuilder
        public int getResultsCount() {
            return ((StreamingRecognizeResponse) this.instance).getResultsCount();
        }

        @Override // com.google.cloud.speech.v1.StreamingRecognizeResponseOrBuilder
        public List<StreamingRecognitionResult> getResultsList() {
            return Collections.unmodifiableList(((StreamingRecognizeResponse) this.instance).getResultsList());
        }

        @Override // com.google.cloud.speech.v1.StreamingRecognizeResponseOrBuilder
        public SpeechEventType getSpeechEventType() {
            return ((StreamingRecognizeResponse) this.instance).getSpeechEventType();
        }

        @Override // com.google.cloud.speech.v1.StreamingRecognizeResponseOrBuilder
        public int getSpeechEventTypeValue() {
            return ((StreamingRecognizeResponse) this.instance).getSpeechEventTypeValue();
        }

        @Override // com.google.cloud.speech.v1.StreamingRecognizeResponseOrBuilder
        public boolean hasError() {
            return ((StreamingRecognizeResponse) this.instance).hasError();
        }

        public Builder mergeError(Status status) {
            copyOnWrite();
            ((StreamingRecognizeResponse) this.instance).mergeError(status);
            return this;
        }

        public Builder removeResults(int i7) {
            copyOnWrite();
            ((StreamingRecognizeResponse) this.instance).removeResults(i7);
            return this;
        }

        public Builder setError(Status status) {
            copyOnWrite();
            ((StreamingRecognizeResponse) this.instance).setError(status);
            return this;
        }

        public Builder setResults(int i7, StreamingRecognitionResult streamingRecognitionResult) {
            copyOnWrite();
            ((StreamingRecognizeResponse) this.instance).setResults(i7, streamingRecognitionResult);
            return this;
        }

        public Builder setSpeechEventType(SpeechEventType speechEventType) {
            copyOnWrite();
            ((StreamingRecognizeResponse) this.instance).setSpeechEventType(speechEventType);
            return this;
        }

        public Builder setSpeechEventTypeValue(int i7) {
            copyOnWrite();
            ((StreamingRecognizeResponse) this.instance).setSpeechEventTypeValue(i7);
            return this;
        }

        private Builder() {
            super(StreamingRecognizeResponse.DEFAULT_INSTANCE);
        }

        public Builder addResults(int i7, StreamingRecognitionResult streamingRecognitionResult) {
            copyOnWrite();
            ((StreamingRecognizeResponse) this.instance).addResults(i7, streamingRecognitionResult);
            return this;
        }

        public Builder setError(Status.Builder builder) {
            copyOnWrite();
            ((StreamingRecognizeResponse) this.instance).setError(builder);
            return this;
        }

        public Builder setResults(int i7, StreamingRecognitionResult.Builder builder) {
            copyOnWrite();
            ((StreamingRecognizeResponse) this.instance).setResults(i7, builder);
            return this;
        }

        public Builder addResults(StreamingRecognitionResult.Builder builder) {
            copyOnWrite();
            ((StreamingRecognizeResponse) this.instance).addResults(builder);
            return this;
        }

        public Builder addResults(int i7, StreamingRecognitionResult.Builder builder) {
            copyOnWrite();
            ((StreamingRecognizeResponse) this.instance).addResults(i7, builder);
            return this;
        }
    }

    public enum SpeechEventType implements Internal.EnumLite {
        SPEECH_EVENT_UNSPECIFIED(0),
        END_OF_SINGLE_UTTERANCE(1),
        UNRECOGNIZED(-1);

        public static final int END_OF_SINGLE_UTTERANCE_VALUE = 1;
        public static final int SPEECH_EVENT_UNSPECIFIED_VALUE = 0;
        private static final Internal.EnumLiteMap<SpeechEventType> internalValueMap = new Internal.EnumLiteMap<SpeechEventType>() { // from class: com.google.cloud.speech.v1.StreamingRecognizeResponse.SpeechEventType.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public SpeechEventType findValueByNumber(int i7) {
                return SpeechEventType.forNumber(i7);
            }
        };
        private final int value;

        SpeechEventType(int i7) {
            this.value = i7;
        }

        public static SpeechEventType forNumber(int i7) {
            if (i7 == 0) {
                return SPEECH_EVENT_UNSPECIFIED;
            }
            if (i7 != 1) {
                return null;
            }
            return END_OF_SINGLE_UTTERANCE;
        }

        public static Internal.EnumLiteMap<SpeechEventType> internalGetValueMap() {
            return internalValueMap;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static SpeechEventType valueOf(int i7) {
            return forNumber(i7);
        }
    }

    static {
        StreamingRecognizeResponse streamingRecognizeResponse = new StreamingRecognizeResponse();
        DEFAULT_INSTANCE = streamingRecognizeResponse;
        streamingRecognizeResponse.makeImmutable();
    }

    private StreamingRecognizeResponse() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllResults(Iterable<? extends StreamingRecognitionResult> iterable) {
        ensureResultsIsMutable();
        AbstractMessageLite.addAll(iterable, this.results_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addResults(StreamingRecognitionResult streamingRecognitionResult) {
        streamingRecognitionResult.getClass();
        ensureResultsIsMutable();
        this.results_.add(streamingRecognitionResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearError() {
        this.error_ = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResults() {
        this.results_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSpeechEventType() {
        this.speechEventType_ = 0;
    }

    private void ensureResultsIsMutable() {
        if (this.results_.isModifiable()) {
            return;
        }
        this.results_ = GeneratedMessageLite.mutableCopy(this.results_);
    }

    public static StreamingRecognizeResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeError(Status status) {
        Status status2 = this.error_;
        if (status2 == null || status2 == Status.getDefaultInstance()) {
            this.error_ = status;
        } else {
            this.error_ = Status.newBuilder(this.error_).mergeFrom(status).buildPartial();
        }
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static StreamingRecognizeResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (StreamingRecognizeResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static StreamingRecognizeResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (StreamingRecognizeResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Parser<StreamingRecognizeResponse> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeResults(int i7) {
        ensureResultsIsMutable();
        this.results_.remove(i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setError(Status status) {
        status.getClass();
        this.error_ = status;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResults(int i7, StreamingRecognitionResult streamingRecognitionResult) {
        streamingRecognitionResult.getClass();
        ensureResultsIsMutable();
        this.results_.set(i7, streamingRecognitionResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSpeechEventType(SpeechEventType speechEventType) {
        speechEventType.getClass();
        this.speechEventType_ = speechEventType.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSpeechEventTypeValue(int i7) {
        this.speechEventType_ = i7;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        AnonymousClass1 anonymousClass1 = null;
        boolean z6 = false;
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new StreamingRecognizeResponse();
            case 2:
                return DEFAULT_INSTANCE;
            case 3:
                this.results_.makeImmutable();
                return null;
            case 4:
                return new Builder(anonymousClass1);
            case 5:
                GeneratedMessageLite.Visitor visitor = (GeneratedMessageLite.Visitor) obj;
                StreamingRecognizeResponse streamingRecognizeResponse = (StreamingRecognizeResponse) obj2;
                this.error_ = (Status) visitor.visitMessage(this.error_, streamingRecognizeResponse.error_);
                this.results_ = visitor.visitList(this.results_, streamingRecognizeResponse.results_);
                int i7 = this.speechEventType_;
                boolean z7 = i7 != 0;
                int i8 = streamingRecognizeResponse.speechEventType_;
                this.speechEventType_ = visitor.visitInt(z7, i7, i8 != 0, i8);
                if (visitor == GeneratedMessageLite.MergeFromVisitor.INSTANCE) {
                    this.bitField0_ |= streamingRecognizeResponse.bitField0_;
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
                                Status status = this.error_;
                                Status.Builder builder = status != null ? status.toBuilder() : null;
                                Status status2 = (Status) codedInputStream.readMessage(Status.parser(), extensionRegistryLite);
                                this.error_ = status2;
                                if (builder != null) {
                                    builder.mergeFrom(status2);
                                    this.error_ = builder.buildPartial();
                                }
                            } else if (tag == 18) {
                                if (!this.results_.isModifiable()) {
                                    this.results_ = GeneratedMessageLite.mutableCopy(this.results_);
                                }
                                this.results_.add((StreamingRecognitionResult) codedInputStream.readMessage(StreamingRecognitionResult.parser(), extensionRegistryLite));
                            } else if (tag == 32) {
                                this.speechEventType_ = codedInputStream.readEnum();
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
                    synchronized (StreamingRecognizeResponse.class) {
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

    @Override // com.google.cloud.speech.v1.StreamingRecognizeResponseOrBuilder
    public Status getError() {
        Status status = this.error_;
        return status == null ? Status.getDefaultInstance() : status;
    }

    @Override // com.google.cloud.speech.v1.StreamingRecognizeResponseOrBuilder
    public StreamingRecognitionResult getResults(int i7) {
        return this.results_.get(i7);
    }

    @Override // com.google.cloud.speech.v1.StreamingRecognizeResponseOrBuilder
    public int getResultsCount() {
        return this.results_.size();
    }

    @Override // com.google.cloud.speech.v1.StreamingRecognizeResponseOrBuilder
    public List<StreamingRecognitionResult> getResultsList() {
        return this.results_;
    }

    public StreamingRecognitionResultOrBuilder getResultsOrBuilder(int i7) {
        return this.results_.get(i7);
    }

    public List<? extends StreamingRecognitionResultOrBuilder> getResultsOrBuilderList() {
        return this.results_;
    }

    @Override // com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i7 = this.memoizedSerializedSize;
        if (i7 != -1) {
            return i7;
        }
        int iComputeMessageSize = this.error_ != null ? CodedOutputStream.computeMessageSize(1, getError()) : 0;
        for (int i8 = 0; i8 < this.results_.size(); i8++) {
            iComputeMessageSize += CodedOutputStream.computeMessageSize(2, this.results_.get(i8));
        }
        if (this.speechEventType_ != SpeechEventType.SPEECH_EVENT_UNSPECIFIED.getNumber()) {
            iComputeMessageSize += CodedOutputStream.computeEnumSize(4, this.speechEventType_);
        }
        this.memoizedSerializedSize = iComputeMessageSize;
        return iComputeMessageSize;
    }

    @Override // com.google.cloud.speech.v1.StreamingRecognizeResponseOrBuilder
    public SpeechEventType getSpeechEventType() {
        SpeechEventType speechEventTypeForNumber = SpeechEventType.forNumber(this.speechEventType_);
        return speechEventTypeForNumber == null ? SpeechEventType.UNRECOGNIZED : speechEventTypeForNumber;
    }

    @Override // com.google.cloud.speech.v1.StreamingRecognizeResponseOrBuilder
    public int getSpeechEventTypeValue() {
        return this.speechEventType_;
    }

    @Override // com.google.cloud.speech.v1.StreamingRecognizeResponseOrBuilder
    public boolean hasError() {
        return this.error_ != null;
    }

    @Override // com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (this.error_ != null) {
            codedOutputStream.writeMessage(1, getError());
        }
        for (int i7 = 0; i7 < this.results_.size(); i7++) {
            codedOutputStream.writeMessage(2, this.results_.get(i7));
        }
        if (this.speechEventType_ != SpeechEventType.SPEECH_EVENT_UNSPECIFIED.getNumber()) {
            codedOutputStream.writeEnum(4, this.speechEventType_);
        }
    }

    public static Builder newBuilder(StreamingRecognizeResponse streamingRecognizeResponse) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(streamingRecognizeResponse);
    }

    public static StreamingRecognizeResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (StreamingRecognizeResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static StreamingRecognizeResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (StreamingRecognizeResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static StreamingRecognizeResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (StreamingRecognizeResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setError(Status.Builder builder) {
        this.error_ = builder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addResults(int i7, StreamingRecognitionResult streamingRecognitionResult) {
        streamingRecognitionResult.getClass();
        ensureResultsIsMutable();
        this.results_.add(i7, streamingRecognitionResult);
    }

    public static StreamingRecognizeResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (StreamingRecognizeResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResults(int i7, StreamingRecognitionResult.Builder builder) {
        ensureResultsIsMutable();
        this.results_.set(i7, builder.build());
    }

    public static StreamingRecognizeResponse parseFrom(InputStream inputStream) throws IOException {
        return (StreamingRecognizeResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static StreamingRecognizeResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (StreamingRecognizeResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addResults(StreamingRecognitionResult.Builder builder) {
        ensureResultsIsMutable();
        this.results_.add(builder.build());
    }

    public static StreamingRecognizeResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (StreamingRecognizeResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static StreamingRecognizeResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (StreamingRecognizeResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addResults(int i7, StreamingRecognitionResult.Builder builder) {
        ensureResultsIsMutable();
        this.results_.add(i7, builder.build());
    }
}
