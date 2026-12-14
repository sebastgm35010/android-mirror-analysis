package com.google.logging.v2;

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
public final class ListSinksResponse extends GeneratedMessageLite<ListSinksResponse, Builder> implements ListSinksResponseOrBuilder {
    private static final ListSinksResponse DEFAULT_INSTANCE;
    public static final int NEXT_PAGE_TOKEN_FIELD_NUMBER = 2;
    private static volatile Parser<ListSinksResponse> PARSER = null;
    public static final int SINKS_FIELD_NUMBER = 1;
    private int bitField0_;
    private Internal.ProtobufList<LogSink> sinks_ = GeneratedMessageLite.emptyProtobufList();
    private String nextPageToken_ = "";

    /* JADX INFO: renamed from: com.google.logging.v2.ListSinksResponse$1, reason: invalid class name */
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

    public static final class Builder extends GeneratedMessageLite.Builder<ListSinksResponse, Builder> implements ListSinksResponseOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        public Builder addAllSinks(Iterable<? extends LogSink> iterable) {
            copyOnWrite();
            ((ListSinksResponse) this.instance).addAllSinks(iterable);
            return this;
        }

        public Builder addSinks(LogSink logSink) {
            copyOnWrite();
            ((ListSinksResponse) this.instance).addSinks(logSink);
            return this;
        }

        public Builder clearNextPageToken() {
            copyOnWrite();
            ((ListSinksResponse) this.instance).clearNextPageToken();
            return this;
        }

        public Builder clearSinks() {
            copyOnWrite();
            ((ListSinksResponse) this.instance).clearSinks();
            return this;
        }

        @Override // com.google.logging.v2.ListSinksResponseOrBuilder
        public String getNextPageToken() {
            return ((ListSinksResponse) this.instance).getNextPageToken();
        }

        @Override // com.google.logging.v2.ListSinksResponseOrBuilder
        public ByteString getNextPageTokenBytes() {
            return ((ListSinksResponse) this.instance).getNextPageTokenBytes();
        }

        @Override // com.google.logging.v2.ListSinksResponseOrBuilder
        public LogSink getSinks(int i7) {
            return ((ListSinksResponse) this.instance).getSinks(i7);
        }

        @Override // com.google.logging.v2.ListSinksResponseOrBuilder
        public int getSinksCount() {
            return ((ListSinksResponse) this.instance).getSinksCount();
        }

        @Override // com.google.logging.v2.ListSinksResponseOrBuilder
        public List<LogSink> getSinksList() {
            return Collections.unmodifiableList(((ListSinksResponse) this.instance).getSinksList());
        }

        public Builder removeSinks(int i7) {
            copyOnWrite();
            ((ListSinksResponse) this.instance).removeSinks(i7);
            return this;
        }

        public Builder setNextPageToken(String str) {
            copyOnWrite();
            ((ListSinksResponse) this.instance).setNextPageToken(str);
            return this;
        }

        public Builder setNextPageTokenBytes(ByteString byteString) {
            copyOnWrite();
            ((ListSinksResponse) this.instance).setNextPageTokenBytes(byteString);
            return this;
        }

        public Builder setSinks(int i7, LogSink logSink) {
            copyOnWrite();
            ((ListSinksResponse) this.instance).setSinks(i7, logSink);
            return this;
        }

        private Builder() {
            super(ListSinksResponse.DEFAULT_INSTANCE);
        }

        public Builder addSinks(int i7, LogSink logSink) {
            copyOnWrite();
            ((ListSinksResponse) this.instance).addSinks(i7, logSink);
            return this;
        }

        public Builder setSinks(int i7, LogSink.Builder builder) {
            copyOnWrite();
            ((ListSinksResponse) this.instance).setSinks(i7, builder);
            return this;
        }

        public Builder addSinks(LogSink.Builder builder) {
            copyOnWrite();
            ((ListSinksResponse) this.instance).addSinks(builder);
            return this;
        }

