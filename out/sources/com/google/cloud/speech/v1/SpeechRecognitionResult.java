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
public final class SpeechRecognitionResult extends GeneratedMessageLite<SpeechRecognitionResult, Builder> implements SpeechRecognitionResultOrBuilder {
    public static final int ALTERNATIVES_FIELD_NUMBER = 1;
    private static final SpeechRecognitionResult DEFAULT_INSTANCE;
    private static volatile Parser<SpeechRecognitionResult> PARSER;
    private Internal.ProtobufList<SpeechRecognitionAlternative> alternatives_ = GeneratedMessageLite.emptyProtobufList();

    /* JADX INFO: renamed from: com.google.cloud.speech.v1.SpeechRecognitionResult$1, reason: invalid class name */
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

    public static final class Builder extends GeneratedMessageLite.Builder<SpeechRecognitionResult, Builder> implements SpeechRecognitionResultOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        public Builder addAllAlternatives(Iterable<? extends SpeechRecognitionAlternative> iterable) {
            copyOnWrite();
            ((SpeechRecognitionResult) this.instance).addAllAlternatives(iterable);
            return this;
        }

        public Builder addAlternatives(SpeechRecognitionAlternative speechRecognitionAlternative) {
            copyOnWrite();
            ((SpeechRecognitionResult) this.instance).addAlternatives(speechRecognitionAlternative);
            return this;
        }

        public Builder clearAlternatives() {
            copyOnWrite();
            ((SpeechRecognitionResult) this.instance).clearAlternatives();
            return this;
        }

        @Override // com.google.cloud.speech.v1.SpeechRecognitionResultOrBuilder
        public SpeechRecognitionAlternative getAlternatives(int i7) {
            return ((SpeechRecognitionResult) this.instance).getAlternatives(i7);
        }

        @Override // com.google.cloud.speech.v1.SpeechRecognitionResultOrBuilder
        public int getAlternativesCount() {
            return ((SpeechRecognitionResult) this.instance).getAlternativesCount();
        }

        @Override // com.google.cloud.speech.v1.SpeechRecognitionResultOrBuilder
        public List<SpeechRecognitionAlternative> getAlternativesList() {
            return Collections.unmodifiableList(((SpeechRecognitionResult) this.instance).getAlternativesList());
        }

        public Builder removeAlternatives(int i7) {
            copyOnWrite();
            ((SpeechRecognitionResult) this.instance).removeAlternatives(i7);
            return this;
        }

        public Builder setAlternatives(int i7, SpeechRecognitionAlternative speechRecognitionAlternative) {
            copyOnWrite();
            ((SpeechRecognitionResult) this.instance).setAlternatives(i7, speechRecognitionAlternative);
            return this;
        }

        private Builder() {
            super(SpeechRecognitionResult.DEFAULT_INSTANCE);
        }

        public Builder addAlternatives(int i7, SpeechRecognitionAlternative speechRecognitionAlternative) {
            copyOnWrite();
            ((SpeechRecognitionResult) this.instance).addAlternatives(i7, speechRecognitionAlternative);
            return this;
        }

        public Builder setAlternatives(int i7, SpeechRecognitionAlternative.Builder builder) {
            copyOnWrite();
            ((SpeechRecognitionResult) this.instance).setAlternatives(i7, builder);
            return this;
        }

        public Builder addAlternatives(SpeechRecognitionAlternative.Builder builder) {
            copyOnWrite();
            ((SpeechRecognitionResult) this.instance).addAlternatives(builder);
            return this;
        }

