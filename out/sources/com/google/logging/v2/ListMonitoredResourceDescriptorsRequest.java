package com.google.logging.v2;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public final class ListMonitoredResourceDescriptorsRequest extends GeneratedMessageLite<ListMonitoredResourceDescriptorsRequest, Builder> implements ListMonitoredResourceDescriptorsRequestOrBuilder {
    private static final ListMonitoredResourceDescriptorsRequest DEFAULT_INSTANCE;
    public static final int PAGE_SIZE_FIELD_NUMBER = 1;
    public static final int PAGE_TOKEN_FIELD_NUMBER = 2;
    private static volatile Parser<ListMonitoredResourceDescriptorsRequest> PARSER;
    private int pageSize_;
    private String pageToken_ = "";

    /* JADX INFO: renamed from: com.google.logging.v2.ListMonitoredResourceDescriptorsRequest$1, reason: invalid class name */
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

    public static final class Builder extends GeneratedMessageLite.Builder<ListMonitoredResourceDescriptorsRequest, Builder> implements ListMonitoredResourceDescriptorsRequestOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        public Builder clearPageSize() {
            copyOnWrite();
            ((ListMonitoredResourceDescriptorsRequest) this.instance).clearPageSize();
            return this;
        }

        public Builder clearPageToken() {
            copyOnWrite();
            ((ListMonitoredResourceDescriptorsRequest) this.instance).clearPageToken();
            return this;
        }

        @Override // com.google.logging.v2.ListMonitoredResourceDescriptorsRequestOrBuilder
        public int getPageSize() {
            return ((ListMonitoredResourceDescriptorsRequest) this.instance).getPageSize();
        }

        @Override // com.google.logging.v2.ListMonitoredResourceDescriptorsRequestOrBuilder
        public String getPageToken() {
            return ((ListMonitoredResourceDescriptorsRequest) this.instance).getPageToken();
        }

        @Override // com.google.logging.v2.ListMonitoredResourceDescriptorsRequestOrBuilder
        public ByteString getPageTokenBytes() {
            return ((ListMonitoredResourceDescriptorsRequest) this.instance).getPageTokenBytes();
        }

        public Builder setPageSize(int i7) {
            copyOnWrite();
            ((ListMonitoredResourceDescriptorsRequest) this.instance).setPageSize(i7);
            return this;
        }

        public Builder setPageToken(String str) {
            copyOnWrite();
            ((ListMonitoredResourceDescriptorsRequest) this.instance).setPageToken(str);
            return this;
        }

        public Builder setPageTokenBytes(ByteString byteString) {
            copyOnWrite();
            ((ListMonitoredResourceDescriptorsRequest) this.instance).setPageTokenBytes(byteString);
            return this;
        }

        private Builder() {
            super(ListMonitoredResourceDescriptorsRequest.DEFAULT_INSTANCE);
        }
    }

    static {
        ListMonitoredResourceDescriptorsRequest listMonitoredResourceDescriptorsRequest = new ListMonitoredResourceDescriptorsRequest();
        DEFAULT_INSTANCE = listMonitoredResourceDescriptorsRequest;
        listMonitoredResourceDescriptorsRequest.makeImmutable();
    }

    private ListMonitoredResourceDescriptorsRequest() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPageSize() {
        this.pageSize_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPageToken() {
        this.pageToken_ = getDefaultInstance().getPageToken();
    }

    public static ListMonitoredResourceDescriptorsRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static ListMonitoredResourceDescriptorsRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ListMonitoredResourceDescriptorsRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ListMonitoredResourceDescriptorsRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (ListMonitoredResourceDescriptorsRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Parser<ListMonitoredResourceDescriptorsRequest> parser() {
        return DEFAULT_INSTANCE.getParserForType();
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

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        AnonymousClass1 anonymousClass1 = null;
        boolean z6 = false;
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new ListMonitoredResourceDescriptorsRequest();
            case 2:
                return DEFAULT_INSTANCE;
            case 3:
                return null;
            case 4:
                return new Builder(anonymousClass1);
            case 5:
                GeneratedMessageLite.Visitor visitor = (GeneratedMessageLite.Visitor) obj;
                ListMonitoredResourceDescriptorsRequest listMonitoredResourceDescriptorsRequest = (ListMonitoredResourceDescriptorsRequest) obj2;
                int i7 = this.pageSize_;
                boolean z7 = i7 != 0;
                int i8 = listMonitoredResourceDescriptorsRequest.pageSize_;
                this.pageSize_ = visitor.visitInt(z7, i7, i8 != 0, i8);
                this.pageToken_ = visitor.visitString(!this.pageToken_.isEmpty(), this.pageToken_, !listMonitoredResourceDescriptorsRequest.pageToken_.isEmpty(), listMonitoredResourceDescriptorsRequest.pageToken_);
                GeneratedMessageLite.MergeFromVisitor mergeFromVisitor = GeneratedMessageLite.MergeFromVisitor.INSTANCE;
                return this;
            case 6:
                CodedInputStream codedInputStream = (CodedInputStream) obj;
                while (!z6) {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag != 0) {
                            if (tag == 8) {
                                this.pageSize_ = codedInputStream.readInt32();
                            } else if (tag == 18) {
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
                    synchronized (ListMonitoredResourceDescriptorsRequest.class) {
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

    @Override // com.google.logging.v2.ListMonitoredResourceDescriptorsRequestOrBuilder
    public int getPageSize() {
        return this.pageSize_;
    }

    @Override // com.google.logging.v2.ListMonitoredResourceDescriptorsRequestOrBuilder
    public String getPageToken() {
        return this.pageToken_;
    }

    @Override // com.google.logging.v2.ListMonitoredResourceDescriptorsRequestOrBuilder
    public ByteString getPageTokenBytes() {
        return ByteString.copyFromUtf8(this.pageToken_);
    }

    @Override // com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i7 = this.memoizedSerializedSize;
        if (i7 != -1) {
            return i7;
        }
        int i8 = this.pageSize_;
        int iComputeInt32Size = i8 != 0 ? CodedOutputStream.computeInt32Size(1, i8) : 0;
        if (!this.pageToken_.isEmpty()) {
            iComputeInt32Size += CodedOutputStream.computeStringSize(2, getPageToken());
        }
        this.memoizedSerializedSize = iComputeInt32Size;
        return iComputeInt32Size;
    }

    @Override // com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        int i7 = this.pageSize_;
        if (i7 != 0) {
            codedOutputStream.writeInt32(1, i7);
        }
        if (this.pageToken_.isEmpty()) {
            return;
        }
        codedOutputStream.writeString(2, getPageToken());
    }

    public static Builder newBuilder(ListMonitoredResourceDescriptorsRequest listMonitoredResourceDescriptorsRequest) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(listMonitoredResourceDescriptorsRequest);
    }

    public static ListMonitoredResourceDescriptorsRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ListMonitoredResourceDescriptorsRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ListMonitoredResourceDescriptorsRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ListMonitoredResourceDescriptorsRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static ListMonitoredResourceDescriptorsRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (ListMonitoredResourceDescriptorsRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static ListMonitoredResourceDescriptorsRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ListMonitoredResourceDescriptorsRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static ListMonitoredResourceDescriptorsRequest parseFrom(InputStream inputStream) throws IOException {
        return (ListMonitoredResourceDescriptorsRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ListMonitoredResourceDescriptorsRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ListMonitoredResourceDescriptorsRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ListMonitoredResourceDescriptorsRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (ListMonitoredResourceDescriptorsRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static ListMonitoredResourceDescriptorsRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ListMonitoredResourceDescriptorsRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
