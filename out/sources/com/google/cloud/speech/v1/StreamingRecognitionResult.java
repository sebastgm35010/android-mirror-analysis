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
public final class StreamingRecognitionResult extends GeneratedMessageLite<StreamingRecognitionResult, Builder> implements StreamingRecognitionResultOrBuilder {
    public static final int ALTERNATIVES_FIELD_NUMBER = 1;
    private static final StreamingRecognitionResult DEFAULT_INSTANCE;
    public static final int IS_FINAL_FIELD_NUMBER = 2;
    private static volatile Parser<StreamingRecognitionResult> PARSER = null;
    public static final int STABILITY_FIELD_NUMBER = 3;
    private Internal.ProtobufList<SpeechRecognitionAlternative> alternatives_ = GeneratedMessageLite.emptyProtobufList();
    private int bitField0_;
    private boolean isFinal_;
    private float stability_;

    /* JADX INFO: renamed from: com.google.cloud.speech.v1.StreamingRecognitionResult$1, reason: invalid class name */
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

    public static final class Builder extends GeneratedMessageLite.Builder<StreamingRecognitionResult, Builder> implements StreamingRecognitionResultOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        public Builder addAllAlternatives(Iterable<? extends SpeechRecognitionAlternative> iterable) {
            copyOnWrite();
            ((StreamingRecognitionResult) this.instance).addAllAlternatives(iterable);
            return this;
        }

        public Builder addAlternatives(SpeechRecognitionAlternative speechRecognitionAlternative) {
            copyOnWrite();
            ((StreamingRecognitionResult) this.instance).addAlternatives(speechRecognitionAlternative);
            return this;
        }

        public Builder clearAlternatives() {
            copyOnWrite();
            ((StreamingRecognitionResult) this.instance).clearAlternatives();
            return this;
        }

        public Builder clearIsFinal() {
            copyOnWrite();
            ((StreamingRecognitionResult) this.instance).clearIsFinal();
            return this;
        }

        public Builder clearStability() {
            copyOnWrite();
            ((StreamingRecognitionResult) this.instance).clearStability();
            return this;
        }

        @Override // com.google.cloud.speech.v1.StreamingRecognitionResultOrBuilder
        public SpeechRecognitionAlternative getAlternatives(int i7) {
            return ((StreamingRecognitionResult) this.instance).getAlternatives(i7);
        }

        @Override // com.google.cloud.speech.v1.StreamingRecognitionResultOrBuilder
        public int getAlternativesCount() {
            return ((StreamingRecognitionResult) this.instance).getAlternativesCount();
        }

        @Override // com.google.cloud.speech.v1.StreamingRecognitionResultOrBuilder
        public List<SpeechRecognitionAlternative> getAlternativesList() {
            return Collections.unmodifiableList(((StreamingRecognitionResult) this.instance).getAlternativesList());
        }

        @Override // com.google.cloud.speech.v1.StreamingRecognitionResultOrBuilder
        public boolean getIsFinal() {
            return ((StreamingRecognitionResult) this.instance).getIsFinal();
        }

        @Override // com.google.cloud.speech.v1.StreamingRecognitionResultOrBuilder
        public float getStability() {
            return ((StreamingRecognitionResult) this.instance).getStability();
        }

        public Builder removeAlternatives(int i7) {
            copyOnWrite();
            ((StreamingRecognitionResult) this.instance).removeAlternatives(i7);
            return this;
        }

        public Builder setAlternatives(int i7, SpeechRecognitionAlternative speechRecognitionAlternative) {
            copyOnWrite();
            ((StreamingRecognitionResult) this.instance).setAlternatives(i7, speechRecognitionAlternative);
            return this;
        }

        public Builder setIsFinal(boolean z6) {
            copyOnWrite();
            ((StreamingRecognitionResult) this.instance).setIsFinal(z6);
            return this;
        }

        public Builder setStability(float f7) {
            copyOnWrite();
            ((StreamingRecognitionResult) this.instance).setStability(f7);
            return this;
        }

        private Builder() {
            super(StreamingRecognitionResult.DEFAULT_INSTANCE);
        }

