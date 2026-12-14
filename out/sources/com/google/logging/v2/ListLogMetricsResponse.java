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
public final class ListLogMetricsResponse extends GeneratedMessageLite<ListLogMetricsResponse, Builder> implements ListLogMetricsResponseOrBuilder {
    private static final ListLogMetricsResponse DEFAULT_INSTANCE;
    public static final int METRICS_FIELD_NUMBER = 1;
    public static final int NEXT_PAGE_TOKEN_FIELD_NUMBER = 2;
    private static volatile Parser<ListLogMetricsResponse> PARSER;
    private int bitField0_;
    private Internal.ProtobufList<LogMetric> metrics_ = GeneratedMessageLite.emptyProtobufList();
    private String nextPageToken_ = "";

    /* JADX INFO: renamed from: com.google.logging.v2.ListLogMetricsResponse$1, reason: invalid class name */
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

    public static final class Builder extends GeneratedMessageLite.Builder<ListLogMetricsResponse, Builder> implements ListLogMetricsResponseOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        public Builder addAllMetrics(Iterable<? extends LogMetric> iterable) {
            copyOnWrite();
            ((ListLogMetricsResponse) this.instance).addAllMetrics(iterable);
            return this;
        }

        public Builder addMetrics(LogMetric logMetric) {
            copyOnWrite();
            ((ListLogMetricsResponse) this.instance).addMetrics(logMetric);
            return this;
        }

        public Builder clearMetrics() {
            copyOnWrite();
            ((ListLogMetricsResponse) this.instance).clearMetrics();
            return this;
        }

        public Builder clearNextPageToken() {
            copyOnWrite();
            ((ListLogMetricsResponse) this.instance).clearNextPageToken();
            return this;
        }

        @Override // com.google.logging.v2.ListLogMetricsResponseOrBuilder
        public LogMetric getMetrics(int i7) {
            return ((ListLogMetricsResponse) this.instance).getMetrics(i7);
        }

        @Override // com.google.logging.v2.ListLogMetricsResponseOrBuilder
        public int getMetricsCount() {
            return ((ListLogMetricsResponse) this.instance).getMetricsCount();
        }

        @Override // com.google.logging.v2.ListLogMetricsResponseOrBuilder
        public List<LogMetric> getMetricsList() {
            return Collections.unmodifiableList(((ListLogMetricsResponse) this.instance).getMetricsList());
        }

        @Override // com.google.logging.v2.ListLogMetricsResponseOrBuilder
        public String getNextPageToken() {
            return ((ListLogMetricsResponse) this.instance).getNextPageToken();
        }

        @Override // com.google.logging.v2.ListLogMetricsResponseOrBuilder
        public ByteString getNextPageTokenBytes() {
            return ((ListLogMetricsResponse) this.instance).getNextPageTokenBytes();
        }

        public Builder removeMetrics(int i7) {
            copyOnWrite();
            ((ListLogMetricsResponse) this.instance).removeMetrics(i7);
            return this;
        }

        public Builder setMetrics(int i7, LogMetric logMetric) {
            copyOnWrite();
            ((ListLogMetricsResponse) this.instance).setMetrics(i7, logMetric);
            return this;
        }

        public Builder setNextPageToken(String str) {
            copyOnWrite();
            ((ListLogMetricsResponse) this.instance).setNextPageToken(str);
            return this;
        }

        public Builder setNextPageTokenBytes(ByteString byteString) {
            copyOnWrite();
            ((ListLogMetricsResponse) this.instance).setNextPageTokenBytes(byteString);
            return this;
        }

        private Builder() {
            super(ListLogMetricsResponse.DEFAULT_INSTANCE);
        }

        public Builder addMetrics(int i7, LogMetric logMetric) {
            copyOnWrite();
            ((ListLogMetricsResponse) this.instance).addMetrics(i7, logMetric);
            return this;
        }

        public Builder setMetrics(int i7, LogMetric.Builder builder) {
            copyOnWrite();
            ((ListLogMetricsResponse) this.instance).setMetrics(i7, builder);
            return this;
        }

        public Builder addMetrics(LogMetric.Builder builder) {
            copyOnWrite();
            ((ListLogMetricsResponse) this.instance).addMetrics(builder);
            return this;
        }

