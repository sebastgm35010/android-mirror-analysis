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
public final class ListLogEntriesResponse extends GeneratedMessageLite<ListLogEntriesResponse, Builder> implements ListLogEntriesResponseOrBuilder {
    private static final ListLogEntriesResponse DEFAULT_INSTANCE;
    public static final int ENTRIES_FIELD_NUMBER = 1;
    public static final int NEXT_PAGE_TOKEN_FIELD_NUMBER = 2;
    private static volatile Parser<ListLogEntriesResponse> PARSER;
    private int bitField0_;
    private Internal.ProtobufList<LogEntry> entries_ = GeneratedMessageLite.emptyProtobufList();
    private String nextPageToken_ = "";

    /* JADX INFO: renamed from: com.google.logging.v2.ListLogEntriesResponse$1, reason: invalid class name */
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

    public static final class Builder extends GeneratedMessageLite.Builder<ListLogEntriesResponse, Builder> implements ListLogEntriesResponseOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        public Builder addAllEntries(Iterable<? extends LogEntry> iterable) {
            copyOnWrite();
            ((ListLogEntriesResponse) this.instance).addAllEntries(iterable);
            return this;
        }

        public Builder addEntries(LogEntry logEntry) {
            copyOnWrite();
            ((ListLogEntriesResponse) this.instance).addEntries(logEntry);
            return this;
        }

        public Builder clearEntries() {
            copyOnWrite();
            ((ListLogEntriesResponse) this.instance).clearEntries();
            return this;
        }

        public Builder clearNextPageToken() {
            copyOnWrite();
            ((ListLogEntriesResponse) this.instance).clearNextPageToken();
            return this;
        }

        @Override // com.google.logging.v2.ListLogEntriesResponseOrBuilder
        public LogEntry getEntries(int i7) {
            return ((ListLogEntriesResponse) this.instance).getEntries(i7);
        }

        @Override // com.google.logging.v2.ListLogEntriesResponseOrBuilder
        public int getEntriesCount() {
            return ((ListLogEntriesResponse) this.instance).getEntriesCount();
        }

        @Override // com.google.logging.v2.ListLogEntriesResponseOrBuilder
        public List<LogEntry> getEntriesList() {
            return Collections.unmodifiableList(((ListLogEntriesResponse) this.instance).getEntriesList());
        }

        @Override // com.google.logging.v2.ListLogEntriesResponseOrBuilder
        public String getNextPageToken() {
            return ((ListLogEntriesResponse) this.instance).getNextPageToken();
        }

        @Override // com.google.logging.v2.ListLogEntriesResponseOrBuilder
        public ByteString getNextPageTokenBytes() {
            return ((ListLogEntriesResponse) this.instance).getNextPageTokenBytes();
        }

        public Builder removeEntries(int i7) {
            copyOnWrite();
            ((ListLogEntriesResponse) this.instance).removeEntries(i7);
            return this;
        }

        public Builder setEntries(int i7, LogEntry logEntry) {
            copyOnWrite();
            ((ListLogEntriesResponse) this.instance).setEntries(i7, logEntry);
            return this;
        }

        public Builder setNextPageToken(String str) {
            copyOnWrite();
            ((ListLogEntriesResponse) this.instance).setNextPageToken(str);
            return this;
        }

        public Builder setNextPageTokenBytes(ByteString byteString) {
            copyOnWrite();
            ((ListLogEntriesResponse) this.instance).setNextPageTokenBytes(byteString);
            return this;
        }

        private Builder() {
            super(ListLogEntriesResponse.DEFAULT_INSTANCE);
        }

        public Builder addEntries(int i7, LogEntry logEntry) {
            copyOnWrite();
            ((ListLogEntriesResponse) this.instance).addEntries(i7, logEntry);
            return this;
        }

        public Builder setEntries(int i7, LogEntry.Builder builder) {
            copyOnWrite();
            ((ListLogEntriesResponse) this.instance).setEntries(i7, builder);
            return this;
        }

        public Builder addEntries(LogEntry.Builder builder) {
            copyOnWrite();
            ((ListLogEntriesResponse) this.instance).addEntries(builder);
            return this;
        }