        public Builder addSinks(int i7, LogSink.Builder builder) {
            copyOnWrite();
            ((ListSinksResponse) this.instance).addSinks(i7, builder);
            return this;
        }
    }

    static {
        ListSinksResponse listSinksResponse = new ListSinksResponse();
        DEFAULT_INSTANCE = listSinksResponse;
        listSinksResponse.makeImmutable();
    }

    private ListSinksResponse() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllSinks(Iterable<? extends LogSink> iterable) {
        ensureSinksIsMutable();
        AbstractMessageLite.addAll(iterable, this.sinks_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addSinks(LogSink logSink) {
        logSink.getClass();
        ensureSinksIsMutable();
        this.sinks_.add(logSink);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNextPageToken() {
        this.nextPageToken_ = getDefaultInstance().getNextPageToken();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSinks() {
        this.sinks_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureSinksIsMutable() {
        if (this.sinks_.isModifiable()) {
            return;
        }
        this.sinks_ = GeneratedMessageLite.mutableCopy(this.sinks_);
    }

    public static ListSinksResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static ListSinksResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ListSinksResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ListSinksResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (ListSinksResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Parser<ListSinksResponse> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeSinks(int i7) {
        ensureSinksIsMutable();
        this.sinks_.remove(i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNextPageToken(String str) {
        str.getClass();
        this.nextPageToken_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNextPageTokenBytes(ByteString byteString) {
        byteString.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.nextPageToken_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSinks(int i7, LogSink logSink) {
        logSink.getClass();
        ensureSinksIsMutable();
        this.sinks_.set(i7, logSink);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        AnonymousClass1 anonymousClass1 = null;
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new ListSinksResponse();
            case 2:
                return DEFAULT_INSTANCE;
            case 3:
                this.sinks_.makeImmutable();
                return null;
            case 4:
                return new Builder(anonymousClass1);
            case 5:
                GeneratedMessageLite.Visitor visitor = (GeneratedMessageLite.Visitor) obj;
                ListSinksResponse listSinksResponse = (ListSinksResponse) obj2;
                this.sinks_ = visitor.visitList(this.sinks_, listSinksResponse.sinks_);
                this.nextPageToken_ = visitor.visitString(!this.nextPageToken_.isEmpty(), this.nextPageToken_, true ^ listSinksResponse.nextPageToken_.isEmpty(), listSinksResponse.nextPageToken_);
                if (visitor == GeneratedMessageLite.MergeFromVisitor.INSTANCE) {
                    this.bitField0_ |= listSinksResponse.bitField0_;
                }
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
                                if (!this.sinks_.isModifiable()) {
                                    this.sinks_ = GeneratedMessageLite.mutableCopy(this.sinks_);
                                }
                                this.sinks_.add((LogSink) codedInputStream.readMessage(LogSink.parser(), extensionRegistryLite));
                            } else if (tag == 18) {
                                this.nextPageToken_ = codedInputStream.readStringRequireUtf8();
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
                    synchronized (ListSinksResponse.class) {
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

    @Override // com.google.logging.v2.ListSinksResponseOrBuilder
    public String getNextPageToken() {
        return this.nextPageToken_;
    }

    @Override // com.google.logging.v2.ListSinksResponseOrBuilder
    public ByteString getNextPageTokenBytes() {
        return ByteString.copyFromUtf8(this.nextPageToken_);
    }

    @Override // com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i7 = this.memoizedSerializedSize;
        if (i7 != -1) {
            return i7;
        }
        int iComputeStringSize = 0;
        for (int i8 = 0; i8 < this.sinks_.size(); i8++) {
            iComputeStringSize += CodedOutputStream.computeMessageSize(1, this.sinks_.get(i8));
        }
        if (!this.nextPageToken_.isEmpty()) {
            iComputeStringSize += CodedOutputStream.computeStringSize(2, getNextPageToken());
        }
        this.memoizedSerializedSize = iComputeStringSize;
        return iComputeStringSize;
    }

    @Override // com.google.logging.v2.ListSinksResponseOrBuilder
    public LogSink getSinks(int i7) {
        return this.sinks_.get(i7);
    }

    @Override // com.google.logging.v2.ListSinksResponseOrBuilder
    public int getSinksCount() {
        return this.sinks_.size();
    }

    @Override // com.google.logging.v2.ListSinksResponseOrBuilder
    public List<LogSink> getSinksList() {
        return this.sinks_;
    }

    public LogSinkOrBuilder getSinksOrBuilder(int i7) {
        return this.sinks_.get(i7);
    }

    public List<? extends LogSinkOrBuilder> getSinksOrBuilderList() {
        return this.sinks_;
    }

    @Override // com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        for (int i7 = 0; i7 < this.sinks_.size(); i7++) {
            codedOutputStream.writeMessage(1, this.sinks_.get(i7));
        }
        if (this.nextPageToken_.isEmpty()) {
            return;
        }
        codedOutputStream.writeString(2, getNextPageToken());
    }

    public static Builder newBuilder(ListSinksResponse listSinksResponse) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(listSinksResponse);
    }

    public static ListSinksResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ListSinksResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ListSinksResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ListSinksResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static ListSinksResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (ListSinksResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addSinks(int i7, LogSink logSink) {
        logSink.getClass();
        ensureSinksIsMutable();
        this.sinks_.add(i7, logSink);
    }

    public static ListSinksResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ListSinksResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSinks(int i7, LogSink.Builder builder) {
        ensureSinksIsMutable();
        this.sinks_.set(i7, builder.build());
    }

    public static ListSinksResponse parseFrom(InputStream inputStream) throws IOException {
        return (ListSinksResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ListSinksResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ListSinksResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addSinks(LogSink.Builder builder) {
        ensureSinksIsMutable();
        this.sinks_.add(builder.build());
    }

    public static ListSinksResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (ListSinksResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static ListSinksResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ListSinksResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addSinks(int i7, LogSink.Builder builder) {
        ensureSinksIsMutable();
        this.sinks_.add(i7, builder.build());
    }
}