        public Builder addAlternatives(int i7, SpeechRecognitionAlternative.Builder builder) {
            copyOnWrite();
            ((SpeechRecognitionResult) this.instance).addAlternatives(i7, builder);
            return this;
        }
    }

    static {
        SpeechRecognitionResult speechRecognitionResult = new SpeechRecognitionResult();
        DEFAULT_INSTANCE = speechRecognitionResult;
        speechRecognitionResult.makeImmutable();
    }

    private SpeechRecognitionResult() {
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

    private void ensureAlternativesIsMutable() {
        if (this.alternatives_.isModifiable()) {
            return;
        }
        this.alternatives_ = GeneratedMessageLite.mutableCopy(this.alternatives_);
    }

    public static SpeechRecognitionResult getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static SpeechRecognitionResult parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (SpeechRecognitionResult) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static SpeechRecognitionResult parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (SpeechRecognitionResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Parser<SpeechRecognitionResult> parser() {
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

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        AnonymousClass1 anonymousClass1 = null;
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new SpeechRecognitionResult();
            case 2:
                return DEFAULT_INSTANCE;
            case 3:
                this.alternatives_.makeImmutable();
                return null;
            case 4:
                return new Builder(anonymousClass1);
            case 5:
                this.alternatives_ = ((GeneratedMessageLite.Visitor) obj).visitList(this.alternatives_, ((SpeechRecognitionResult) obj2).alternatives_);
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
                                if (!this.alternatives_.isModifiable()) {
                                    this.alternatives_ = GeneratedMessageLite.mutableCopy(this.alternatives_);
                                }
                                this.alternatives_.add((SpeechRecognitionAlternative) codedInputStream.readMessage(SpeechRecognitionAlternative.parser(), extensionRegistryLite));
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
                    synchronized (SpeechRecognitionResult.class) {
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

    @Override // com.google.cloud.speech.v1.SpeechRecognitionResultOrBuilder
    public SpeechRecognitionAlternative getAlternatives(int i7) {
        return this.alternatives_.get(i7);
    }

    @Override // com.google.cloud.speech.v1.SpeechRecognitionResultOrBuilder
    public int getAlternativesCount() {
        return this.alternatives_.size();
    }

    @Override // com.google.cloud.speech.v1.SpeechRecognitionResultOrBuilder
    public List<SpeechRecognitionAlternative> getAlternativesList() {
        return this.alternatives_;
    }

    public SpeechRecognitionAlternativeOrBuilder getAlternativesOrBuilder(int i7) {
        return this.alternatives_.get(i7);
    }

    public List<? extends SpeechRecognitionAlternativeOrBuilder> getAlternativesOrBuilderList() {
        return this.alternatives_;
    }

    @Override // com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i7 = this.memoizedSerializedSize;
        if (i7 != -1) {
            return i7;
        }
        int iComputeMessageSize = 0;
        for (int i8 = 0; i8 < this.alternatives_.size(); i8++) {
            iComputeMessageSize += CodedOutputStream.computeMessageSize(1, this.alternatives_.get(i8));
        }
        this.memoizedSerializedSize = iComputeMessageSize;
        return iComputeMessageSize;
    }

    @Override // com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        for (int i7 = 0; i7 < this.alternatives_.size(); i7++) {
            codedOutputStream.writeMessage(1, this.alternatives_.get(i7));
        }
    }

    public static Builder newBuilder(SpeechRecognitionResult speechRecognitionResult) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(speechRecognitionResult);
    }

    public static SpeechRecognitionResult parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (SpeechRecognitionResult) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static SpeechRecognitionResult parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (SpeechRecognitionResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static SpeechRecognitionResult parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (SpeechRecognitionResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAlternatives(int i7, SpeechRecognitionAlternative speechRecognitionAlternative) {
        speechRecognitionAlternative.getClass();
        ensureAlternativesIsMutable();
        this.alternatives_.add(i7, speechRecognitionAlternative);
    }

    public static SpeechRecognitionResult parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (SpeechRecognitionResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAlternatives(int i7, SpeechRecognitionAlternative.Builder builder) {
        ensureAlternativesIsMutable();
        this.alternatives_.set(i7, builder.build());
    }

    public static SpeechRecognitionResult parseFrom(InputStream inputStream) throws IOException {
        return (SpeechRecognitionResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static SpeechRecognitionResult parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (SpeechRecognitionResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAlternatives(SpeechRecognitionAlternative.Builder builder) {
        ensureAlternativesIsMutable();
        this.alternatives_.add(builder.build());
    }

    public static SpeechRecognitionResult parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (SpeechRecognitionResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static SpeechRecognitionResult parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (SpeechRecognitionResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAlternatives(int i7, SpeechRecognitionAlternative.Builder builder) {
        ensureAlternativesIsMutable();
        this.alternatives_.add(i7, builder.build());
    }
}
