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
public final class SpeechRecognitionAlternative extends GeneratedMessageLite<SpeechRecognitionAlternative, Builder> implements SpeechRecognitionAlternativeOrBuilder {
    public static final int CONFIDENCE_FIELD_NUMBER = 2;
    private static final SpeechRecognitionAlternative DEFAULT_INSTANCE;
    private static volatile Parser<SpeechRecognitionAlternative> PARSER = null;
    public static final int TRANSCRIPT_FIELD_NUMBER = 1;
    public static final int WORDS_FIELD_NUMBER = 3;
    private int bitField0_;
    private float confidence_;
    private String transcript_ = "";
    private Internal.ProtobufList<WordInfo> words_ = GeneratedMessageLite.emptyProtobufList();

    /* JADX INFO: renamed from: com.google.cloud.speech.v1.SpeechRecognitionAlternative$1, reason: invalid class name */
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

    public static final class Builder extends GeneratedMessageLite.Builder<SpeechRecognitionAlternative, Builder> implements SpeechRecognitionAlternativeOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        public Builder addAllWords(Iterable<? extends WordInfo> iterable) {
            copyOnWrite();
            ((SpeechRecognitionAlternative) this.instance).addAllWords(iterable);
            return this;
        }

        public Builder addWords(WordInfo wordInfo) {
            copyOnWrite();
            ((SpeechRecognitionAlternative) this.instance).addWords(wordInfo);
            return this;
        }

        public Builder clearConfidence() {
            copyOnWrite();
            ((SpeechRecognitionAlternative) this.instance).clearConfidence();
            return this;
        }

        public Builder clearTranscript() {
            copyOnWrite();
            ((SpeechRecognitionAlternative) this.instance).clearTranscript();
            return this;
        }

        public Builder clearWords() {
            copyOnWrite();
            ((SpeechRecognitionAlternative) this.instance).clearWords();
            return this;
        }

        @Override // com.google.cloud.speech.v1.SpeechRecognitionAlternativeOrBuilder
        public float getConfidence() {
            return ((SpeechRecognitionAlternative) this.instance).getConfidence();
        }

        @Override // com.google.cloud.speech.v1.SpeechRecognitionAlternativeOrBuilder
        public String getTranscript() {
            return ((SpeechRecognitionAlternative) this.instance).getTranscript();
        }

        @Override // com.google.cloud.speech.v1.SpeechRecognitionAlternativeOrBuilder
        public ByteString getTranscriptBytes() {
            return ((SpeechRecognitionAlternative) this.instance).getTranscriptBytes();
        }

        @Override // com.google.cloud.speech.v1.SpeechRecognitionAlternativeOrBuilder
        public WordInfo getWords(int i7) {
            return ((SpeechRecognitionAlternative) this.instance).getWords(i7);
        }

        @Override // com.google.cloud.speech.v1.SpeechRecognitionAlternativeOrBuilder
        public int getWordsCount() {
            return ((SpeechRecognitionAlternative) this.instance).getWordsCount();
        }

        @Override // com.google.cloud.speech.v1.SpeechRecognitionAlternativeOrBuilder
        public List<WordInfo> getWordsList() {
            return Collections.unmodifiableList(((SpeechRecognitionAlternative) this.instance).getWordsList());
        }

        public Builder removeWords(int i7) {
            copyOnWrite();
            ((SpeechRecognitionAlternative) this.instance).removeWords(i7);
            return this;
        }

        public Builder setConfidence(float f7) {
            copyOnWrite();
            ((SpeechRecognitionAlternative) this.instance).setConfidence(f7);
            return this;
        }

        public Builder setTranscript(String str) {
            copyOnWrite();
            ((SpeechRecognitionAlternative) this.instance).setTranscript(str);
            return this;
        }

        public Builder setTranscriptBytes(ByteString byteString) {
            copyOnWrite();
            ((SpeechRecognitionAlternative) this.instance).setTranscriptBytes(byteString);
            return this;
        }

        public Builder setWords(int i7, WordInfo wordInfo) {
            copyOnWrite();
            ((SpeechRecognitionAlternative) this.instance).setWords(i7, wordInfo);
            return this;
        }

