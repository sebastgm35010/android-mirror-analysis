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
public final class RecognitionConfig extends GeneratedMessageLite<RecognitionConfig, Builder> implements RecognitionConfigOrBuilder {
    private static final RecognitionConfig DEFAULT_INSTANCE;
    public static final int ENABLE_WORD_TIME_OFFSETS_FIELD_NUMBER = 8;
    public static final int ENCODING_FIELD_NUMBER = 1;
    public static final int LANGUAGE_CODE_FIELD_NUMBER = 3;
    public static final int MAX_ALTERNATIVES_FIELD_NUMBER = 4;
    private static volatile Parser<RecognitionConfig> PARSER = null;
    public static final int PROFANITY_FILTER_FIELD_NUMBER = 5;
    public static final int SAMPLE_RATE_HERTZ_FIELD_NUMBER = 2;
    public static final int SPEECH_CONTEXTS_FIELD_NUMBER = 6;
    private int bitField0_;
    private boolean enableWordTimeOffsets_;
    private int encoding_;
    private int maxAlternatives_;
    private boolean profanityFilter_;
    private int sampleRateHertz_;
    private String languageCode_ = "";
    private Internal.ProtobufList<SpeechContext> speechContexts_ = GeneratedMessageLite.emptyProtobufList();

    /* JADX INFO: renamed from: com.google.cloud.speech.v1.RecognitionConfig$1, reason: invalid class name */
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

    public enum AudioEncoding implements Internal.EnumLite {
        ENCODING_UNSPECIFIED(0),
        LINEAR16(1),
        FLAC(2),
        MULAW(3),
        AMR(4),
        AMR_WB(5),
        OGG_OPUS(6),
        SPEEX_WITH_HEADER_BYTE(7),
        UNRECOGNIZED(-1);

        public static final int AMR_VALUE = 4;
        public static final int AMR_WB_VALUE = 5;
        public static final int ENCODING_UNSPECIFIED_VALUE = 0;
        public static final int FLAC_VALUE = 2;
        public static final int LINEAR16_VALUE = 1;
        public static final int MULAW_VALUE = 3;
        public static final int OGG_OPUS_VALUE = 6;
        public static final int SPEEX_WITH_HEADER_BYTE_VALUE = 7;
        private static final Internal.EnumLiteMap<AudioEncoding> internalValueMap = new Internal.EnumLiteMap<AudioEncoding>() { // from class: com.google.cloud.speech.v1.RecognitionConfig.AudioEncoding.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public AudioEncoding findValueByNumber(int i7) {
                return AudioEncoding.forNumber(i7);
            }
        };
        private final int value;

        AudioEncoding(int i7) {
            this.value = i7;
        }