        public Builder addMetrics(int i7, LogMetric.Builder builder) {
            copyOnWrite();
            ((ListLogMetricsResponse) this.instance).addMetrics(i7, builder);
            return this;
        }
    }

    static {
        ListLogMetricsResponse listLogMetricsResponse = new ListLogMetricsResponse();
        DEFAULT_INSTANCE = listLogMetricsResponse;
        listLogMetricsResponse.makeImmutable();
    }

    private ListLogMetricsResponse() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllMetrics(Iterable<? extends LogMetric> iterable) {
        ensureMetricsIsMutable();
        AbstractMessageLite.addAll(iterable, this.metrics_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addMetrics(LogMetric logMetric) {
        logMetric.getClass();
        ensureMetricsIsMutable();
        this.metrics_.add(logMetric);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMetrics() {
        this.metrics_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNextPageToken() {
        this.nextPageToken_ = getDefaultInstance().getNextPageToken();
    }

    private void ensureMetricsIsMutable() {
        if (this.metrics_.isModifiable()) {
            return;
        }
        this.metrics_ = GeneratedMessageLite.mutableCopy(this.metrics_);
    }

    public static ListLogMetricsResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static ListLogMetricsResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ListLogMetricsResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ListLogMetricsResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (ListLogMetricsResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Parser<ListLogMetricsResponse> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeMetrics(int i7) {
        ensureMetricsIsMutable();
        this.metrics_.remove(i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMetrics(int i7, LogMetric logMetric) {
        logMetric.getClass();
        ensureMetricsIsMutable();
        this.metrics_.set(i7, logMetric);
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
                return new ListLogMetricsResponse();
            case 2:
                return DEFAULT_INSTANCE;
            case 3:
                this.metrics_.makeImmutable();
                return null;
            case 4:
                return new Builder(anonymousClass1);
            case 5:
                GeneratedMessageLite.Visitor visitor = (GeneratedMessageLite.Visitor) obj;
                ListLogMetricsResponse listLogMetricsResponse = (ListLogMetricsResponse) obj2;
                this.metrics_ = visitor.visitList(this.metrics_, listLogMetricsResponse.metrics_);
                this.nextPageToken_ = visitor.visitString(!this.nextPageToken_.isEmpty(), this.nextPageToken_, true ^ listLogMetricsResponse.nextPageToken_.isEmpty(), listLogMetricsResponse.nextPageToken_);
                if (visitor == GeneratedMessageLite.MergeFromVisitor.INSTANCE) {
                    this.bitField0_ |= listLogMetricsResponse.bitField0_;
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
                                if (!this.metrics_.isModifiable()) {
                                    this.metrics_ = GeneratedMessageLite.mutableCopy(this.metrics_);
                                }
                                this.metrics_.add((LogMetric) codedInputStream.readMessage(LogMetric.parser(), extensionRegistryLite));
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
                    synchronized (ListLogMetricsResponse.class) {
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

    @Override // com.google.logging.v2.ListLogMetricsResponseOrBuilder
    public LogMetric getMetrics(int i7) {
        return this.metrics_.get(i7);
    }

    @Override // com.google.logging.v2.ListLogMetricsResponseOrBuilder
    public int getMetricsCount() {
        return this.metrics_.size();
    }

    @Override // com.google.logging.v2.ListLogMetricsResponseOrBuilder
    public List<LogMetric> getMetricsList() {
        return this.metrics_;
    }

    public LogMetricOrBuilder getMetricsOrBuilder(int i7) {
        return this.metrics_.get(i7);
    }

    public List<? extends LogMetricOrBuilder> getMetricsOrBuilderList() {
        return this.metrics_;
    }

    @Override // com.google.logging.v2.ListLogMetricsResponseOrBuilder
    public String getNextPageToken() {
        return this.nextPageToken_;
    }

    @Override // com.google.logging.v2.ListLogMetricsResponseOrBuilder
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
        for (int i8 = 0; i8 < this.metrics_.size(); i8++) {
            iComputeStringSize += CodedOutputStream.computeMessageSize(1, this.metrics_.get(i8));
        }
        if (!this.nextPageToken_.isEmpty()) {
            iComputeStringSize += CodedOutputStream.computeStringSize(2, getNextPageToken());
        }
        this.memoizedSerializedSize = iComputeStringSize;
        return iComputeStringSize;
    }

    @Override // com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        for (int i7 = 0; i7 < this.metrics_.size(); i7++) {
            codedOutputStream.writeMessage(1, this.metrics_.get(i7));
        }
        if (this.nextPageToken_.isEmpty()) {
            return;
        }
        codedOutputStream.writeString(2, getNextPageToken());
    }

    public static Builder newBuilder(ListLogMetricsResponse listLogMetricsResponse) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(listLogMetricsResponse);
    }

    public static ListLogMetricsResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ListLogMetricsResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ListLogMetricsResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ListLogMetricsResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static ListLogMetricsResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (ListLogMetricsResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addMetrics(int i7, LogMetric logMetric) {
        logMetric.getClass();
        ensureMetricsIsMutable();
        this.metrics_.add(i7, logMetric);
    }

    public static ListLogMetricsResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ListLogMetricsResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMetrics(int i7, LogMetric.Builder builder) {
        ensureMetricsIsMutable();
        this.metrics_.set(i7, builder.build());
    }

    public static ListLogMetricsResponse parseFrom(InputStream inputStream) throws IOException {
        return (ListLogMetricsResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ListLogMetricsResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ListLogMetricsResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addMetrics(LogMetric.Builder builder) {
        ensureMetricsIsMutable();
        this.metrics_.add(builder.build());
    }

    public static ListLogMetricsResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (ListLogMetricsResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static ListLogMetricsResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ListLogMetricsResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addMetrics(int i7, LogMetric.Builder builder) {
        ensureMetricsIsMutable();
        this.metrics_.add(i7, builder.build());
    }
}