        public Builder addAlternatives(int i7, SpeechRecognitionAlternative speechRecognitionAlternative) {
            copyOnWrite();
            ((StreamingRecognitionResult) this.instance).addAlternatives(i7, speechRecognitionAlternative);
            return this;
        }

        public Builder setAlternatives(int i7, SpeechRecognitionAlternative.Builder builder) {
            copyOnWrite();
            ((StreamingRecognitionResult) this.instance).setAlternatives(i7, builder);
            return this;
        }

        public Builder addAlternatives(SpeechRecognitionAlternative.Builder builder) {
            copyOnWrite();
            ((StreamingRecognitionResult) this.instance).addAlternatives(builder);
            return this;
        }

        public Builder addAlternatives(int i7, SpeechRecognitionAlternative.Builder builder) {
            copyOnWrite();
            ((StreamingRecognitionResult) this.instance).addAlternatives(i7, builder);
            return this;
        }
    }

    static {
        StreamingRecognitionResult streamingRecognitionResult = new StreamingRecognitionResult();
        DEFAULT_INSTANCE = streamingRecognitionResult;
        streamingRecognitionResult.makeImmutable();
    }

    private StreamingRecognitionResult() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllAlternatives(Iterable<? extends SpeechRecognitionAlternative> iterable) {
        ensureAlternativesIsMutable();
        AbstractMessageLite.addAll(iterable, this.alternatives_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAlternatives(SpeechRecognitionAlternative speechRecognitionAlternative) {
        speechRecognitionAlternative.getClass();
        ensureAlternativesIsMutable();
        this.alternatives_.add(speechRecognitionAlternative);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAlternatives() {
        this.alternatives_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIsFinal() {
        this.isFinal_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStability() {
        this.stability_ = 0.0f;
    }

    private void ensureAlternativesIsMutable() {
        if (this.alternatives_.isModifiable()) {
            return;
        }
        this.alternatives_ = GeneratedMessageLite.mutableCopy(this.alternatives_);
    }

    public static StreamingRecognitionResult getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static StreamingRecognitionResult parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (StreamingRecognitionResult) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static StreamingRecognitionResult parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (StreamingRecognitionResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Parser<StreamingRecognitionResult> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeAlternatives(int i7) {
        ensureAlternativesIsMutable();
        this.alternatives_.remove(i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAlternatives(int i7, SpeechRecognitionAlternative speechRecognitionAlternative) {
        speechRecognitionAlternative.getClass();
        ensureAlternativesIsMutable();
        this.alternatives_.set(i7, speechRecognitionAlternative);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIsFinal(boolean z6) {
        this.isFinal_ = z6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStability(float f7) {
        this.stability_ = f7;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        AnonymousClass1 anonymousClass1 = null;
        boolean z6 = false;
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new StreamingRecognitionResult();
            case 2:
                return DEFAULT_INSTANCE;
            case 3:
                this.alternatives_.makeImmutable();
                return null;
            case 4:
                return new Builder(anonymousClass1);
            case 5:
                GeneratedMessageLite.Visitor visitor = (GeneratedMessageLite.Visitor) obj;
                StreamingRecognitionResult streamingRecognitionResult = (StreamingRecognitionResult) obj2;
                this.alternatives_ = visitor.visitList(this.alternatives_, streamingRecognitionResult.alternatives_);
                boolean z7 = this.isFinal_;
                boolean z8 = streamingRecognitionResult.isFinal_;
                this.isFinal_ = visitor.visitBoolean(z7, z7, z8, z8);
                float f7 = this.stability_;
                boolean z9 = f7 != 0.0f;
                float f8 = streamingRecognitionResult.stability_;
                this.stability_ = visitor.visitFloat(z9, f7, f8 != 0.0f, f8);
                if (visitor == GeneratedMessageLite.MergeFromVisitor.INSTANCE) {
                    this.bitField0_ |= streamingRecognitionResult.bitField0_;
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
                                if (!this.alternatives_.isModifiable()) {
                                    this.alternatives_ = GeneratedMessageLite.mutableCopy(this.alternatives_);
                                }
                                this.alternatives_.add((SpeechRecognitionAlternative) codedInputStream.readMessage(SpeechRecognitionAlternative.parser(), extensionRegistryLite));
                            } else if (tag == 16) {
                                this.isFinal_ = codedInputStream.readBool();
                            } else if (tag == 29) {
                                this.stability_ = codedInputStream.readFloat();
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
                    synchronized (StreamingRecognitionResult.class) {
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

    @Override // com.google.cloud.speech.v1.StreamingRecognitionResultOrBuilder
    public SpeechRecognitionAlternative getAlternatives(int i7) {
        return this.alternatives_.get(i7);
    }

    @Override // com.google.cloud.speech.v1.StreamingRecognitionResultOrBuilder
    public int getAlternativesCount() {
        return this.alternatives_.size();
    }

    @Override // com.google.cloud.speech.v1.StreamingRecognitionResultOrBuilder
    public List<SpeechRecognitionAlternative> getAlternativesList() {
        return this.alternatives_;
    }

    public SpeechRecognitionAlternativeOrBuilder getAlternativesOrBuilder(int i7) {
        return this.alternatives_.get(i7);
    }

    public List<? extends SpeechRecognitionAlternativeOrBuilder> getAlternativesOrBuilderList() {
        return this.alternatives_;
    }

    @Override // com.google.cloud.speech.v1.StreamingRecognitionResultOrBuilder
    public boolean getIsFinal() {
        return this.isFinal_;
    }

    @Override // com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i7 = this.memoizedSerializedSize;
        if (i7 != -1) {
            return i7;
        }
        int iComputeFloatSize = 0;
        for (int i8 = 0; i8 < this.alternatives_.size(); i8++) {
            iComputeFloatSize += CodedOutputStream.computeMessageSize(1, this.alternatives_.get(i8));
        }
        boolean z6 = this.isFinal_;
        if (z6) {
            iComputeFloatSize += CodedOutputStream.computeBoolSize(2, z6);
        }
        float f7 = this.stability_;
        if (f7 != 0.0f) {
            iComputeFloatSize += CodedOutputStream.computeFloatSize(3, f7);
        }
        this.memoizedSerializedSize = iComputeFloatSize;
        return iComputeFloatSize;
    }

    @Override // com.google.cloud.speech.v1.StreamingRecognitionResultOrBuilder
    public float getStability() {
        return this.stability_;
    }

    @Override // com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        for (int i7 = 0; i7 < this.alternatives_.size(); i7++) {
            codedOutputStream.writeMessage(1, this.alternatives_.get(i7));
        }
        boolean z6 = this.isFinal_;
        if (z6) {
            codedOutputStream.writeBool(2, z6);
        }
        float f7 = this.stability_;
        if (f7 != 0.0f) {
            codedOutputStream.writeFloat(3, f7);
        }
    }

    public static Builder newBuilder(StreamingRecognitionResult streamingRecognitionResult) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(streamingRecognitionResult);
    }

    public static StreamingRecognitionResult parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (StreamingRecognitionResult) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static StreamingRecognitionResult parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (StreamingRecognitionResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static StreamingRecognitionResult parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (StreamingRecognitionResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAlternatives(int i7, SpeechRecognitionAlternative speechRecognitionAlternative) {
        speechRecognitionAlternative.getClass();
        ensureAlternativesIsMutable();
        this.alternatives_.add(i7, speechRecognitionAlternative);
    }

    public static StreamingRecognitionResult parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (StreamingRecognitionResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAlternatives(int i7, SpeechRecognitionAlternative.Builder builder) {
        ensureAlternativesIsMutable();
        this.alternatives_.set(i7, builder.build());
    }

    public static StreamingRecognitionResult parseFrom(InputStream inputStream) throws IOException {
        return (StreamingRecognitionResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static StreamingRecognitionResult parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (StreamingRecognitionResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAlternatives(SpeechRecognitionAlternative.Builder builder) {
        ensureAlternativesIsMutable();
        this.alternatives_.add(builder.build());
    }

    public static StreamingRecognitionResult parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (StreamingRecognitionResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static StreamingRecognitionResult parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (StreamingRecognitionResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAlternatives(int i7, SpeechRecognitionAlternative.Builder builder) {
        ensureAlternativesIsMutable();
        this.alternatives_.add(i7, builder.build());
    }
}
