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

/* JADX INFO: loaded from: classes5.dex */
public final class RecognitionAudio extends GeneratedMessageLite<RecognitionAudio, Builder> implements RecognitionAudioOrBuilder {
    public static final int CONTENT_FIELD_NUMBER = 1;
    private static final RecognitionAudio DEFAULT_INSTANCE;
    private static volatile Parser<RecognitionAudio> PARSER = null;
    public static final int URI_FIELD_NUMBER = 2;
    private int audioSourceCase_ = 0;
    private Object audioSource_;

    /* JADX INFO: renamed from: com.google.cloud.speech.v1.RecognitionAudio$1, reason: invalid class name */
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

    public enum AudioSourceCase implements Internal.EnumLite {
        CONTENT(1),
        URI(2),
        AUDIOSOURCE_NOT_SET(0);

        private final int value;

        AudioSourceCase(int i7) {
            this.value = i7;
        }

        public static AudioSourceCase forNumber(int i7) {
            if (i7 == 0) {
                return AUDIOSOURCE_NOT_SET;
            }
            if (i7 == 1) {
                return CONTENT;
            }
            if (i7 != 2) {
                return null;
            }
            return URI;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public int getNumber() {
            return this.value;
        }

        @Deprecated
        public static AudioSourceCase valueOf(int i7) {
            return forNumber(i7);
        }
    }

    public static final class Builder extends GeneratedMessageLite.Builder<RecognitionAudio, Builder> implements RecognitionAudioOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        public Builder clearAudioSource() {
            copyOnWrite();
            ((RecognitionAudio) this.instance).clearAudioSource();
            return this;
        }

        public Builder clearContent() {
            copyOnWrite();
            ((RecognitionAudio) this.instance).clearContent();
            return this;
        }

        public Builder clearUri() {
            copyOnWrite();
            ((RecognitionAudio) this.instance).clearUri();
            return this;
        }

        @Override // com.google.cloud.speech.v1.RecognitionAudioOrBuilder
        public AudioSourceCase getAudioSourceCase() {
            return ((RecognitionAudio) this.instance).getAudioSourceCase();
        }

        @Override // com.google.cloud.speech.v1.RecognitionAudioOrBuilder
        public ByteString getContent() {
            return ((RecognitionAudio) this.instance).getContent();
        }

        @Override // com.google.cloud.speech.v1.RecognitionAudioOrBuilder
        public String getUri() {
            return ((RecognitionAudio) this.instance).getUri();
        }

        @Override // com.google.cloud.speech.v1.RecognitionAudioOrBuilder
        public ByteString getUriBytes() {
            return ((RecognitionAudio) this.instance).getUriBytes();
        }

        public Builder setContent(ByteString byteString) {
            copyOnWrite();
            ((RecognitionAudio) this.instance).setContent(byteString);
            return this;
        }

        public Builder setUri(String str) {
            copyOnWrite();
            ((RecognitionAudio) this.instance).setUri(str);
            return this;
        }

        public Builder setUriBytes(ByteString byteString) {
            copyOnWrite();
            ((RecognitionAudio) this.instance).setUriBytes(byteString);
            return this;
        }

        private Builder() {
            super(RecognitionAudio.DEFAULT_INSTANCE);
        }
    }

    static {
        RecognitionAudio recognitionAudio = new RecognitionAudio();
        DEFAULT_INSTANCE = recognitionAudio;
        recognitionAudio.makeImmutable();
    }

