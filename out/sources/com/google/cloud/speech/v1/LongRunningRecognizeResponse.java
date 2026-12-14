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
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class LongRunningRecognizeResponse extends GeneratedMessageLite<LongRunningRecognizeResponse, Builder> implements LongRunningRecognizeResponseOrBuilder {
    private static final LongRunningRecognizeResponse DEFAULT_INSTANCE;
    private static volatile Parser<LongRunningRecognizeResponse> PARSER = null;
    public static final int RESULTS_FIELD_NUMBER = 2;
    private Internal.ProtobufList<SpeechRecognitionResult> results_ = GeneratedMessageLite.emptyProtobufList();

    /* JADX INFO: renamed from: com.google.cloud.speech.v1.LongRunningRecognizeResponse$1, reason: invalid class name */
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

    public static final class Builder extends GeneratedMessageLite.Builder<LongRunningRecognizeResponse, Builder> implements LongRunningRecognizeResponseOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        public Builder addAllResults(Iterable<? extends SpeechRecognitionResult> iterable) {
            copyOnWrite();
            ((LongRunningRecognizeResponse) this.instance).addAllResults(iterable);
            return this;
        }

        public Builder addResults(SpeechRecognitionResult speechRecognitionResult) {
            copyOnWrite();
            ((LongRunningRecognizeResponse) this.instance).addResults(speechRecognitionResult);
            return this;
        }

        public Builder clearResults() {
            copyOnWrite();
            ((LongRunningRecognizeResponse) this.instance).clearResults();
            return this;
        }

        @Override // com.google.cloud.speech.v1.LongRunningRecognizeResponseOrBuilder
        public SpeechRecognitionResult getResults(int i7) {
            return ((LongRunningRecognizeResponse) this.instance).getResults(i7);
        }

        @Override // com.google.cloud.speech.v1.LongRunningRecognizeResponseOrBuilder
        public int getResultsCount() {
            return ((LongRunningRecognizeResponse) this.instance).getResultsCount();
        }

        @Override // com.google.cloud.speech.v1.LongRunningRecognizeResponseOrBuilder
        public List<SpeechRecognitionResult> getResultsList() {
            return Collections.unmodifiableList(((LongRunningRecognizeResponse) this.instance).getResultsList());
        }

        public Builder removeResults(int i7) {
            copyOnWrite();
            ((LongRunningRecognizeResponse) this.instance).removeResults(i7);
            return this;
        }

        public Builder setResults(int i7, SpeechRecognitionResult speechRecognitionResult) {
            copyOnWrite();
            ((LongRunningRecognizeResponse) this.instance).setResults(i7, speechRecognitionResult);
            return this;
        }

        private Builder() {
            super(LongRunningRecognizeResponse.DEFAULT_INSTANCE);
        }

        public Builder addResults(int i7, SpeechRecognitionResult speechRecognitionResult) {
            copyOnWrite();
            ((LongRunningRecognizeResponse) this.instance).addResults(i7, speechRecognitionResult);
            return this;
        }

        public Builder setResults(int i7, SpeechRecognitionResult.Builder builder) {
            copyOnWrite();
            ((LongRunningRecognizeResponse) this.instance).setResults(i7, builder);
            return this;
        }

        public Builder addResults(SpeechRecognitionResult.Builder builder) {
            copyOnWrite();
            ((LongRunningRecognizeResponse) this.instance).addResults(builder);
            return this;
        }

        public Builder addResults(int i7, SpeechRecognitionResult.Builder builder) {
            copyOnWrite();
            ((LongRunningRecognizeResponse) this.instance).addResults(i7, builder);
            return this;
        }
    }

    static {
        LongRunningRecognizeResponse longRunningRecognizeResponse = new LongRunningRecognizeResponse();
        DEFAULT_INSTANCE = longRunningRecognizeResponse;
        longRunningRecognizeResponse.makeImmutable();
    }

    private LongRunningRecognizeResponse() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllResults(Iterable<? extends SpeechRecognitionResult> iterable) {
        ensureResultsIsMutable();
        AbstractMessageLite.addAll(iterable, this.results_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addResults(SpeechRecognitionResult speechRecognitionResult) {
        speechRecognitionResult.getClass();
        ensureResultsIsMutable();
        this.results_.add(speechRecognitionResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResults() {
        this.results_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureResultsIsMutable() {
        if (this.results_.isModifiable()) {
            return;
        }
        this.results_ = GeneratedMessageLite.mutableCopy(this.results_);
    }

    public static LongRunningRecognizeResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static LongRunningRecognizeResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (LongRunningRecognizeResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LongRunningRecognizeResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (LongRunningRecognizeResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Parser<LongRunningRecognizeResponse> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeResults(int i7) {
        ensureResultsIsMutable();
        this.results_.remove(i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResults(int i7, SpeechRecognitionResult speechRecognitionResult) {
        speechRecognitionResult.getClass();
        ensureResultsIsMutable();
        this.results_.set(i7, speechRecognitionResult);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        AnonymousClass1 anonymousClass1 = null;
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new LongRunningRecognizeResponse();
            case 2:
                return DEFAULT_INSTANCE;
            case 3:
                this.results_.makeImmutable();
                return null;
            case 4:
                return new Builder(anonymousClass1);
            case 5:
                this.results_ = ((GeneratedMessageLite.Visitor) obj).visitList(this.results_, ((LongRunningRecognizeResponse) obj2).results_);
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
                            if (tag == 18) {
                                if (!this.results_.isModifiable()) {
                                    this.results_ = GeneratedMessageLite.mutableCopy(this.results_);
                                }
                                this.results_.add((SpeechRecognitionResult) codedInputStream.readMessage(SpeechRecognitionResult.parser(), extensionRegistryLite));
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
                    synchronized (LongRunningRecognizeResponse.class) {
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

    @Override // com.google.cloud.speech.v1.LongRunningRecognizeResponseOrBuilder
    public SpeechRecognitionResult getResults(int i7) {
        return this.results_.get(i7);
    }

    @Override // com.google.cloud.speech.v1.LongRunningRecognizeResponseOrBuilder
    public int getResultsCount() {
        return this.results_.size();
    }

    @Override // com.google.cloud.speech.v1.LongRunningRecognizeResponseOrBuilder
    public List<SpeechRecognitionResult> getResultsList() {
        return this.results_;
    }

    public SpeechRecognitionResultOrBuilder getResultsOrBuilder(int i7) {
        return this.results_.get(i7);
    }

    public List<? extends SpeechRecognitionResultOrBuilder> getResultsOrBuilderList() {
        return this.results_;
    }

    @Override // com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i7 = this.memoizedSerializedSize;
        if (i7 != -1) {
            return i7;
        }
        int iComputeMessageSize = 0;
        for (int i8 = 0; i8 < this.results_.size(); i8++) {
            iComputeMessageSize += CodedOutputStream.computeMessageSize(2, this.results_.get(i8));
        }
        this.memoizedSerializedSize = iComputeMessageSize;
        return iComputeMessageSize;
    }

    @Override // com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        for (int i7 = 0; i7 < this.results_.size(); i7++) {
            codedOutputStream.writeMessage(2, this.results_.get(i7));
        }
    }

    public static Builder newBuilder(LongRunningRecognizeResponse longRunningRecognizeResponse) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(longRunningRecognizeResponse);
    }

    public static LongRunningRecognizeResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LongRunningRecognizeResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static LongRunningRecognizeResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LongRunningRecognizeResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static LongRunningRecognizeResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (LongRunningRecognizeResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addResults(int i7, SpeechRecognitionResult speechRecognitionResult) {
        speechRecognitionResult.getClass();
        ensureResultsIsMutable();
        this.results_.add(i7, speechRecognitionResult);
    }

    public static LongRunningRecognizeResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LongRunningRecognizeResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResults(int i7, SpeechRecognitionResult.Builder builder) {
        ensureResultsIsMutable();
        this.results_.set(i7, builder.build());
    }

    public static LongRunningRecognizeResponse parseFrom(InputStream inputStream) throws IOException {
        return (LongRunningRecognizeResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LongRunningRecognizeResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LongRunningRecognizeResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addResults(SpeechRecognitionResult.Builder builder) {
        ensureResultsIsMutable();
        this.results_.add(builder.build());
    }

    public static LongRunningRecognizeResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (LongRunningRecognizeResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static LongRunningRecognizeResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LongRunningRecognizeResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addResults(int i7, SpeechRecognitionResult.Builder builder) {
        ensureResultsIsMutable();
        this.results_.add(i7, builder.build());
    }
}