        public static AudioEncoding forNumber(int i7) {
            switch (i7) {
                case 0:
                    return ENCODING_UNSPECIFIED;
                case 1:
                    return LINEAR16;
                case 2:
                    return FLAC;
                case 3:
                    return MULAW;
                case 4:
                    return AMR;
                case 5:
                    return AMR_WB;
                case 6:
                    return OGG_OPUS;
                case 7:
                    return SPEEX_WITH_HEADER_BYTE;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<AudioEncoding> internalGetValueMap() {
            return internalValueMap;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static AudioEncoding valueOf(int i7) {
            return forNumber(i7);
        }
    }

    public static final class Builder extends GeneratedMessageLite.Builder<RecognitionConfig, Builder> implements RecognitionConfigOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        public Builder addAllSpeechContexts(Iterable<? extends SpeechContext> iterable) {
            copyOnWrite();
            ((RecognitionConfig) this.instance).addAllSpeechContexts(iterable);
            return this;
        }

        public Builder addSpeechContexts(SpeechContext speechContext) {
            copyOnWrite();
            ((RecognitionConfig) this.instance).addSpeechContexts(speechContext);
            return this;
        }

        public Builder clearEnableWordTimeOffsets() {
            copyOnWrite();
            ((RecognitionConfig) this.instance).clearEnableWordTimeOffsets();
            return this;
        }

        public Builder clearEncoding() {
            copyOnWrite();
            ((RecognitionConfig) this.instance).clearEncoding();
            return this;
        }

        public Builder clearLanguageCode() {
            copyOnWrite();
            ((RecognitionConfig) this.instance).clearLanguageCode();
            return this;
        }

        public Builder clearMaxAlternatives() {
            copyOnWrite();
            ((RecognitionConfig) this.instance).clearMaxAlternatives();
            return this;
        }

        public Builder clearProfanityFilter() {
            copyOnWrite();
            ((RecognitionConfig) this.instance).clearProfanityFilter();
            return this;
        }

        public Builder clearSampleRateHertz() {
            copyOnWrite();
            ((RecognitionConfig) this.instance).clearSampleRateHertz();
            return this;
        }

        public Builder clearSpeechContexts() {
            copyOnWrite();
            ((RecognitionConfig) this.instance).clearSpeechContexts();
            return this;
        }

        @Override // com.google.cloud.speech.v1.RecognitionConfigOrBuilder
        public boolean getEnableWordTimeOffsets() {
            return ((RecognitionConfig) this.instance).getEnableWordTimeOffsets();
        }

        @Override // com.google.cloud.speech.v1.RecognitionConfigOrBuilder
        public AudioEncoding getEncoding() {
            return ((RecognitionConfig) this.instance).getEncoding();
        }

        @Override // com.google.cloud.speech.v1.RecognitionConfigOrBuilder
        public int getEncodingValue() {
            return ((RecognitionConfig) this.instance).getEncodingValue();
        }

        @Override // com.google.cloud.speech.v1.RecognitionConfigOrBuilder
        public String getLanguageCode() {
            return ((RecognitionConfig) this.instance).getLanguageCode();
        }

        @Override // com.google.cloud.speech.v1.RecognitionConfigOrBuilder
        public ByteString getLanguageCodeBytes() {
            return ((RecognitionConfig) this.instance).getLanguageCodeBytes();
        }

        @Override // com.google.cloud.speech.v1.RecognitionConfigOrBuilder
        public int getMaxAlternatives() {
            return ((RecognitionConfig) this.instance).getMaxAlternatives();
        }

        @Override // com.google.cloud.speech.v1.RecognitionConfigOrBuilder
        public boolean getProfanityFilter() {
            return ((RecognitionConfig) this.instance).getProfanityFilter();
        }

        @Override // com.google.cloud.speech.v1.RecognitionConfigOrBuilder
        public int getSampleRateHertz() {
            return ((RecognitionConfig) this.instance).getSampleRateHertz();
        }

        @Override // com.google.cloud.speech.v1.RecognitionConfigOrBuilder
        public SpeechContext getSpeechContexts(int i7) {
            return ((RecognitionConfig) this.instance).getSpeechContexts(i7);
        }

        @Override // com.google.cloud.speech.v1.RecognitionConfigOrBuilder
        public int getSpeechContextsCount() {
            return ((RecognitionConfig) this.instance).getSpeechContextsCount();
        }

        @Override // com.google.cloud.speech.v1.RecognitionConfigOrBuilder
        public List<SpeechContext> getSpeechContextsList() {
            return Collections.unmodifiableList(((RecognitionConfig) this.instance).getSpeechContextsList());
        }

        public Builder removeSpeechContexts(int i7) {
            copyOnWrite();
            ((RecognitionConfig) this.instance).removeSpeechContexts(i7);
            return this;
        }

        public Builder setEnableWordTimeOffsets(boolean z6) {
            copyOnWrite();
            ((RecognitionConfig) this.instance).setEnableWordTimeOffsets(z6);
            return this;
        }

        public Builder setEncoding(AudioEncoding audioEncoding) {
            copyOnWrite();
            ((RecognitionConfig) this.instance).setEncoding(audioEncoding);
            return this;
        }

        public Builder setEncodingValue(int i7) {
            copyOnWrite();
            ((RecognitionConfig) this.instance).setEncodingValue(i7);
            return this;
        }

        public Builder setLanguageCode(String str) {
            copyOnWrite();
            ((RecognitionConfig) this.instance).setLanguageCode(str);
            return this;
        }

        public Builder setLanguageCodeBytes(ByteString byteString) {
            copyOnWrite();
            ((RecognitionConfig) this.instance).setLanguageCodeBytes(byteString);
            return this;
        }

        public Builder setMaxAlternatives(int i7) {
            copyOnWrite();
            ((RecognitionConfig) this.instance).setMaxAlternatives(i7);
            return this;
        }

        public Builder setProfanityFilter(boolean z6) {
            copyOnWrite();
            ((RecognitionConfig) this.instance).setProfanityFilter(z6);
            return this;
        }

        public Builder setSampleRateHertz(int i7) {
            copyOnWrite();
            ((RecognitionConfig) this.instance).setSampleRateHertz(i7);
            return this;
        }

        public Builder setSpeechContexts(int i7, SpeechContext speechContext) {
            copyOnWrite();
            ((RecognitionConfig) this.instance).setSpeechContexts(i7, speechContext);
            return this;
        }

        private Builder() {
            super(RecognitionConfig.DEFAULT_INSTANCE);
        }

        public Builder addSpeechContexts(int i7, SpeechContext speechContext) {
            copyOnWrite();
            ((RecognitionConfig) this.instance).addSpeechContexts(i7, speechContext);
            return this;
        }

        public Builder setSpeechContexts(int i7, SpeechContext.Builder builder) {
            copyOnWrite();
            ((RecognitionConfig) this.instance).setSpeechContexts(i7, builder);
            return this;
        }

        public Builder addSpeechContexts(SpeechContext.Builder builder) {
            copyOnWrite();
            ((RecognitionConfig) this.instance).addSpeechContexts(builder);
            return this;
        }

        public Builder addSpeechContexts(int i7, SpeechContext.Builder builder) {
            copyOnWrite();
            ((RecognitionConfig) this.instance).addSpeechContexts(i7, builder);
            return this;
        }
    }

    static {
        RecognitionConfig recognitionConfig = new RecognitionConfig();
        DEFAULT_INSTANCE = recognitionConfig;
        recognitionConfig.makeImmutable();
    }

    private RecognitionConfig() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllSpeechContexts(Iterable<? extends SpeechContext> iterable) {
        ensureSpeechContextsIsMutable();
        AbstractMessageLite.addAll(iterable, this.speechContexts_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addSpeechContexts(SpeechContext speechContext) {
        speechContext.getClass();
        ensureSpeechContextsIsMutable();
        this.speechContexts_.add(speechContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEnableWordTimeOffsets() {
        this.enableWordTimeOffsets_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEncoding() {
        this.encoding_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLanguageCode() {
        this.languageCode_ = getDefaultInstance().getLanguageCode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMaxAlternatives() {
        this.maxAlternatives_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearProfanityFilter() {
        this.profanityFilter_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSampleRateHertz() {
        this.sampleRateHertz_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSpeechContexts() {
        this.speechContexts_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureSpeechContextsIsMutable() {
        if (this.speechContexts_.isModifiable()) {
            return;
        }
        this.speechContexts_ = GeneratedMessageLite.mutableCopy(this.speechContexts_);
    }

    public static RecognitionConfig getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static RecognitionConfig parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (RecognitionConfig) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static RecognitionConfig parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (RecognitionConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Parser<RecognitionConfig> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeSpeechContexts(int i7) {
        ensureSpeechContextsIsMutable();
        this.speechContexts_.remove(i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEnableWordTimeOffsets(boolean z6) {
        this.enableWordTimeOffsets_ = z6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEncoding(AudioEncoding audioEncoding) {
        audioEncoding.getClass();
        this.encoding_ = audioEncoding.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEncodingValue(int i7) {
        this.encoding_ = i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLanguageCode(String str) {
        str.getClass();
        this.languageCode_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLanguageCodeBytes(ByteString byteString) {
        byteString.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.languageCode_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMaxAlternatives(int i7) {
        this.maxAlternatives_ = i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProfanityFilter(boolean z6) {
        this.profanityFilter_ = z6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSampleRateHertz(int i7) {
        this.sampleRateHertz_ = i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSpeechContexts(int i7, SpeechContext speechContext) {
        speechContext.getClass();
        ensureSpeechContextsIsMutable();
        this.speechContexts_.set(i7, speechContext);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        AnonymousClass1 anonymousClass1 = null;
        boolean z6 = false;
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new RecognitionConfig();
            case 2:
                return DEFAULT_INSTANCE;
            case 3:
                this.speechContexts_.makeImmutable();
                return null;
            case 4:
                return new Builder(anonymousClass1);
            case 5:
                GeneratedMessageLite.Visitor visitor = (GeneratedMessageLite.Visitor) obj;
                RecognitionConfig recognitionConfig = (RecognitionConfig) obj2;
                int i7 = this.encoding_;
                boolean z7 = i7 != 0;
                int i8 = recognitionConfig.encoding_;
                this.encoding_ = visitor.visitInt(z7, i7, i8 != 0, i8);
                int i9 = this.sampleRateHertz_;
                boolean z8 = i9 != 0;
                int i10 = recognitionConfig.sampleRateHertz_;
                this.sampleRateHertz_ = visitor.visitInt(z8, i9, i10 != 0, i10);
                this.languageCode_ = visitor.visitString(!this.languageCode_.isEmpty(), this.languageCode_, !recognitionConfig.languageCode_.isEmpty(), recognitionConfig.languageCode_);
                int i11 = this.maxAlternatives_;
                boolean z9 = i11 != 0;
                int i12 = recognitionConfig.maxAlternatives_;
                this.maxAlternatives_ = visitor.visitInt(z9, i11, i12 != 0, i12);
                boolean z10 = this.profanityFilter_;
                boolean z11 = recognitionConfig.profanityFilter_;
                this.profanityFilter_ = visitor.visitBoolean(z10, z10, z11, z11);
                this.speechContexts_ = visitor.visitList(this.speechContexts_, recognitionConfig.speechContexts_);
                boolean z12 = this.enableWordTimeOffsets_;
                boolean z13 = recognitionConfig.enableWordTimeOffsets_;
                this.enableWordTimeOffsets_ = visitor.visitBoolean(z12, z12, z13, z13);
                if (visitor == GeneratedMessageLite.MergeFromVisitor.INSTANCE) {
                    this.bitField0_ |= recognitionConfig.bitField0_;
                }
                return this;
            case 6:
                CodedInputStream codedInputStream = (CodedInputStream) obj;
                ExtensionRegistryLite extensionRegistryLite = (ExtensionRegistryLite) obj2;
                while (!z6) {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag != 0) {
                            if (tag == 8) {
                                this.encoding_ = codedInputStream.readEnum();
                            } else if (tag == 16) {
                                this.sampleRateHertz_ = codedInputStream.readInt32();
                            } else if (tag == 26) {
                                this.languageCode_ = codedInputStream.readStringRequireUtf8();
                            } else if (tag == 32) {
                                this.maxAlternatives_ = codedInputStream.readInt32();
                            } else if (tag == 40) {
                                this.profanityFilter_ = codedInputStream.readBool();
                            } else if (tag == 50) {
                                if (!this.speechContexts_.isModifiable()) {
                                    this.speechContexts_ = GeneratedMessageLite.mutableCopy(this.speechContexts_);
                                }
                                this.speechContexts_.add((SpeechContext) codedInputStream.readMessage(SpeechContext.parser(), extensionRegistryLite));
                            } else if (tag == 64) {
                                this.enableWordTimeOffsets_ = codedInputStream.readBool();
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
                    synchronized (RecognitionConfig.class) {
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

    @Override // com.google.cloud.speech.v1.RecognitionConfigOrBuilder
    public boolean getEnableWordTimeOffsets() {
        return this.enableWordTimeOffsets_;
    }

    @Override // com.google.cloud.speech.v1.RecognitionConfigOrBuilder
    public AudioEncoding getEncoding() {
        AudioEncoding audioEncodingForNumber = AudioEncoding.forNumber(this.encoding_);
        return audioEncodingForNumber == null ? AudioEncoding.UNRECOGNIZED : audioEncodingForNumber;
    }

    @Override // com.google.cloud.speech.v1.RecognitionConfigOrBuilder
    public int getEncodingValue() {
        return this.encoding_;
    }

    @Override // com.google.cloud.speech.v1.RecognitionConfigOrBuilder
    public String getLanguageCode() {
        return this.languageCode_;
    }

    @Override // com.google.cloud.speech.v1.RecognitionConfigOrBuilder
    public ByteString getLanguageCodeBytes() {
        return ByteString.copyFromUtf8(this.languageCode_);
    }

    @Override // com.google.cloud.speech.v1.RecognitionConfigOrBuilder
    public int getMaxAlternatives() {
        return this.maxAlternatives_;
    }

    @Override // com.google.cloud.speech.v1.RecognitionConfigOrBuilder
    public boolean getProfanityFilter() {
        return this.profanityFilter_;
    }

    @Override // com.google.cloud.speech.v1.RecognitionConfigOrBuilder
    public int getSampleRateHertz() {
        return this.sampleRateHertz_;
    }

    @Override // com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i7 = this.memoizedSerializedSize;
        if (i7 != -1) {
            return i7;
        }
        int iComputeEnumSize = this.encoding_ != AudioEncoding.ENCODING_UNSPECIFIED.getNumber() ? CodedOutputStream.computeEnumSize(1, this.encoding_) : 0;
        int i8 = this.sampleRateHertz_;
        if (i8 != 0) {
            iComputeEnumSize += CodedOutputStream.computeInt32Size(2, i8);
        }
        if (!this.languageCode_.isEmpty()) {
            iComputeEnumSize += CodedOutputStream.computeStringSize(3, getLanguageCode());
        }
        int i9 = this.maxAlternatives_;
        if (i9 != 0) {
            iComputeEnumSize += CodedOutputStream.computeInt32Size(4, i9);
        }
        boolean z6 = this.profanityFilter_;
        if (z6) {
            iComputeEnumSize += CodedOutputStream.computeBoolSize(5, z6);
        }
        for (int i10 = 0; i10 < this.speechContexts_.size(); i10++) {
            iComputeEnumSize += CodedOutputStream.computeMessageSize(6, this.speechContexts_.get(i10));
        }
        boolean z7 = this.enableWordTimeOffsets_;
        if (z7) {
            iComputeEnumSize += CodedOutputStream.computeBoolSize(8, z7);
        }
        this.memoizedSerializedSize = iComputeEnumSize;
        return iComputeEnumSize;
    }

    @Override // com.google.cloud.speech.v1.RecognitionConfigOrBuilder
    public SpeechContext getSpeechContexts(int i7) {
        return this.speechContexts_.get(i7);
    }

    @Override // com.google.cloud.speech.v1.RecognitionConfigOrBuilder
    public int getSpeechContextsCount() {
        return this.speechContexts_.size();
    }

    @Override // com.google.cloud.speech.v1.RecognitionConfigOrBuilder
    public List<SpeechContext> getSpeechContextsList() {
        return this.speechContexts_;
    }

    public SpeechContextOrBuilder getSpeechContextsOrBuilder(int i7) {
        return this.speechContexts_.get(i7);
    }

    public List<? extends SpeechContextOrBuilder> getSpeechContextsOrBuilderList() {
        return this.speechContexts_;
    }

    @Override // com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (this.encoding_ != AudioEncoding.ENCODING_UNSPECIFIED.getNumber()) {
            codedOutputStream.writeEnum(1, this.encoding_);
        }
        int i7 = this.sampleRateHertz_;
        if (i7 != 0) {
            codedOutputStream.writeInt32(2, i7);
        }
        if (!this.languageCode_.isEmpty()) {
            codedOutputStream.writeString(3, getLanguageCode());
        }
        int i8 = this.maxAlternatives_;
        if (i8 != 0) {
            codedOutputStream.writeInt32(4, i8);
        }
        boolean z6 = this.profanityFilter_;
        if (z6) {
            codedOutputStream.writeBool(5, z6);
        }
        for (int i9 = 0; i9 < this.speechContexts_.size(); i9++) {
            codedOutputStream.writeMessage(6, this.speechContexts_.get(i9));
        }
        boolean z7 = this.enableWordTimeOffsets_;
        if (z7) {
            codedOutputStream.writeBool(8, z7);
        }
    }

    public static Builder newBuilder(RecognitionConfig recognitionConfig) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(recognitionConfig);
    }

    public static RecognitionConfig parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (RecognitionConfig) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static RecognitionConfig parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (RecognitionConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static RecognitionConfig parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (RecognitionConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addSpeechContexts(int i7, SpeechContext speechContext) {
        speechContext.getClass();
        ensureSpeechContextsIsMutable();
        this.speechContexts_.add(i7, speechContext);
    }

    public static RecognitionConfig parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (RecognitionConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSpeechContexts(int i7, SpeechContext.Builder builder) {
        ensureSpeechContextsIsMutable();
        this.speechContexts_.set(i7, builder.build());
    }

    public static RecognitionConfig parseFrom(InputStream inputStream) throws IOException {
        return (RecognitionConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static RecognitionConfig parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (RecognitionConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addSpeechContexts(SpeechContext.Builder builder) {
        ensureSpeechContextsIsMutable();
        this.speechContexts_.add(builder.build());
    }

    public static RecognitionConfig parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (RecognitionConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static RecognitionConfig parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (RecognitionConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addSpeechContexts(int i7, SpeechContext.Builder builder) {
        ensureSpeechContextsIsMutable();
        this.speechContexts_.add(i7, builder.build());
    }
}
