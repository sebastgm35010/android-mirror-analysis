package com.google.cloud.speech.v1;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Duration;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public final class WordInfo extends GeneratedMessageLite<WordInfo, Builder> implements WordInfoOrBuilder {
    private static final WordInfo DEFAULT_INSTANCE;
    public static final int END_TIME_FIELD_NUMBER = 2;
    private static volatile Parser<WordInfo> PARSER = null;
    public static final int START_TIME_FIELD_NUMBER = 1;
    public static final int WORD_FIELD_NUMBER = 3;
    private Duration endTime_;
    private Duration startTime_;
    private String word_ = "";

    /* JADX INFO: renamed from: com.google.cloud.speech.v1.WordInfo$1, reason: invalid class name */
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

    public static final class Builder extends GeneratedMessageLite.Builder<WordInfo, Builder> implements WordInfoOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        public Builder clearEndTime() {
            copyOnWrite();
            ((WordInfo) this.instance).clearEndTime();
            return this;
        }

        public Builder clearStartTime() {
            copyOnWrite();
            ((WordInfo) this.instance).clearStartTime();
            return this;
        }

        public Builder clearWord() {
            copyOnWrite();
            ((WordInfo) this.instance).clearWord();
            return this;
        }

        @Override // com.google.cloud.speech.v1.WordInfoOrBuilder
        public Duration getEndTime() {
            return ((WordInfo) this.instance).getEndTime();
        }

        @Override // com.google.cloud.speech.v1.WordInfoOrBuilder
        public Duration getStartTime() {
            return ((WordInfo) this.instance).getStartTime();
        }

        @Override // com.google.cloud.speech.v1.WordInfoOrBuilder
        public String getWord() {
            return ((WordInfo) this.instance).getWord();
        }

        @Override // com.google.cloud.speech.v1.WordInfoOrBuilder
        public ByteString getWordBytes() {
            return ((WordInfo) this.instance).getWordBytes();
        }

        @Override // com.google.cloud.speech.v1.WordInfoOrBuilder
        public boolean hasEndTime() {
            return ((WordInfo) this.instance).hasEndTime();
        }

        @Override // com.google.cloud.speech.v1.WordInfoOrBuilder
        public boolean hasStartTime() {
            return ((WordInfo) this.instance).hasStartTime();
        }

        public Builder mergeEndTime(Duration duration) {
            copyOnWrite();
            ((WordInfo) this.instance).mergeEndTime(duration);
            return this;
        }

        public Builder mergeStartTime(Duration duration) {
            copyOnWrite();
            ((WordInfo) this.instance).mergeStartTime(duration);
            return this;
        }

        public Builder setEndTime(Duration duration) {
            copyOnWrite();
            ((WordInfo) this.instance).setEndTime(duration);
            return this;
        }

        public Builder setStartTime(Duration duration) {
            copyOnWrite();
            ((WordInfo) this.instance).setStartTime(duration);
            return this;
        }

        public Builder setWord(String str) {
            copyOnWrite();
            ((WordInfo) this.instance).setWord(str);
            return this;
        }

        public Builder setWordBytes(ByteString byteString) {
            copyOnWrite();
            ((WordInfo) this.instance).setWordBytes(byteString);
            return this;
        }

        private Builder() {
            super(WordInfo.DEFAULT_INSTANCE);
        }

        public Builder setEndTime(Duration.Builder builder) {
            copyOnWrite();
            ((WordInfo) this.instance).setEndTime(builder);
            return this;
        }

        public Builder setStartTime(Duration.Builder builder) {
            copyOnWrite();
            ((WordInfo) this.instance).setStartTime(builder);
            return this;
        }
    }

    static {
        WordInfo wordInfo = new WordInfo();
        DEFAULT_INSTANCE = wordInfo;
        wordInfo.makeImmutable();
    }

    private WordInfo() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEndTime() {
        this.endTime_ = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStartTime() {
        this.startTime_ = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearWord() {
        this.word_ = getDefaultInstance().getWord();
    }

    public static WordInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeEndTime(Duration duration) {
        Duration duration2 = this.endTime_;
        if (duration2 == null || duration2 == Duration.getDefaultInstance()) {
            this.endTime_ = duration;
        } else {
            this.endTime_ = Duration.newBuilder(this.endTime_).mergeFrom(duration).buildPartial();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeStartTime(Duration duration) {
        Duration duration2 = this.startTime_;
        if (duration2 == null || duration2 == Duration.getDefaultInstance()) {
            this.startTime_ = duration;
        } else {
            this.startTime_ = Duration.newBuilder(this.startTime_).mergeFrom(duration).buildPartial();
        }
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static WordInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WordInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WordInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WordInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Parser<WordInfo> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEndTime(Duration duration) {
        duration.getClass();
        this.endTime_ = duration;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStartTime(Duration duration) {
        duration.getClass();
        this.startTime_ = duration;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWord(String str) {
        str.getClass();
        this.word_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWordBytes(ByteString byteString) {
        byteString.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.word_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        AnonymousClass1 anonymousClass1 = null;
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new WordInfo();
            case 2:
                return DEFAULT_INSTANCE;
            case 3:
                return null;
            case 4:
                return new Builder(anonymousClass1);
            case 5:
                GeneratedMessageLite.Visitor visitor = (GeneratedMessageLite.Visitor) obj;
                WordInfo wordInfo = (WordInfo) obj2;
                this.startTime_ = (Duration) visitor.visitMessage(this.startTime_, wordInfo.startTime_);
                this.endTime_ = (Duration) visitor.visitMessage(this.endTime_, wordInfo.endTime_);
                this.word_ = visitor.visitString(!this.word_.isEmpty(), this.word_, true ^ wordInfo.word_.isEmpty(), wordInfo.word_);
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
                                Duration duration = this.startTime_;
                                Duration.Builder builder = duration != null ? duration.toBuilder() : null;
                                Duration duration2 = (Duration) codedInputStream.readMessage(Duration.parser(), extensionRegistryLite);
                                this.startTime_ = duration2;
                                if (builder != null) {
                                    builder.mergeFrom(duration2);
                                    this.startTime_ = builder.buildPartial();
                                }
                            } else if (tag == 18) {
                                Duration duration3 = this.endTime_;
                                Duration.Builder builder2 = duration3 != null ? duration3.toBuilder() : null;
                                Duration duration4 = (Duration) codedInputStream.readMessage(Duration.parser(), extensionRegistryLite);
                                this.endTime_ = duration4;
                                if (builder2 != null) {
                                    builder2.mergeFrom(duration4);
                                    this.endTime_ = builder2.buildPartial();
                                }
                            } else if (tag == 26) {
                                this.word_ = codedInputStream.readStringRequireUtf8();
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
                    synchronized (WordInfo.class) {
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

    @Override // com.google.cloud.speech.v1.WordInfoOrBuilder
    public Duration getEndTime() {
        Duration duration = this.endTime_;
        return duration == null ? Duration.getDefaultInstance() : duration;
    }

    @Override // com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i7 = this.memoizedSerializedSize;
        if (i7 != -1) {
            return i7;
        }
        int iComputeMessageSize = this.startTime_ != null ? CodedOutputStream.computeMessageSize(1, getStartTime()) : 0;
        if (this.endTime_ != null) {
            iComputeMessageSize += CodedOutputStream.computeMessageSize(2, getEndTime());
        }
        if (!this.word_.isEmpty()) {
            iComputeMessageSize += CodedOutputStream.computeStringSize(3, getWord());
        }
        this.memoizedSerializedSize = iComputeMessageSize;
        return iComputeMessageSize;
    }

    @Override // com.google.cloud.speech.v1.WordInfoOrBuilder
    public Duration getStartTime() {
        Duration duration = this.startTime_;
        return duration == null ? Duration.getDefaultInstance() : duration;
    }

    @Override // com.google.cloud.speech.v1.WordInfoOrBuilder
    public String getWord() {
        return this.word_;
    }

    @Override // com.google.cloud.speech.v1.WordInfoOrBuilder
    public ByteString getWordBytes() {
        return ByteString.copyFromUtf8(this.word_);
    }

    @Override // com.google.cloud.speech.v1.WordInfoOrBuilder
    public boolean hasEndTime() {
        return this.endTime_ != null;
    }

    @Override // com.google.cloud.speech.v1.WordInfoOrBuilder
    public boolean hasStartTime() {
        return this.startTime_ != null;
    }

    @Override // com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (this.startTime_ != null) {
            codedOutputStream.writeMessage(1, getStartTime());
        }
        if (this.endTime_ != null) {
            codedOutputStream.writeMessage(2, getEndTime());
        }
        if (this.word_.isEmpty()) {
            return;
        }
        codedOutputStream.writeString(3, getWord());
    }

    public static Builder newBuilder(WordInfo wordInfo) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(wordInfo);
    }

    public static WordInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WordInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WordInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WordInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WordInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WordInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEndTime(Duration.Builder builder) {
        this.endTime_ = builder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStartTime(Duration.Builder builder) {
        this.startTime_ = builder.build();
    }

    public static WordInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WordInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WordInfo parseFrom(InputStream inputStream) throws IOException {
        return (WordInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WordInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WordInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WordInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WordInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WordInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WordInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
