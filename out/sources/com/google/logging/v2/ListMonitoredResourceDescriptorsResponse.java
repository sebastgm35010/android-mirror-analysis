package com.google.logging.v2;

import com.google.api.MonitoredResourceDescriptor;
import com.google.api.MonitoredResourceDescriptorOrBuilder;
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
public final class ListMonitoredResourceDescriptorsResponse extends GeneratedMessageLite<ListMonitoredResourceDescriptorsResponse, Builder> implements ListMonitoredResourceDescriptorsResponseOrBuilder {
    private static final ListMonitoredResourceDescriptorsResponse DEFAULT_INSTANCE;
    public static final int NEXT_PAGE_TOKEN_FIELD_NUMBER = 2;
    private static volatile Parser<ListMonitoredResourceDescriptorsResponse> PARSER = null;
    public static final int RESOURCE_DESCRIPTORS_FIELD_NUMBER = 1;
    private int bitField0_;
    private Internal.ProtobufList<MonitoredResourceDescriptor> resourceDescriptors_ = GeneratedMessageLite.emptyProtobufList();
    private String nextPageToken_ = "";

    /* JADX INFO: renamed from: com.google.logging.v2.ListMonitoredResourceDescriptorsResponse$1, reason: invalid class name */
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

    public static final class Builder extends GeneratedMessageLite.Builder<ListMonitoredResourceDescriptorsResponse, Builder> implements ListMonitoredResourceDescriptorsResponseOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        public Builder addAllResourceDescriptors(Iterable<? extends MonitoredResourceDescriptor> iterable) {
            copyOnWrite();
            ((ListMonitoredResourceDescriptorsResponse) this.instance).addAllResourceDescriptors(iterable);
            return this;
        }

        public Builder addResourceDescriptors(MonitoredResourceDescriptor monitoredResourceDescriptor) {
            copyOnWrite();
            ((ListMonitoredResourceDescriptorsResponse) this.instance).addResourceDescriptors(monitoredResourceDescriptor);
            return this;
        }

        public Builder clearNextPageToken() {
            copyOnWrite();
            ((ListMonitoredResourceDescriptorsResponse) this.instance).clearNextPageToken();
            return this;
        }

        public Builder clearResourceDescriptors() {
            copyOnWrite();
            ((ListMonitoredResourceDescriptorsResponse) this.instance).clearResourceDescriptors();
            return this;
        }

        @Override // com.google.logging.v2.ListMonitoredResourceDescriptorsResponseOrBuilder
        public String getNextPageToken() {
            return ((ListMonitoredResourceDescriptorsResponse) this.instance).getNextPageToken();
        }

        @Override // com.google.logging.v2.ListMonitoredResourceDescriptorsResponseOrBuilder
        public ByteString getNextPageTokenBytes() {
            return ((ListMonitoredResourceDescriptorsResponse) this.instance).getNextPageTokenBytes();
        }

        @Override // com.google.logging.v2.ListMonitoredResourceDescriptorsResponseOrBuilder
        public MonitoredResourceDescriptor getResourceDescriptors(int i7) {
            return ((ListMonitoredResourceDescriptorsResponse) this.instance).getResourceDescriptors(i7);
        }

        @Override // com.google.logging.v2.ListMonitoredResourceDescriptorsResponseOrBuilder
        public int getResourceDescriptorsCount() {
            return ((ListMonitoredResourceDescriptorsResponse) this.instance).getResourceDescriptorsCount();
        }

        @Override // com.google.logging.v2.ListMonitoredResourceDescriptorsResponseOrBuilder
        public List<MonitoredResourceDescriptor> getResourceDescriptorsList() {
            return Collections.unmodifiableList(((ListMonitoredResourceDescriptorsResponse) this.instance).getResourceDescriptorsList());
        }

        public Builder removeResourceDescriptors(int i7) {
            copyOnWrite();
            ((ListMonitoredResourceDescriptorsResponse) this.instance).removeResourceDescriptors(i7);
            return this;
        }

        public Builder setNextPageToken(String str) {
            copyOnWrite();
            ((ListMonitoredResourceDescriptorsResponse) this.instance).setNextPageToken(str);
            return this;
        }

        public Builder setNextPageTokenBytes(ByteString byteString) {
            copyOnWrite();
            ((ListMonitoredResourceDescriptorsResponse) this.instance).setNextPageTokenBytes(byteString);
            return this;
        }

        public Builder setResourceDescriptors(int i7, MonitoredResourceDescriptor monitoredResourceDescriptor) {
            copyOnWrite();
            ((ListMonitoredResourceDescriptorsResponse) this.instance).setResourceDescriptors(i7, monitoredResourceDescriptor);
            return this;
        }