    private RecognitionAudio() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAudioSource() {
        this.audioSourceCase_ = 0;
        this.audioSource_ = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearContent() {
        if (this.audioSourceCase_ == 1) {
            this.audioSourceCase_ = 0;
            this.audioSource_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearUri() {
        if (this.audioSourceCase_ == 2) {
            this.audioSourceCase_ = 0;
            this.audioSource_ = null;
        }
    }

    public static RecognitionAudio getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static RecognitionAudio parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (RecognitionAudio) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static RecognitionAudio parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (RecognitionAudio) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Parser<RecognitionAudio> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setContent(ByteString byteString) {
        byteString.getClass();
        this.audioSourceCase_ = 1;
        this.audioSource_ = byteString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUri(String str) {
        str.getClass();
        this.audioSourceCase_ = 2;
        this.audioSource_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUriBytes(ByteString byteString) {
        byteString.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.audioSourceCase_ = 2;
        this.audioSource_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        int i7;
        AnonymousClass1 anonymousClass1 = null;
        boolean z6 = false;
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new RecognitionAudio();
            case 2:
                return DEFAULT_INSTANCE;
            case 3:
                return null;
            case 4:
                return new Builder(anonymousClass1);
            case 5:
                GeneratedMessageLite.Visitor visitor = (GeneratedMessageLite.Visitor) obj;
                RecognitionAudio recognitionAudio = (RecognitionAudio) obj2;
                int iOrdinal = recognitionAudio.getAudioSourceCase().ordinal();
                if (iOrdinal == 0) {
                    this.audioSource_ = visitor.visitOneofByteString(this.audioSourceCase_ == 1, this.audioSource_, recognitionAudio.audioSource_);
                } else if (iOrdinal == 1) {
                    this.audioSource_ = visitor.visitOneofString(this.audioSourceCase_ == 2, this.audioSource_, recognitionAudio.audioSource_);
                } else if (iOrdinal == 2) {
                    visitor.visitOneofNotSet(this.audioSourceCase_ != 0);
                }
                if (visitor == GeneratedMessageLite.MergeFromVisitor.INSTANCE && (i7 = recognitionAudio.audioSourceCase_) != 0) {
                    this.audioSourceCase_ = i7;
                }
                return this;
            case 6:
                CodedInputStream codedInputStream = (CodedInputStream) obj;
                while (!z6) {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag != 0) {
                            if (tag == 10) {
                                this.audioSourceCase_ = 1;
                                this.audioSource_ = codedInputStream.readBytes();
                            } else if (tag == 18) {
                                String stringRequireUtf8 = codedInputStream.readStringRequireUtf8();
                                this.audioSourceCase_ = 2;
                                this.audioSource_ = stringRequireUtf8;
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
                    synchronized (RecognitionAudio.class) {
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

    @Override // com.google.cloud.speech.v1.RecognitionAudioOrBuilder
    public AudioSourceCase getAudioSourceCase() {
        return AudioSourceCase.forNumber(this.audioSourceCase_);
    }

    @Override // com.google.cloud.speech.v1.RecognitionAudioOrBuilder
    public ByteString getContent() {
        return this.audioSourceCase_ == 1 ? (ByteString) this.audioSource_ : ByteString.EMPTY;
    }

    @Override // com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i7 = this.memoizedSerializedSize;
        if (i7 != -1) {
            return i7;
        }
        int iComputeBytesSize = this.audioSourceCase_ == 1 ? CodedOutputStream.computeBytesSize(1, (ByteString) this.audioSource_) : 0;
        if (this.audioSourceCase_ == 2) {
            iComputeBytesSize += CodedOutputStream.computeStringSize(2, getUri());
        }
        this.memoizedSerializedSize = iComputeBytesSize;
        return iComputeBytesSize;
    }

    @Override // com.google.cloud.speech.v1.RecognitionAudioOrBuilder
    public String getUri() {
        return this.audioSourceCase_ == 2 ? (String) this.audioSource_ : "";
    }

    @Override // com.google.cloud.speech.v1.RecognitionAudioOrBuilder
    public ByteString getUriBytes() {
        return ByteString.copyFromUtf8(this.audioSourceCase_ == 2 ? (String) this.audioSource_ : "");
    }

    @Override // com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (this.audioSourceCase_ == 1) {
            codedOutputStream.writeBytes(1, (ByteString) this.audioSource_);
        }
        if (this.audioSourceCase_ == 2) {
            codedOutputStream.writeString(2, getUri());
        }
    }

    public static Builder newBuilder(RecognitionAudio recognitionAudio) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(recognitionAudio);
    }

    public static RecognitionAudio parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (RecognitionAudio) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static RecognitionAudio parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (RecognitionAudio) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static RecognitionAudio parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (RecognitionAudio) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static RecognitionAudio parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (RecognitionAudio) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static RecognitionAudio parseFrom(InputStream inputStream) throws IOException {
        return (RecognitionAudio) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static RecognitionAudio parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (RecognitionAudio) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static RecognitionAudio parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (RecognitionAudio) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static RecognitionAudio parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (RecognitionAudio) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
