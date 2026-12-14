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
public final class ListLogEntriesRequest extends GeneratedMessageLite<ListLogEntriesRequest, Builder> implements ListLogEntriesRequestOrBuilder {
    private static final ListLogEntriesRequest DEFAULT_INSTANCE;
    public static final int FILTER_FIELD_NUMBER = 2;
    public static final int ORDER_BY_FIELD_NUMBER = 3;
    public static final int PAGE_SIZE_FIELD_NUMBER = 4;
    public static final int PAGE_TOKEN_FIELD_NUMBER = 5;
    private static volatile Parser<ListLogEntriesRequest> PARSER = null;
    public static final int PROJECT_IDS_FIELD_NUMBER = 1;
    private int bitField0_;
    private int pageSize_;
    private Internal.ProtobufList<String> projectIds_ = GeneratedMessageLite.emptyProtobufList();
    private String filter_ = "";
    private String orderBy_ = "";
    private String pageToken_ = "";

    /* JADX INFO: renamed from: com.google.logging.v2.ListLogEntriesRequest$1, reason: invalid class name */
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

    public static final class Builder extends GeneratedMessageLite.Builder<ListLogEntriesRequest, Builder> implements ListLogEntriesRequestOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        public Builder addAllProjectIds(Iterable<String> iterable) {
            copyOnWrite();
            ((ListLogEntriesRequest) this.instance).addAllProjectIds(iterable);
            return this;
        }

        public Builder addProjectIds(String str) {
            copyOnWrite();
            ((ListLogEntriesRequest) this.instance).addProjectIds(str);
            return this;
        }

        public Builder addProjectIdsBytes(ByteString byteString) {
            copyOnWrite();
            ((ListLogEntriesRequest) this.instance).addProjectIdsBytes(byteString);
            return this;
        }

        public Builder clearFilter() {
            copyOnWrite();
            ((ListLogEntriesRequest) this.instance).clearFilter();
            return this;
        }

        public Builder clearOrderBy() {
            copyOnWrite();
            ((ListLogEntriesRequest) this.instance).clearOrderBy();
            return this;
        }

        public Builder clearPageSize() {
            copyOnWrite();
            ((ListLogEntriesRequest) this.instance).clearPageSize();
            return this;
        }

        public Builder clearPageToken() {
            copyOnWrite();
            ((ListLogEntriesRequest) this.instance).clearPageToken();
            return this;
        }

        public Builder clearProjectIds() {
            copyOnWrite();
            ((ListLogEntriesRequest) this.instance).clearProjectIds();
            return this;
        }

        @Override // com.google.logging.v2.ListLogEntriesRequestOrBuilder
        public String getFilter() {
            return ((ListLogEntriesRequest) this.instance).getFilter();
        }

        @Override // com.google.logging.v2.ListLogEntriesRequestOrBuilder
        public ByteString getFilterBytes() {
            return ((ListLogEntriesRequest) this.instance).getFilterBytes();
        }

        @Override // com.google.logging.v2.ListLogEntriesRequestOrBuilder
        public String getOrderBy() {
            return ((ListLogEntriesRequest) this.instance).getOrderBy();
        }

        @Override // com.google.logging.v2.ListLogEntriesRequestOrBuilder
        public ByteString getOrderByBytes() {
            return ((ListLogEntriesRequest) this.instance).getOrderByBytes();
        }

        @Override // com.google.logging.v2.ListLogEntriesRequestOrBuilder
        public int getPageSize() {
            return ((ListLogEntriesRequest) this.instance).getPageSize();
        }

        @Override // com.google.logging.v2.ListLogEntriesRequestOrBuilder
        public String getPageToken() {
            return ((ListLogEntriesRequest) this.instance).getPageToken();
        }

        @Override // com.google.logging.v2.ListLogEntriesRequestOrBuilder
        public ByteString getPageTokenBytes() {
            return ((ListLogEntriesRequest) this.instance).getPageTokenBytes();
        }

        @Override // com.google.logging.v2.ListLogEntriesRequestOrBuilder
        public String getProjectIds(int i7) {
            return ((ListLogEntriesRequest) this.instance).getProjectIds(i7);
        }

        @Override // com.google.logging.v2.ListLogEntriesRequestOrBuilder
        public ByteString getProjectIdsBytes(int i7) {
            return ((ListLogEntriesRequest) this.instance).getProjectIdsBytes(i7);
        }

        @Override // com.google.logging.v2.ListLogEntriesRequestOrBuilder
        public int getProjectIdsCount() {
            return ((ListLogEntriesRequest) this.instance).getProjectIdsCount();
        }

        @Override // com.google.logging.v2.ListLogEntriesRequestOrBuilder
        public List<String> getProjectIdsList() {
            return Collections.unmodifiableList(((ListLogEntriesRequest) this.instance).getProjectIdsList());
        }

        public Builder setFilter(String str) {
            copyOnWrite();
            ((ListLogEntriesRequest) this.instance).setFilter(str);
            return this;
        }

