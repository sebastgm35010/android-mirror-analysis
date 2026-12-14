package com.google.logging.v2;

import com.google.api.MonitoredResource;
import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MapEntryLite;
import com.google.protobuf.MapFieldLite;
import com.google.protobuf.Parser;
import com.google.protobuf.WireFormat;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class WriteLogEntriesRequest extends GeneratedMessageLite<WriteLogEntriesRequest, Builder> implements WriteLogEntriesRequestOrBuilder {
    private static final WriteLogEntriesRequest DEFAULT_INSTANCE;
    public static final int ENTRIES_FIELD_NUMBER = 4;
    public static final int LABELS_FIELD_NUMBER = 3;
    public static final int LOG_NAME_FIELD_NUMBER = 1;
    private static volatile Parser<WriteLogEntriesRequest> PARSER = null;
    public static final int RESOURCE_FIELD_NUMBER = 2;
    private int bitField0_;
    private MonitoredResource resource_;
    private MapFieldLite<String, String> labels_ = MapFieldLite.emptyMapField();
    private String logName_ = "";
    private Internal.ProtobufList<LogEntry> entries_ = GeneratedMessageLite.emptyProtobufList();

    /* JADX INFO: renamed from: com.google.logging.v2.WriteLogEntriesRequest$1, reason: invalid class name */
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

    public static final class Builder extends GeneratedMessageLite.Builder<WriteLogEntriesRequest, Builder> implements WriteLogEntriesRequestOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        public Builder addAllEntries(Iterable<? extends LogEntry> iterable) {
            copyOnWrite();
            ((WriteLogEntriesRequest) this.instance).addAllEntries(iterable);
            return this;
        }

        public Builder addEntries(LogEntry logEntry) {
            copyOnWrite();
            ((WriteLogEntriesRequest) this.instance).addEntries(logEntry);
            return this;
        }

        public Builder clearEntries() {
            copyOnWrite();
            ((WriteLogEntriesRequest) this.instance).clearEntries();
            return this;
        }

        public Builder clearLabels() {
            copyOnWrite();
            ((WriteLogEntriesRequest) this.instance).getMutableLabelsMap().clear();
            return this;
        }

        public Builder clearLogName() {
            copyOnWrite();
            ((WriteLogEntriesRequest) this.instance).clearLogName();
            return this;
        }

        public Builder clearResource() {
            copyOnWrite();
            ((WriteLogEntriesRequest) this.instance).clearResource();
            return this;
        }

        @Override // com.google.logging.v2.WriteLogEntriesRequestOrBuilder
        public boolean containsLabels(String str) {
            str.getClass();
            return ((WriteLogEntriesRequest) this.instance).getLabelsMap().containsKey(str);
        }

        @Override // com.google.logging.v2.WriteLogEntriesRequestOrBuilder
        public LogEntry getEntries(int i7) {
            return ((WriteLogEntriesRequest) this.instance).getEntries(i7);
        }

        @Override // com.google.logging.v2.WriteLogEntriesRequestOrBuilder
        public int getEntriesCount() {
            return ((WriteLogEntriesRequest) this.instance).getEntriesCount();
        }

        @Override // com.google.logging.v2.WriteLogEntriesRequestOrBuilder
        public List<LogEntry> getEntriesList() {
            return Collections.unmodifiableList(((WriteLogEntriesRequest) this.instance).getEntriesList());
        }

        @Override // com.google.logging.v2.WriteLogEntriesRequestOrBuilder
        @Deprecated
        public Map<String, String> getLabels() {
            return getLabelsMap();
        }

        @Override // com.google.logging.v2.WriteLogEntriesRequestOrBuilder
        public int getLabelsCount() {
            return ((WriteLogEntriesRequest) this.instance).getLabelsMap().size();
        }

        @Override // com.google.logging.v2.WriteLogEntriesRequestOrBuilder
        public Map<String, String> getLabelsMap() {
            return Collections.unmodifiableMap(((WriteLogEntriesRequest) this.instance).getLabelsMap());
        }

        @Override // com.google.logging.v2.WriteLogEntriesRequestOrBuilder
        public String getLabelsOrDefault(String str, String str2) {
            str.getClass();
            Map<String, String> labelsMap = ((WriteLogEntriesRequest) this.instance).getLabelsMap();
            return labelsMap.containsKey(str) ? labelsMap.get(str) : str2;
        }

        @Override // com.google.logging.v2.WriteLogEntriesRequestOrBuilder
        public String getLabelsOrThrow(String str) {
            str.getClass();
            Map<String, String> labelsMap = ((WriteLogEntriesRequest) this.instance).getLabelsMap();
            if (labelsMap.containsKey(str)) {
                return labelsMap.get(str);
            }
            throw new IllegalArgumentException();
        }

        @Override // com.google.logging.v2.WriteLogEntriesRequestOrBuilder
        public String getLogName() {
            return ((WriteLogEntriesRequest) this.instance).getLogName();
        }

        @Override // com.google.logging.v2.WriteLogEntriesRequestOrBuilder
        public ByteString getLogNameBytes() {
            return ((WriteLogEntriesRequest) this.instance).getLogNameBytes();
        }

        @Override // com.google.logging.v2.WriteLogEntriesRequestOrBuilder
        public MonitoredResource getResource() {
            return ((WriteLogEntriesRequest) this.instance).getResource();
        }

        @Override // com.google.logging.v2.WriteLogEntriesRequestOrBuilder
        public boolean hasResource() {
            return ((WriteLogEntriesRequest) this.instance).hasResource();
        }

        public Builder mergeResource(MonitoredResource monitoredResource) {
            copyOnWrite();
            ((WriteLogEntriesRequest) this.instance).mergeResource(monitoredResource);
            return this;
        }

        public Builder putAllLabels(Map<String, String> map) {
            copyOnWrite();
            ((WriteLogEntriesRequest) this.instance).getMutableLabelsMap().putAll(map);
            return this;
        }

        public Builder putLabels(String str, String str2) {
            str.getClass();
            str2.getClass();
            copyOnWrite();
            ((WriteLogEntriesRequest) this.instance).getMutableLabelsMap().put(str, str2);
            return this;
        }

        public Builder removeEntries(int i7) {
            copyOnWrite();
            ((WriteLogEntriesRequest) this.instance).removeEntries(i7);
            return this;
        }

        public Builder removeLabels(String str) {
            str.getClass();
            copyOnWrite();
            ((WriteLogEntriesRequest) this.instance).getMutableLabelsMap().remove(str);
            return this;
        }

        public Builder setEntries(int i7, LogEntry logEntry) {
            copyOnWrite();
            ((WriteLogEntriesRequest) this.instance).setEntries(i7, logEntry);
            return this;
        }

        public Builder setLogName(String str) {
            copyOnWrite();
            ((WriteLogEntriesRequest) this.instance).setLogName(str);
            return this;
        }

        public Builder setLogNameBytes(ByteString byteString) {
            copyOnWrite();
            ((WriteLogEntriesRequest) this.instance).setLogNameBytes(byteString);
            return this;
        }

        public Builder setResource(MonitoredResource monitoredResource) {
            copyOnWrite();
            ((WriteLogEntriesRequest) this.instance).setResource(monitoredResource);
            return this;
        }

        private Builder() {
            super(WriteLogEntriesRequest.DEFAULT_INSTANCE);
        }

        public Builder addEntries(int i7, LogEntry logEntry) {
            copyOnWrite();
            ((WriteLogEntriesRequest) this.instance).addEntries(i7, logEntry);
            return this;
        }

        public Builder setEntries(int i7, LogEntry.Builder builder) {
            copyOnWrite();
            ((WriteLogEntriesRequest) this.instance).setEntries(i7, builder);
            return this;
        }

        public Builder setResource(MonitoredResource.Builder builder) {
            copyOnWrite();
            ((WriteLogEntriesRequest) this.instance).setResource(builder);
            return this;
        }

        public Builder addEntries(LogEntry.Builder builder) {
            copyOnWrite();
            ((WriteLogEntriesRequest) this.instance).addEntries(builder);
            return this;
        }

        public Builder addEntries(int i7, LogEntry.Builder builder) {
            copyOnWrite();
            ((WriteLogEntriesRequest) this.instance).addEntries(i7, builder);
            return this;
        }
    }

    private static final class LabelsDefaultEntryHolder {
        static final MapEntryLite<String, String> defaultEntry;

        static {
            WireFormat.FieldType fieldType = WireFormat.FieldType.STRING;
            defaultEntry = MapEntryLite.newDefaultInstance(fieldType, "", fieldType, "");
        }

        private LabelsDefaultEntryHolder() {
        }
    }

    static {
        WriteLogEntriesRequest writeLogEntriesRequest = new WriteLogEntriesRequest();
        DEFAULT_INSTANCE = writeLogEntriesRequest;
        writeLogEntriesRequest.makeImmutable();
    }

    private WriteLogEntriesRequest() {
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
    public void clearLogName() {
        this.logName_ = getDefaultInstance().getLogName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResource() {
        this.resource_ = null;
    }

    private void ensureEntriesIsMutable() {
        if (this.entries_.isModifiable()) {
            return;
        }
        this.entries_ = GeneratedMessageLite.mutableCopy(this.entries_);
    }

    public static WriteLogEntriesRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> getMutableLabelsMap() {
        return internalGetMutableLabels();
    }

    private MapFieldLite<String, String> internalGetLabels() {
        return this.labels_;
    }

    private MapFieldLite<String, String> internalGetMutableLabels() {
        if (!this.labels_.isMutable()) {
            this.labels_ = this.labels_.mutableCopy();
        }
        return this.labels_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeResource(MonitoredResource monitoredResource) {
        MonitoredResource monitoredResource2 = this.resource_;
        if (monitoredResource2 == null || monitoredResource2 == MonitoredResource.getDefaultInstance()) {
            this.resource_ = monitoredResource;
        } else {
            this.resource_ = MonitoredResource.newBuilder(this.resource_).mergeFrom(monitoredResource).buildPartial();
        }
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static WriteLogEntriesRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WriteLogEntriesRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WriteLogEntriesRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WriteLogEntriesRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Parser<WriteLogEntriesRequest> parser() {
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
    public void setLogName(String str) {
        str.getClass();
        this.logName_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLogNameBytes(ByteString byteString) {
        byteString.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.logName_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResource(MonitoredResource monitoredResource) {
        monitoredResource.getClass();
        this.resource_ = monitoredResource;
    }

    @Override // com.google.logging.v2.WriteLogEntriesRequestOrBuilder
    public boolean containsLabels(String str) {
        str.getClass();
        return internalGetLabels().containsKey(str);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        AnonymousClass1 anonymousClass1 = null;
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new WriteLogEntriesRequest();
            case 2:
                return DEFAULT_INSTANCE;
            case 3:
                this.labels_.makeImmutable();
                this.entries_.makeImmutable();
                return null;
            case 4:
                return new Builder(anonymousClass1);
            case 5:
                GeneratedMessageLite.Visitor visitor = (GeneratedMessageLite.Visitor) obj;
                WriteLogEntriesRequest writeLogEntriesRequest = (WriteLogEntriesRequest) obj2;
                this.logName_ = visitor.visitString(!this.logName_.isEmpty(), this.logName_, true ^ writeLogEntriesRequest.logName_.isEmpty(), writeLogEntriesRequest.logName_);
                this.resource_ = (MonitoredResource) visitor.visitMessage(this.resource_, writeLogEntriesRequest.resource_);
                this.labels_ = visitor.visitMap(this.labels_, writeLogEntriesRequest.internalGetLabels());
                this.entries_ = visitor.visitList(this.entries_, writeLogEntriesRequest.entries_);
                if (visitor == GeneratedMessageLite.MergeFromVisitor.INSTANCE) {
                    this.bitField0_ |= writeLogEntriesRequest.bitField0_;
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
                                this.logName_ = codedInputStream.readStringRequireUtf8();
                            } else if (tag == 18) {
                                MonitoredResource monitoredResource = this.resource_;
                                MonitoredResource.Builder builder = monitoredResource != null ? monitoredResource.toBuilder() : null;
                                MonitoredResource monitoredResource2 = (MonitoredResource) codedInputStream.readMessage(MonitoredResource.parser(), extensionRegistryLite);
                                this.resource_ = monitoredResource2;
                                if (builder != null) {
                                    builder.mergeFrom(monitoredResource2);
                                    this.resource_ = builder.buildPartial();
                                }
                            } else if (tag == 26) {
                                if (!this.labels_.isMutable()) {
                                    this.labels_ = this.labels_.mutableCopy();
                                }
                                LabelsDefaultEntryHolder.defaultEntry.parseInto(this.labels_, codedInputStream, extensionRegistryLite);
                            } else if (tag == 34) {
                                if (!this.entries_.isModifiable()) {
                                    this.entries_ = GeneratedMessageLite.mutableCopy(this.entries_);
                                }
                                this.entries_.add((LogEntry) codedInputStream.readMessage(LogEntry.parser(), extensionRegistryLite));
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
                    synchronized (WriteLogEntriesRequest.class) {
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

    @Override // com.google.logging.v2.WriteLogEntriesRequestOrBuilder
    public LogEntry getEntries(int i7) {
        return this.entries_.get(i7);
    }

    @Override // com.google.logging.v2.WriteLogEntriesRequestOrBuilder
    public int getEntriesCount() {
        return this.entries_.size();
    }

    @Override // com.google.logging.v2.WriteLogEntriesRequestOrBuilder
    public List<LogEntry> getEntriesList() {
        return this.entries_;
    }

    public LogEntryOrBuilder getEntriesOrBuilder(int i7) {
        return this.entries_.get(i7);
    }

    public List<? extends LogEntryOrBuilder> getEntriesOrBuilderList() {
        return this.entries_;
    }

    @Override // com.google.logging.v2.WriteLogEntriesRequestOrBuilder
    @Deprecated
    public Map<String, String> getLabels() {
        return getLabelsMap();
    }

    @Override // com.google.logging.v2.WriteLogEntriesRequestOrBuilder
    public int getLabelsCount() {
        return internalGetLabels().size();
    }

    @Override // com.google.logging.v2.WriteLogEntriesRequestOrBuilder
    public Map<String, String> getLabelsMap() {
        return Collections.unmodifiableMap(internalGetLabels());
    }

    @Override // com.google.logging.v2.WriteLogEntriesRequestOrBuilder
    public String getLabelsOrDefault(String str, String str2) {
        str.getClass();
        MapFieldLite<String, String> mapFieldLiteInternalGetLabels = internalGetLabels();
        return mapFieldLiteInternalGetLabels.containsKey(str) ? mapFieldLiteInternalGetLabels.get(str) : str2;
    }

    @Override // com.google.logging.v2.WriteLogEntriesRequestOrBuilder
    public String getLabelsOrThrow(String str) {
        str.getClass();
        MapFieldLite<String, String> mapFieldLiteInternalGetLabels = internalGetLabels();
        if (mapFieldLiteInternalGetLabels.containsKey(str)) {
            return mapFieldLiteInternalGetLabels.get(str);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.logging.v2.WriteLogEntriesRequestOrBuilder
    public String getLogName() {
        return this.logName_;
    }

    @Override // com.google.logging.v2.WriteLogEntriesRequestOrBuilder
    public ByteString getLogNameBytes() {
        return ByteString.copyFromUtf8(this.logName_);
    }

    @Override // com.google.logging.v2.WriteLogEntriesRequestOrBuilder
    public MonitoredResource getResource() {
        MonitoredResource monitoredResource = this.resource_;
        return monitoredResource == null ? MonitoredResource.getDefaultInstance() : monitoredResource;
    }

    @Override // com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i7 = this.memoizedSerializedSize;
        if (i7 != -1) {
            return i7;
        }
        int iComputeStringSize = !this.logName_.isEmpty() ? CodedOutputStream.computeStringSize(1, getLogName()) : 0;
        if (this.resource_ != null) {
            iComputeStringSize += CodedOutputStream.computeMessageSize(2, getResource());
        }
        for (Map.Entry<String, String> entry : internalGetLabels().entrySet()) {
            iComputeStringSize += LabelsDefaultEntryHolder.defaultEntry.computeMessageSize(3, entry.getKey(), entry.getValue());
        }
        for (int i8 = 0; i8 < this.entries_.size(); i8++) {
            iComputeStringSize += CodedOutputStream.computeMessageSize(4, this.entries_.get(i8));
        }
        this.memoizedSerializedSize = iComputeStringSize;
        return iComputeStringSize;
    }

    @Override // com.google.logging.v2.WriteLogEntriesRequestOrBuilder
    public boolean hasResource() {
        return this.resource_ != null;
    }

    @Override // com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (!this.logName_.isEmpty()) {
            codedOutputStream.writeString(1, getLogName());
        }
        if (this.resource_ != null) {
            codedOutputStream.writeMessage(2, getResource());
        }
        for (Map.Entry<String, String> entry : internalGetLabels().entrySet()) {
            LabelsDefaultEntryHolder.defaultEntry.serializeTo(codedOutputStream, 3, entry.getKey(), entry.getValue());
        }
        for (int i7 = 0; i7 < this.entries_.size(); i7++) {
            codedOutputStream.writeMessage(4, this.entries_.get(i7));
        }
    }

    public static Builder newBuilder(WriteLogEntriesRequest writeLogEntriesRequest) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(writeLogEntriesRequest);
    }

    public static WriteLogEntriesRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WriteLogEntriesRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WriteLogEntriesRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WriteLogEntriesRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WriteLogEntriesRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WriteLogEntriesRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResource(MonitoredResource.Builder builder) {
        this.resource_ = builder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addEntries(int i7, LogEntry logEntry) {
        logEntry.getClass();
        ensureEntriesIsMutable();
        this.entries_.add(i7, logEntry);
    }

    public static WriteLogEntriesRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WriteLogEntriesRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEntries(int i7, LogEntry.Builder builder) {
        ensureEntriesIsMutable();
        this.entries_.set(i7, builder.build());
    }

    public static WriteLogEntriesRequest parseFrom(InputStream inputStream) throws IOException {
        return (WriteLogEntriesRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WriteLogEntriesRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WriteLogEntriesRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addEntries(LogEntry.Builder builder) {
        ensureEntriesIsMutable();
        this.entries_.add(builder.build());
    }

    public static WriteLogEntriesRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WriteLogEntriesRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WriteLogEntriesRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WriteLogEntriesRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addEntries(int i7, LogEntry.Builder builder) {
        ensureEntriesIsMutable();
        this.entries_.add(i7, builder.build());
    }
}