        private Builder() {
            super(ListMonitoredResourceDescriptorsResponse.DEFAULT_INSTANCE);
        }

        public Builder addResourceDescriptors(int i7, MonitoredResourceDescriptor monitoredResourceDescriptor) {
            copyOnWrite();
            ((ListMonitoredResourceDescriptorsResponse) this.instance).addResourceDescriptors(i7, monitoredResourceDescriptor);
            return this;
        }

        public Builder setResourceDescriptors(int i7, MonitoredResourceDescriptor.Builder builder) {
            copyOnWrite();
            ((ListMonitoredResourceDescriptorsResponse) this.instance).setResourceDescriptors(i7, builder);
            return this;
        }

        public Builder addResourceDescriptors(MonitoredResourceDescriptor.Builder builder) {
            copyOnWrite();
            ((ListMonitoredResourceDescriptorsResponse) this.instance).addResourceDescriptors(builder);
            return this;
        }

        public Builder addResourceDescriptors(int i7, MonitoredResourceDescriptor.Builder builder) {
            copyOnWrite();
            ((ListMonitoredResourceDescriptorsResponse) this.instance).addResourceDescriptors(i7, builder);
            return this;
        }
    }

    static {
        ListMonitoredResourceDescriptorsResponse listMonitoredResourceDescriptorsResponse = new ListMonitoredResourceDescriptorsResponse();
        DEFAULT_INSTANCE = listMonitoredResourceDescriptorsResponse;
        listMonitoredResourceDescriptorsResponse.makeImmutable();
    }

    private ListMonitoredResourceDescriptorsResponse() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllResourceDescriptors(Iterable<? extends MonitoredResourceDescriptor> iterable) {
        ensureResourceDescriptorsIsMutable();
        AbstractMessageLite.addAll(iterable, this.resourceDescriptors_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addResourceDescriptors(MonitoredResourceDescriptor monitoredResourceDescriptor) {
        monitoredResourceDescriptor.getClass();
        ensureResourceDescriptorsIsMutable();
        this.resourceDescriptors_.add(monitoredResourceDescriptor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNextPageToken() {
        this.nextPageToken_ = getDefaultInstance().getNextPageToken();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResourceDescriptors() {
        this.resourceDescriptors_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureResourceDescriptorsIsMutable() {
        if (this.resourceDescriptors_.isModifiable()) {
            return;
        }
        this.resourceDescriptors_ = GeneratedMessageLite.mutableCopy(this.resourceDescriptors_);
    }

    public static ListMonitoredResourceDescriptorsResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static ListMonitoredResourceDescriptorsResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ListMonitoredResourceDescriptorsResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ListMonitoredResourceDescriptorsResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (ListMonitoredResourceDescriptorsResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Parser<ListMonitoredResourceDescriptorsResponse> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeResourceDescriptors(int i7) {
        ensureResourceDescriptorsIsMutable();
        this.resourceDescriptors_.remove(i7);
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
    public void setResourceDescriptors(int i7, MonitoredResourceDescriptor monitoredResourceDescriptor) {
        monitoredResourceDescriptor.getClass();
        ensureResourceDescriptorsIsMutable();
        this.resourceDescriptors_.set(i7, monitoredResourceDescriptor);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        AnonymousClass1 anonymousClass1 = null;
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new ListMonitoredResourceDescriptorsResponse();
            case 2:
                return DEFAULT_INSTANCE;
            case 3:
                this.resourceDescriptors_.makeImmutable();
                return null;
            case 4:
                return new Builder(anonymousClass1);
            case 5:
                GeneratedMessageLite.Visitor visitor = (GeneratedMessageLite.Visitor) obj;
                ListMonitoredResourceDescriptorsResponse listMonitoredResourceDescriptorsResponse = (ListMonitoredResourceDescriptorsResponse) obj2;
                this.resourceDescriptors_ = visitor.visitList(this.resourceDescriptors_, listMonitoredResourceDescriptorsResponse.resourceDescriptors_);
                this.nextPageToken_ = visitor.visitString(!this.nextPageToken_.isEmpty(), this.nextPageToken_, true ^ listMonitoredResourceDescriptorsResponse.nextPageToken_.isEmpty(), listMonitoredResourceDescriptorsResponse.nextPageToken_);
                if (visitor == GeneratedMessageLite.MergeFromVisitor.INSTANCE) {
                    this.bitField0_ |= listMonitoredResourceDescriptorsResponse.bitField0_;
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
                                if (!this.resourceDescriptors_.isModifiable()) {
                                    this.resourceDescriptors_ = GeneratedMessageLite.mutableCopy(this.resourceDescriptors_);
                                }
                                this.resourceDescriptors_.add((MonitoredResourceDescriptor) codedInputStream.readMessage(MonitoredResourceDescriptor.parser(), extensionRegistryLite));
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
                    synchronized (ListMonitoredResourceDescriptorsResponse.class) {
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

    @Override // com.google.logging.v2.ListMonitoredResourceDescriptorsResponseOrBuilder
    public String getNextPageToken() {
        return this.nextPageToken_;
    }

    @Override // com.google.logging.v2.ListMonitoredResourceDescriptorsResponseOrBuilder
    public ByteString getNextPageTokenBytes() {
        return ByteString.copyFromUtf8(this.nextPageToken_);
    }

    @Override // com.google.logging.v2.ListMonitoredResourceDescriptorsResponseOrBuilder
    public MonitoredResourceDescriptor getResourceDescriptors(int i7) {
        return this.resourceDescriptors_.get(i7);
    }

    @Override // com.google.logging.v2.ListMonitoredResourceDescriptorsResponseOrBuilder
    public int getResourceDescriptorsCount() {
        return this.resourceDescriptors_.size();
    }

    @Override // com.google.logging.v2.ListMonitoredResourceDescriptorsResponseOrBuilder
    public List<MonitoredResourceDescriptor> getResourceDescriptorsList() {
        return this.resourceDescriptors_;
    }

    public MonitoredResourceDescriptorOrBuilder getResourceDescriptorsOrBuilder(int i7) {
        return this.resourceDescriptors_.get(i7);
    }

    public List<? extends MonitoredResourceDescriptorOrBuilder> getResourceDescriptorsOrBuilderList() {
        return this.resourceDescriptors_;
    }

    @Override // com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i7 = this.memoizedSerializedSize;
        if (i7 != -1) {
            return i7;
        }
        int iComputeStringSize = 0;
        for (int i8 = 0; i8 < this.resourceDescriptors_.size(); i8++) {
            iComputeStringSize += CodedOutputStream.computeMessageSize(1, this.resourceDescriptors_.get(i8));
        }
        if (!this.nextPageToken_.isEmpty()) {
            iComputeStringSize += CodedOutputStream.computeStringSize(2, getNextPageToken());
        }
        this.memoizedSerializedSize = iComputeStringSize;
        return iComputeStringSize;
    }

    @Override // com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        for (int i7 = 0; i7 < this.resourceDescriptors_.size(); i7++) {
            codedOutputStream.writeMessage(1, this.resourceDescriptors_.get(i7));
        }
        if (this.nextPageToken_.isEmpty()) {
            return;
        }
        codedOutputStream.writeString(2, getNextPageToken());
    }

    public static Builder newBuilder(ListMonitoredResourceDescriptorsResponse listMonitoredResourceDescriptorsResponse) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(listMonitoredResourceDescriptorsResponse);
    }

    public static ListMonitoredResourceDescriptorsResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ListMonitoredResourceDescriptorsResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ListMonitoredResourceDescriptorsResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ListMonitoredResourceDescriptorsResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static ListMonitoredResourceDescriptorsResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (ListMonitoredResourceDescriptorsResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addResourceDescriptors(int i7, MonitoredResourceDescriptor monitoredResourceDescriptor) {
        monitoredResourceDescriptor.getClass();
        ensureResourceDescriptorsIsMutable();
        this.resourceDescriptors_.add(i7, monitoredResourceDescriptor);
    }

    public static ListMonitoredResourceDescriptorsResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ListMonitoredResourceDescriptorsResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResourceDescriptors(int i7, MonitoredResourceDescriptor.Builder builder) {
        ensureResourceDescriptorsIsMutable();
        this.resourceDescriptors_.set(i7, builder.build());
    }

    public static ListMonitoredResourceDescriptorsResponse parseFrom(InputStream inputStream) throws IOException {
        return (ListMonitoredResourceDescriptorsResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ListMonitoredResourceDescriptorsResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ListMonitoredResourceDescriptorsResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addResourceDescriptors(MonitoredResourceDescriptor.Builder builder) {
        ensureResourceDescriptorsIsMutable();
        this.resourceDescriptors_.add(builder.build());
    }

    public static ListMonitoredResourceDescriptorsResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (ListMonitoredResourceDescriptorsResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static ListMonitoredResourceDescriptorsResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ListMonitoredResourceDescriptorsResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addResourceDescriptors(int i7, MonitoredResourceDescriptor.Builder builder) {
        ensureResourceDescriptorsIsMutable();
        this.resourceDescriptors_.add(i7, builder.build());
    }
}