        public Builder setFilterBytes(ByteString byteString) {
            copyOnWrite();
            ((ListLogEntriesRequest) this.instance).setFilterBytes(byteString);
            return this;
        }

        public Builder setOrderBy(String str) {
            copyOnWrite();
            ((ListLogEntriesRequest) this.instance).setOrderBy(str);
            return this;
        }

        public Builder setOrderByBytes(ByteString byteString) {
            copyOnWrite();
            ((ListLogEntriesRequest) this.instance).setOrderByBytes(byteString);
            return this;
        }

        public Builder setPageSize(int i7) {
            copyOnWrite();
            ((ListLogEntriesRequest) this.instance).setPageSize(i7);
            return this;
        }

        public Builder setPageToken(String str) {
            copyOnWrite();
            ((ListLogEntriesRequest) this.instance).setPageToken(str);
            return this;
        }

        public Builder setPageTokenBytes(ByteString byteString) {
            copyOnWrite();
            ((ListLogEntriesRequest) this.instance).setPageTokenBytes(byteString);
            return this;
        }

        public Builder setProjectIds(int i7, String str) {
            copyOnWrite();
            ((ListLogEntriesRequest) this.instance).setProjectIds(i7, str);
            return this;
        }

        private Builder() {
            super(ListLogEntriesRequest.DEFAULT_INSTANCE);
        }
    }

    static {
        ListLogEntriesRequest listLogEntriesRequest = new ListLogEntriesRequest();
        DEFAULT_INSTANCE = listLogEntriesRequest;
        listLogEntriesRequest.makeImmutable();
    }

    private ListLogEntriesRequest() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllProjectIds(Iterable<String> iterable) {
        ensureProjectIdsIsMutable();
        AbstractMessageLite.addAll(iterable, this.projectIds_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addProjectIds(String str) {
        str.getClass();
        ensureProjectIdsIsMutable();
        this.projectIds_.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addProjectIdsBytes(ByteString byteString) {
        byteString.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        ensureProjectIdsIsMutable();
        this.projectIds_.add(byteString.toStringUtf8());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFilter() {
        this.filter_ = getDefaultInstance().getFilter();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOrderBy() {
        this.orderBy_ = getDefaultInstance().getOrderBy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPageSize() {
        this.pageSize_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPageToken() {
        this.pageToken_ = getDefaultInstance().getPageToken();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearProjectIds() {
        this.projectIds_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureProjectIdsIsMutable() {
        if (this.projectIds_.isModifiable()) {
            return;
        }
        this.projectIds_ = GeneratedMessageLite.mutableCopy(this.projectIds_);
    }

    public static ListLogEntriesRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static ListLogEntriesRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ListLogEntriesRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ListLogEntriesRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (ListLogEntriesRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Parser<ListLogEntriesRequest> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFilter(String str) {
        str.getClass();
        this.filter_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFilterBytes(ByteString byteString) {
        byteString.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.filter_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOrderBy(String str) {
        str.getClass();
        this.orderBy_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOrderByBytes(ByteString byteString) {
        byteString.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.orderBy_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPageSize(int i7) {
        this.pageSize_ = i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPageToken(String str) {
        str.getClass();
        this.pageToken_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPageTokenBytes(ByteString byteString) {
        byteString.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.pageToken_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProjectIds(int i7, String str) {
        str.getClass();
        ensureProjectIdsIsMutable();
        this.projectIds_.set(i7, str);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        AnonymousClass1 anonymousClass1 = null;
        boolean z6 = false;
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new ListLogEntriesRequest();
            case 2:
                return DEFAULT_INSTANCE;
            case 3:
                this.projectIds_.makeImmutable();
                return null;
            case 4:
                return new Builder(anonymousClass1);
            case 5:
                GeneratedMessageLite.Visitor visitor = (GeneratedMessageLite.Visitor) obj;
                ListLogEntriesRequest listLogEntriesRequest = (ListLogEntriesRequest) obj2;
                this.projectIds_ = visitor.visitList(this.projectIds_, listLogEntriesRequest.projectIds_);
                this.filter_ = visitor.visitString(!this.filter_.isEmpty(), this.filter_, !listLogEntriesRequest.filter_.isEmpty(), listLogEntriesRequest.filter_);
                this.orderBy_ = visitor.visitString(!this.orderBy_.isEmpty(), this.orderBy_, !listLogEntriesRequest.orderBy_.isEmpty(), listLogEntriesRequest.orderBy_);
                int i7 = this.pageSize_;
                boolean z7 = i7 != 0;
                int i8 = listLogEntriesRequest.pageSize_;
                this.pageSize_ = visitor.visitInt(z7, i7, i8 != 0, i8);
                this.pageToken_ = visitor.visitString(!this.pageToken_.isEmpty(), this.pageToken_, !listLogEntriesRequest.pageToken_.isEmpty(), listLogEntriesRequest.pageToken_);
                if (visitor == GeneratedMessageLite.MergeFromVisitor.INSTANCE) {
                    this.bitField0_ |= listLogEntriesRequest.bitField0_;
                }
                return this;
            case 6:
                CodedInputStream codedInputStream = (CodedInputStream) obj;
                while (!z6) {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag != 0) {
                            if (tag == 10) {
                                String stringRequireUtf8 = codedInputStream.readStringRequireUtf8();
                                if (!this.projectIds_.isModifiable()) {
                                    this.projectIds_ = GeneratedMessageLite.mutableCopy(this.projectIds_);
                                }
                                this.projectIds_.add(stringRequireUtf8);
                            } else if (tag == 18) {
                                this.filter_ = codedInputStream.readStringRequireUtf8();
                            } else if (tag == 26) {
                                this.orderBy_ = codedInputStream.readStringRequireUtf8();
                            } else if (tag == 32) {
                                this.pageSize_ = codedInputStream.readInt32();
                            } else if (tag == 42) {
                                this.pageToken_ = codedInputStream.readStringRequireUtf8();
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
                    synchronized (ListLogEntriesRequest.class) {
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

    @Override // com.google.logging.v2.ListLogEntriesRequestOrBuilder
    public String getFilter() {
        return this.filter_;
    }

    @Override // com.google.logging.v2.ListLogEntriesRequestOrBuilder
    public ByteString getFilterBytes() {
        return ByteString.copyFromUtf8(this.filter_);
    }

    @Override // com.google.logging.v2.ListLogEntriesRequestOrBuilder
    public String getOrderBy() {
        return this.orderBy_;
    }

    @Override // com.google.logging.v2.ListLogEntriesRequestOrBuilder
    public ByteString getOrderByBytes() {
        return ByteString.copyFromUtf8(this.orderBy_);
    }

    @Override // com.google.logging.v2.ListLogEntriesRequestOrBuilder
    public int getPageSize() {
        return this.pageSize_;
    }

    @Override // com.google.logging.v2.ListLogEntriesRequestOrBuilder
    public String getPageToken() {
        return this.pageToken_;
    }

    @Override // com.google.logging.v2.ListLogEntriesRequestOrBuilder
    public ByteString getPageTokenBytes() {
        return ByteString.copyFromUtf8(this.pageToken_);
    }

    @Override // com.google.logging.v2.ListLogEntriesRequestOrBuilder
    public String getProjectIds(int i7) {
        return this.projectIds_.get(i7);
    }

    @Override // com.google.logging.v2.ListLogEntriesRequestOrBuilder
    public ByteString getProjectIdsBytes(int i7) {
        return ByteString.copyFromUtf8(this.projectIds_.get(i7));
    }

    @Override // com.google.logging.v2.ListLogEntriesRequestOrBuilder
    public int getProjectIdsCount() {
        return this.projectIds_.size();
    }

    @Override // com.google.logging.v2.ListLogEntriesRequestOrBuilder
    public List<String> getProjectIdsList() {
        return this.projectIds_;
    }

    @Override // com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i7 = this.memoizedSerializedSize;
        if (i7 != -1) {
            return i7;
        }
        int iComputeStringSizeNoTag = 0;
        for (int i8 = 0; i8 < this.projectIds_.size(); i8++) {
            iComputeStringSizeNoTag += CodedOutputStream.computeStringSizeNoTag(this.projectIds_.get(i8));
        }
        int size = iComputeStringSizeNoTag + getProjectIdsList().size();
        if (!this.filter_.isEmpty()) {
            size += CodedOutputStream.computeStringSize(2, getFilter());
        }
        if (!this.orderBy_.isEmpty()) {
            size += CodedOutputStream.computeStringSize(3, getOrderBy());
        }
        int i9 = this.pageSize_;
        if (i9 != 0) {
            size += CodedOutputStream.computeInt32Size(4, i9);
        }
        if (!this.pageToken_.isEmpty()) {
            size += CodedOutputStream.computeStringSize(5, getPageToken());
        }
        this.memoizedSerializedSize = size;
        return size;
    }

    @Override // com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        for (int i7 = 0; i7 < this.projectIds_.size(); i7++) {
            codedOutputStream.writeString(1, this.projectIds_.get(i7));
        }
        if (!this.filter_.isEmpty()) {
            codedOutputStream.writeString(2, getFilter());
        }
        if (!this.orderBy_.isEmpty()) {
            codedOutputStream.writeString(3, getOrderBy());
        }
        int i8 = this.pageSize_;
        if (i8 != 0) {
            codedOutputStream.writeInt32(4, i8);
        }
        if (this.pageToken_.isEmpty()) {
            return;
        }
        codedOutputStream.writeString(5, getPageToken());
    }

    public static Builder newBuilder(ListLogEntriesRequest listLogEntriesRequest) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(listLogEntriesRequest);
    }

    public static ListLogEntriesRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ListLogEntriesRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ListLogEntriesRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ListLogEntriesRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static ListLogEntriesRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (ListLogEntriesRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static ListLogEntriesRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ListLogEntriesRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static ListLogEntriesRequest parseFrom(InputStream inputStream) throws IOException {
        return (ListLogEntriesRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ListLogEntriesRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ListLogEntriesRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ListLogEntriesRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (ListLogEntriesRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static ListLogEntriesRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ListLogEntriesRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
