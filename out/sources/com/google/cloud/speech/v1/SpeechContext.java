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
public final class SpeechContext extends GeneratedMessageLite<SpeechContext, Builder> implements SpeechContextOrBuilder {
    private static final SpeechContext DEFAULT_INSTANCE;
    private static volatile Parser<SpeechContext> PARSER = null;
    public static final int PHRASES_FIELD_NUMBER = 1;
    private Internal.ProtobufList<String> phrases_ = GeneratedMessageLite.emptyProtobufList();

    /* JADX INFO: renamed from: com.google.cloud.speech.v1.SpeechContext$1, reason: invalid class name */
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

    public static final class Builder extends GeneratedMessageLite.Builder<SpeechContext, Builder> implements SpeechContextOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        public Builder addAllPhrases(Iterable<String> iterable) {
            copyOnWrite();
            ((SpeechContext) this.instance).addAllPhrases(iterable);
            return this;
        }

        public Builder addPhrases(String str) {
            copyOnWrite();
            ((SpeechContext) this.instance).addPhrases(str);
            return this;
        }

        public Builder addPhrasesBytes(ByteString byteString) {
            copyOnWrite();
            ((SpeechContext) this.instance).addPhrasesBytes(byteString);
            return this;
        }

        public Builder clearPhrases() {
            copyOnWrite();
            ((SpeechContext) this.instance).clearPhrases();
            return this;
        }

        @Override // com.google.cloud.speech.v1.SpeechContextOrBuilder
        public String getPhrases(int i7) {
            return ((SpeechContext) this.instance).getPhrases(i7);
        }

        @Override // com.google.cloud.speech.v1.SpeechContextOrBuilder
        public ByteString getPhrasesBytes(int i7) {
            return ((SpeechContext) this.instance).getPhrasesBytes(i7);
        }

        @Override // com.google.cloud.speech.v1.SpeechContextOrBuilder
        public int getPhrasesCount() {
            return ((SpeechContext) this.instance).getPhrasesCount();
        }

        @Override // com.google.cloud.speech.v1.SpeechContextOrBuilder
        public List<String> getPhrasesList() {
            return Collections.unmodifiableList(((SpeechContext) this.instance).getPhrasesList());
        }

        public Builder setPhrases(int i7, String str) {
            copyOnWrite();
            ((SpeechContext) this.instance).setPhrases(i7, str);
            return this;
        }

        private Builder() {
            super(SpeechContext.DEFAULT_INSTANCE);
        }
    }

    static {
        SpeechContext speechContext = new SpeechContext();
        DEFAULT_INSTANCE = speechContext;
        speechContext.makeImmutable();
    }

    private SpeechContext() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllPhrases(Iterable<String> iterable) {
        ensurePhrasesIsMutable();
        AbstractMessageLite.addAll(iterable, this.phrases_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addPhrases(String str) {
        str.getClass();
        ensurePhrasesIsMutable();
        this.phrases_.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addPhrasesBytes(ByteString byteString) {
        byteString.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        ensurePhrasesIsMutable();
        this.phrases_.add(byteString.toStringUtf8());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPhrases() {
        this.phrases_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensurePhrasesIsMutable() {
        if (this.phrases_.isModifiable()) {
            return;
        }
        this.phrases_ = GeneratedMessageLite.mutableCopy(this.phrases_);
    }

    public static SpeechContext getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static SpeechContext parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (SpeechContext) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static SpeechContext parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (SpeechContext) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Parser<SpeechContext> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPhrases(int i7, String str) {
        str.getClass();
        ensurePhrasesIsMutable();
        this.phrases_.set(i7, str);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        AnonymousClass1 anonymousClass1 = null;
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new SpeechContext();
            case 2:
                return DEFAULT_INSTANCE;
            case 3:
                this.phrases_.makeImmutable();
                return null;
            case 4:
                return new Builder(anonymousClass1);
            case 5:
                this.phrases_ = ((GeneratedMessageLite.Visitor) obj).visitList(this.phrases_, ((SpeechContext) obj2).phrases_);
                GeneratedMessageLite.MergeFromVisitor mergeFromVisitor = GeneratedMessageLite.MergeFromVisitor.INSTANCE;
                return this;
            case 6:
                CodedInputStream codedInputStream = (CodedInputStream) obj;
                boolean z6 = false;
                while (!z6) {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag != 0) {
                            if (tag == 10) {
                                String stringRequireUtf8 = codedInputStream.readStringRequireUtf8();
                                if (!this.phrases_.isModifiable()) {
                                    this.phrases_ = GeneratedMessageLite.mutableCopy(this.phrases_);
                                }
                                this.phrases_.add(stringRequireUtf8);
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
                    synchronized (SpeechContext.class) {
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

    @Override // com.google.cloud.speech.v1.SpeechContextOrBuilder
    public String getPhrases(int i7) {
        return this.phrases_.get(i7);
    }

    @Override // com.google.cloud.speech.v1.SpeechContextOrBuilder
    public ByteString getPhrasesBytes(int i7) {
        return ByteString.copyFromUtf8(this.phrases_.get(i7));
    }

    @Override // com.google.cloud.speech.v1.SpeechContextOrBuilder
    public int getPhrasesCount() {
        return this.phrases_.size();
    }

    @Override // com.google.cloud.speech.v1.SpeechContextOrBuilder
    public List<String> getPhrasesList() {
        return this.phrases_;
    }

    @Override // com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i7 = this.memoizedSerializedSize;
        if (i7 != -1) {
            return i7;
        }
        int iComputeStringSizeNoTag = 0;
        for (int i8 = 0; i8 < this.phrases_.size(); i8++) {
            iComputeStringSizeNoTag += CodedOutputStream.computeStringSizeNoTag(this.phrases_.get(i8));
        }
        int size = iComputeStringSizeNoTag + getPhrasesList().size();
        this.memoizedSerializedSize = size;
        return size;
    }

    @Override // com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        for (int i7 = 0; i7 < this.phrases_.size(); i7++) {
            codedOutputStream.writeString(1, this.phrases_.get(i7));
        }
    }

    public static Builder newBuilder(SpeechContext speechContext) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(speechContext);
    }

    public static SpeechContext parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (SpeechContext) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static SpeechContext parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (SpeechContext) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static SpeechContext parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (SpeechContext) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static SpeechContext parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (SpeechContext) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static SpeechContext parseFrom(InputStream inputStream) throws IOException {
        return (SpeechContext) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static SpeechContext parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (SpeechContext) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static SpeechContext parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (SpeechContext) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static SpeechContext parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (SpeechContext) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