        private Builder() {
            super(SpeechRecognitionAlternative.DEFAULT_INSTANCE);
        }

        public Builder addWords(int i7, WordInfo wordInfo) {
            copyOnWrite();
            ((SpeechRecognitionAlternative) this.instance).addWords(i7, wordInfo);
            return this;
        }

        public Builder setWords(int i7, WordInfo.Builder builder) {
            copyOnWrite();
            ((SpeechRecognitionAlternative) this.instance).setWords(i7, builder);
            return this;
        }

        public Builder addWords(WordInfo.Builder builder) {
            copyOnWrite();
            ((SpeechRecognitionAlternative) this.instance).addWords(builder);
            return this;
        }

        public Builder addWords(int i7, WordInfo.Builder builder) {
            copyOnWrite();
            ((SpeechRecognitionAlternative) this.instance).addWords(i7, builder);
            return this;
        }
    }

    static {
        SpeechRecognitionAlternative speechRecognitionAlternative = new SpeechRecognitionAlternative();
        DEFAULT_INSTANCE = speechRecognitionAlternative;
        speechRecognitionAlternative.makeImmutable();
    }

    private SpeechRecognitionAlternative() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllWords(Iterable<? extends WordInfo> iterable) {
        ensureWordsIsMutable();
        AbstractMessageLite.addAll(iterable, this.words_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addWords(WordInfo wordInfo) {
        wordInfo.getClass();
        ensureWordsIsMutable();
        this.words_.add(wordInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearConfidence() {
        this.confidence_ = 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTranscript() {
        this.transcript_ = getDefaultInstance().getTranscript();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearWords() {
        this.words_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureWordsIsMutable() {
        if (this.words_.isModifiable()) {
            return;
        }
        this.words_ = GeneratedMessageLite.mutableCopy(this.words_);
    }

    public static SpeechRecognitionAlternative getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static SpeechRecognitionAlternative parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (SpeechRecognitionAlternative) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static SpeechRecognitionAlternative parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (SpeechRecognitionAlternative) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Parser<SpeechRecognitionAlternative> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeWords(int i7) {
        ensureWordsIsMutable();
        this.words_.remove(i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setConfidence(float f7) {
        this.confidence_ = f7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTranscript(String str) {
        str.getClass();
        this.transcript_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTranscriptBytes(ByteString byteString) {
        byteString.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.transcript_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWords(int i7, WordInfo wordInfo) {
        wordInfo.getClass();
        ensureWordsIsMutable();
        this.words_.set(i7, wordInfo);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        AnonymousClass1 anonymousClass1 = null;
        boolean z6 = false;
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new SpeechRecognitionAlternative();
            case 2:
                return DEFAULT_INSTANCE;
            case 3:
                this.words_.makeImmutable();
                return null;
            case 4:
                return new Builder(anonymousClass1);
            case 5:
                GeneratedMessageLite.Visitor visitor = (GeneratedMessageLite.Visitor) obj;
                SpeechRecognitionAlternative speechRecognitionAlternative = (SpeechRecognitionAlternative) obj2;
                this.transcript_ = visitor.visitString(!this.transcript_.isEmpty(), this.transcript_, !speechRecognitionAlternative.transcript_.isEmpty(), speechRecognitionAlternative.transcript_);
                float f7 = this.confidence_;
                boolean z7 = f7 != 0.0f;
                float f8 = speechRecognitionAlternative.confidence_;
                this.confidence_ = visitor.visitFloat(z7, f7, f8 != 0.0f, f8);
                this.words_ = visitor.visitList(this.words_, speechRecognitionAlternative.words_);
                if (visitor == GeneratedMessageLite.MergeFromVisitor.INSTANCE) {
                    this.bitField0_ |= speechRecognitionAlternative.bitField0_;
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
                                this.transcript_ = codedInputStream.readStringRequireUtf8();
                            } else if (tag == 21) {
                                this.confidence_ = codedInputStream.readFloat();
                            } else if (tag == 26) {
                                if (!this.words_.isModifiable()) {
                                    this.words_ = GeneratedMessageLite.mutableCopy(this.words_);
                                }
                                this.words_.add((WordInfo) codedInputStream.readMessage(WordInfo.parser(), extensionRegistryLite));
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
                    synchronized (SpeechRecognitionAlternative.class) {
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

    @Override // com.google.cloud.speech.v1.SpeechRecognitionAlternativeOrBuilder
    public float getConfidence() {
        return this.confidence_;
    }

    @Override // com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i7 = this.memoizedSerializedSize;
        if (i7 != -1) {
            return i7;
        }
        int iComputeStringSize = !this.transcript_.isEmpty() ? CodedOutputStream.computeStringSize(1, getTranscript()) : 0;
        float f7 = this.confidence_;
        if (f7 != 0.0f) {
            iComputeStringSize += CodedOutputStream.computeFloatSize(2, f7);
        }
        for (int i8 = 0; i8 < this.words_.size(); i8++) {
            iComputeStringSize += CodedOutputStream.computeMessageSize(3, this.words_.get(i8));
        }
        this.memoizedSerializedSize = iComputeStringSize;
        return iComputeStringSize;
    }

    @Override // com.google.cloud.speech.v1.SpeechRecognitionAlternativeOrBuilder
    public String getTranscript() {
        return this.transcript_;
    }

    @Override // com.google.cloud.speech.v1.SpeechRecognitionAlternativeOrBuilder
    public ByteString getTranscriptBytes() {
        return ByteString.copyFromUtf8(this.transcript_);
    }

    @Override // com.google.cloud.speech.v1.SpeechRecognitionAlternativeOrBuilder
    public WordInfo getWords(int i7) {
        return this.words_.get(i7);
    }

    @Override // com.google.cloud.speech.v1.SpeechRecognitionAlternativeOrBuilder
    public int getWordsCount() {
        return this.words_.size();
    }

    @Override // com.google.cloud.speech.v1.SpeechRecognitionAlternativeOrBuilder
    public List<WordInfo> getWordsList() {
        return this.words_;
    }

    public WordInfoOrBuilder getWordsOrBuilder(int i7) {
        return this.words_.get(i7);
    }

    public List<? extends WordInfoOrBuilder> getWordsOrBuilderList() {
        return this.words_;
    }

    @Override // com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (!this.transcript_.isEmpty()) {
            codedOutputStream.writeString(1, getTranscript());
        }
        float f7 = this.confidence_;
        if (f7 != 0.0f) {
            codedOutputStream.writeFloat(2, f7);
        }
        for (int i7 = 0; i7 < this.words_.size(); i7++) {
            codedOutputStream.writeMessage(3, this.words_.get(i7));
        }
    }

    public static Builder newBuilder(SpeechRecognitionAlternative speechRecognitionAlternative) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(speechRecognitionAlternative);
    }

    public static SpeechRecognitionAlternative parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (SpeechRecognitionAlternative) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static SpeechRecognitionAlternative parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (SpeechRecognitionAlternative) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static SpeechRecognitionAlternative parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (SpeechRecognitionAlternative) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addWords(int i7, WordInfo wordInfo) {
        wordInfo.getClass();
        ensureWordsIsMutable();
        this.words_.add(i7, wordInfo);
    }

    public static SpeechRecognitionAlternative parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (SpeechRecognitionAlternative) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWords(int i7, WordInfo.Builder builder) {
        ensureWordsIsMutable();
        this.words_.set(i7, builder.build());
    }

    public static SpeechRecognitionAlternative parseFrom(InputStream inputStream) throws IOException {
        return (SpeechRecognitionAlternative) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static SpeechRecognitionAlternative parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (SpeechRecognitionAlternative) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addWords(WordInfo.Builder builder) {
        ensureWordsIsMutable();
        this.words_.add(builder.build());
    }

    public static SpeechRecognitionAlternative parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (SpeechRecognitionAlternative) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static SpeechRecognitionAlternative parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (SpeechRecognitionAlternative) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addWords(int i7, WordInfo.Builder builder) {
        ensureWordsIsMutable();
        this.words_.add(i7, builder.build());
    }
}