        public Builder addEntries(int i7, LogEntry.Builder builder) {
            copyOnWrite();
            ((ListLogEntriesResponse) this.instance).addEntries(i7, builder);
            return this;
        }
    }

    static {
        ListLogEntriesResponse listLogEntriesResponse = new ListLogEntriesResponse();
        DEFAULT_INSTANCE = listLogEntriesResponse;
        listLogEntriesResponse.makeImmutable();
    }

    private ListLogEntriesResponse() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllEntries(Iterable<? extends LogEntry> iterable) {
        ensureEntriesIsMutable();
        AbstractMessageLite.addAll(iterable, this.entries_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addEntries(LogEntry logEntry) {
        logEntry.getClass();
        ensureEntriesIsMutable();
        this.entries_.add(logEntry);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEntries() {
        this.entries_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNextPageToken() {
        this.nextPageToken_ = getDefaultInstance().getNextPageToken();
    }

    private void ensureEntriesIsMutable() {
        if (this.entries_.isModifiable()) {
            return;
        }
        this.entries_ = GeneratedMessageLite.mutableCopy(this.entries_);
    }

    public static ListLogEntriesResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static ListLogEntriesResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ListLogEntriesResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ListLogEntriesResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (ListLogEntriesResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Parser<ListLogEntriesResponse> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeEntries(int i7) {
        ensureEntriesIsMutable();
        this.entries_.remove(i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEntries(int i7, LogEntry logEntry) {
        logEntry.getClass();
        ensureEntriesIsMutable();
        this.entries_.set(i7, logEntry);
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

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        AnonymousClass1 anonymousClass1 = null;
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new ListLogEntriesResponse();
            case 2:
                return DEFAULT_INSTANCE;
            case 3:
                this.entries_.makeImmutable();
                return null;
            case 4:
                return new Builder(anonymousClass1);
            case 5:
                GeneratedMessageLite.Visitor visitor = (GeneratedMessageLite.Visitor) obj;
                ListLogEntriesResponse listLogEntriesResponse = (ListLogEntriesResponse) obj2;
                this.entries_ = visitor.visitList(this.entries_, listLogEntriesResponse.entries_);
                this.nextPageToken_ = visitor.visitString(!this.nextPageToken_.isEmpty(), this.nextPageToken_, true ^ listLogEntriesResponse.nextPageToken_.isEmpty(), listLogEntriesResponse.nextPageToken_);
                if (visitor == GeneratedMessageLite.MergeFromVisitor.INSTANCE) {
                    this.bitField0_ |= listLogEntriesResponse.bitField0_;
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
                                if (!this.entries_.isModifiable()) {
                                    this.entries_ = GeneratedMessageLite.mutableCopy(this.entries_);
                                }
                                this.entries_.add((LogEntry) codedInputStream.readMessage(LogEntry.parser(), extensionRegistryLite));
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
                    synchronized (ListLogEntriesResponse.class) {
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

    @Override // com.google.logging.v2.ListLogEntriesResponseOrBuilder
    public LogEntry getEntries(int i7) {
        return this.entries_.get(i7);
    }

    @Override // com.google.logging.v2.ListLogEntriesResponseOrBuilder
    public int getEntriesCount() {
        return this.entries_.size();
    }

    @Override // com.google.logging.v2.ListLogEntriesResponseOrBuilder
    public List<LogEntry> getEntriesList() {
        return this.entries_;
    }

    public LogEntryOrBuilder getEntriesOrBuilder(int i7) {
        return this.entries_.get(i7);
    }

    public List<? extends LogEntryOrBuilder> getEntriesOrBuilderList() {
        return this.entries_;
    }

    @Override // com.google.logging.v2.ListLogEntriesResponseOrBuilder
    public String getNextPageToken() {
        return this.nextPageToken_;
    }

    @Override // com.google.logging.v2.ListLogEntriesResponseOrBuilder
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
        for (int i8 = 0; i8 < this.entries_.size(); i8++) {
            iComputeStringSize += CodedOutputStream.computeMessageSize(1, this.entries_.get(i8));
        }
        if (!this.nextPageToken_.isEmpty()) {
            iComputeStringSize += CodedOutputStream.computeStringSize(2, getNextPageToken());
        }
        this.memoizedSerializedSize = iComputeStringSize;
        return iComputeStringSize;
    }

    @Override // com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        for (int i7 = 0; i7 < this.entries_.size(); i7++) {
            codedOutputStream.writeMessage(1, this.entries_.get(i7));
        }
        if (this.nextPageToken_.isEmpty()) {
            return;
        }
        codedOutputStream.writeString(2, getNextPageToken());
    }

    public static Builder newBuilder(ListLogEntriesResponse listLogEntriesResponse) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(listLogEntriesResponse);
    }

    public static ListLogEntriesResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ListLogEntriesResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ListLogEntriesResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ListLogEntriesResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static ListLogEntriesResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (ListLogEntriesResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addEntries(int i7, LogEntry logEntry) {
        logEntry.getClass();
        ensureEntriesIsMutable();
        this.entries_.add(i7, logEntry);
    }

    public static ListLogEntriesResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ListLogEntriesResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEntries(int i7, LogEntry.Builder builder) {
        ensureEntriesIsMutable();
        this.entries_.set(i7, builder.build());
    }

    public static ListLogEntriesResponse parseFrom(InputStream inputStream) throws IOException {
        return (ListLogEntriesResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ListLogEntriesResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ListLogEntriesResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addEntries(LogEntry.Builder builder) {
        ensureEntriesIsMutable();
        this.entries_.add(builder.build());
    }

    public static ListLogEntriesResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (ListLogEntriesResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static ListLogEntriesResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ListLogEntriesResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addEntries(int i7, LogEntry.Builder builder) {
        ensureEntriesIsMutable();
        this.entries_.add(i7, builder.build());
    }
}
