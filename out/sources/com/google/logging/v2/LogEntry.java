package com.google.logging.v2;

import com.google.api.MonitoredResource;
import com.google.logging.type.HttpRequest;
import com.google.logging.type.LogSeverity;
import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.Any;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MapEntryLite;
import com.google.protobuf.MapFieldLite;
import com.google.protobuf.MessageLite;
import com.google.protobuf.Parser;
import com.google.protobuf.Struct;
import com.google.protobuf.Timestamp;
import com.google.protobuf.WireFormat;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class LogEntry extends GeneratedMessageLite<LogEntry, Builder> implements LogEntryOrBuilder {
    private static final LogEntry DEFAULT_INSTANCE;
    public static final int HTTP_REQUEST_FIELD_NUMBER = 7;
    public static final int INSERT_ID_FIELD_NUMBER = 4;
    public static final int JSON_PAYLOAD_FIELD_NUMBER = 6;
    public static final int LABELS_FIELD_NUMBER = 11;
    public static final int LOG_NAME_FIELD_NUMBER = 12;
    public static final int OPERATION_FIELD_NUMBER = 15;
    private static volatile Parser<LogEntry> PARSER = null;
    public static final int PROTO_PAYLOAD_FIELD_NUMBER = 2;
    public static final int RESOURCE_FIELD_NUMBER = 8;
    public static final int SEVERITY_FIELD_NUMBER = 10;
    public static final int TEXT_PAYLOAD_FIELD_NUMBER = 3;
    public static final int TIMESTAMP_FIELD_NUMBER = 9;
    private int bitField0_;
    private HttpRequest httpRequest_;
    private LogEntryOperation operation_;
    private Object payload_;
    private MonitoredResource resource_;
    private int severity_;
    private Timestamp timestamp_;
    private int payloadCase_ = 0;
    private MapFieldLite<String, String> labels_ = MapFieldLite.emptyMapField();
    private String logName_ = "";
    private String insertId_ = "";

    /* JADX INFO: renamed from: com.google.logging.v2.LogEntry$1, reason: invalid class name */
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

    public static final class Builder extends GeneratedMessageLite.Builder<LogEntry, Builder> implements LogEntryOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        public Builder clearHttpRequest() {
            copyOnWrite();
            ((LogEntry) this.instance).clearHttpRequest();
            return this;
        }

        public Builder clearInsertId() {
            copyOnWrite();
            ((LogEntry) this.instance).clearInsertId();
            return this;
        }

        public Builder clearJsonPayload() {
            copyOnWrite();
            ((LogEntry) this.instance).clearJsonPayload();
            return this;
        }

        public Builder clearLabels() {
            copyOnWrite();
            ((LogEntry) this.instance).getMutableLabelsMap().clear();
            return this;
        }

        public Builder clearLogName() {
            copyOnWrite();
            ((LogEntry) this.instance).clearLogName();
            return this;
        }

        public Builder clearOperation() {
            copyOnWrite();
            ((LogEntry) this.instance).clearOperation();
            return this;
        }

        public Builder clearPayload() {
            copyOnWrite();
            ((LogEntry) this.instance).clearPayload();
            return this;
        }

        public Builder clearProtoPayload() {
            copyOnWrite();
            ((LogEntry) this.instance).clearProtoPayload();
            return this;
        }

        public Builder clearResource() {
            copyOnWrite();
            ((LogEntry) this.instance).clearResource();
            return this;
        }

        public Builder clearSeverity() {
            copyOnWrite();
            ((LogEntry) this.instance).clearSeverity();
            return this;
        }

        public Builder clearTextPayload() {
            copyOnWrite();
            ((LogEntry) this.instance).clearTextPayload();
            return this;
        }

        public Builder clearTimestamp() {
            copyOnWrite();
            ((LogEntry) this.instance).clearTimestamp();
            return this;
        }

        @Override // com.google.logging.v2.LogEntryOrBuilder
        public boolean containsLabels(String str) {
            str.getClass();
            return ((LogEntry) this.instance).getLabelsMap().containsKey(str);
        }

        @Override // com.google.logging.v2.LogEntryOrBuilder
        public HttpRequest getHttpRequest() {
            return ((LogEntry) this.instance).getHttpRequest();
        }

        @Override // com.google.logging.v2.LogEntryOrBuilder
        public String getInsertId() {
            return ((LogEntry) this.instance).getInsertId();
        }

        @Override // com.google.logging.v2.LogEntryOrBuilder
        public ByteString getInsertIdBytes() {
            return ((LogEntry) this.instance).getInsertIdBytes();
        }

        @Override // com.google.logging.v2.LogEntryOrBuilder
        public Struct getJsonPayload() {
            return ((LogEntry) this.instance).getJsonPayload();
        }

        @Override // com.google.logging.v2.LogEntryOrBuilder
        @Deprecated
        public Map<String, String> getLabels() {
            return getLabelsMap();
        }

        @Override // com.google.logging.v2.LogEntryOrBuilder
        public int getLabelsCount() {
            return ((LogEntry) this.instance).getLabelsMap().size();
        }

        @Override // com.google.logging.v2.LogEntryOrBuilder
        public Map<String, String> getLabelsMap() {
            return Collections.unmodifiableMap(((LogEntry) this.instance).getLabelsMap());
        }

        @Override // com.google.logging.v2.LogEntryOrBuilder
        public String getLabelsOrDefault(String str, String str2) {
            str.getClass();
            Map<String, String> labelsMap = ((LogEntry) this.instance).getLabelsMap();
            return labelsMap.containsKey(str) ? labelsMap.get(str) : str2;
        }

        @Override // com.google.logging.v2.LogEntryOrBuilder
        public String getLabelsOrThrow(String str) {
            str.getClass();
            Map<String, String> labelsMap = ((LogEntry) this.instance).getLabelsMap();
            if (labelsMap.containsKey(str)) {
                return labelsMap.get(str);
            }
            throw new IllegalArgumentException();
        }

        @Override // com.google.logging.v2.LogEntryOrBuilder
        public String getLogName() {
            return ((LogEntry) this.instance).getLogName();
        }

        @Override // com.google.logging.v2.LogEntryOrBuilder
        public ByteString getLogNameBytes() {
            return ((LogEntry) this.instance).getLogNameBytes();
        }

        @Override // com.google.logging.v2.LogEntryOrBuilder
        public LogEntryOperation getOperation() {
            return ((LogEntry) this.instance).getOperation();
        }

        @Override // com.google.logging.v2.LogEntryOrBuilder
        public PayloadCase getPayloadCase() {
            return ((LogEntry) this.instance).getPayloadCase();
        }

        @Override // com.google.logging.v2.LogEntryOrBuilder
        public Any getProtoPayload() {
            return ((LogEntry) this.instance).getProtoPayload();
        }

        @Override // com.google.logging.v2.LogEntryOrBuilder
        public MonitoredResource getResource() {
            return ((LogEntry) this.instance).getResource();
        }

        @Override // com.google.logging.v2.LogEntryOrBuilder
        public LogSeverity getSeverity() {
            return ((LogEntry) this.instance).getSeverity();
        }

        @Override // com.google.logging.v2.LogEntryOrBuilder
        public int getSeverityValue() {
            return ((LogEntry) this.instance).getSeverityValue();
        }

        @Override // com.google.logging.v2.LogEntryOrBuilder
        public String getTextPayload() {
            return ((LogEntry) this.instance).getTextPayload();
        }

        @Override // com.google.logging.v2.LogEntryOrBuilder
        public ByteString getTextPayloadBytes() {
            return ((LogEntry) this.instance).getTextPayloadBytes();
        }

        @Override // com.google.logging.v2.LogEntryOrBuilder
        public Timestamp getTimestamp() {
            return ((LogEntry) this.instance).getTimestamp();
        }

        @Override // com.google.logging.v2.LogEntryOrBuilder
        public boolean hasHttpRequest() {
            return ((LogEntry) this.instance).hasHttpRequest();
        }

        @Override // com.google.logging.v2.LogEntryOrBuilder
        public boolean hasOperation() {
            return ((LogEntry) this.instance).hasOperation();
        }

        @Override // com.google.logging.v2.LogEntryOrBuilder
        public boolean hasResource() {
            return ((LogEntry) this.instance).hasResource();
        }

        @Override // com.google.logging.v2.LogEntryOrBuilder
        public boolean hasTimestamp() {
            return ((LogEntry) this.instance).hasTimestamp();
        }

        public Builder mergeHttpRequest(HttpRequest httpRequest) {
            copyOnWrite();
            ((LogEntry) this.instance).mergeHttpRequest(httpRequest);
            return this;
        }

        public Builder mergeJsonPayload(Struct struct) {
            copyOnWrite();
            ((LogEntry) this.instance).mergeJsonPayload(struct);
            return this;
        }

        public Builder mergeOperation(LogEntryOperation logEntryOperation) {
            copyOnWrite();
            ((LogEntry) this.instance).mergeOperation(logEntryOperation);
            return this;
        }

        public Builder mergeProtoPayload(Any any) {
            copyOnWrite();
            ((LogEntry) this.instance).mergeProtoPayload(any);
            return this;
        }

        public Builder mergeResource(MonitoredResource monitoredResource) {
            copyOnWrite();
            ((LogEntry) this.instance).mergeResource(monitoredResource);
            return this;
        }

        public Builder mergeTimestamp(Timestamp timestamp) {
            copyOnWrite();
            ((LogEntry) this.instance).mergeTimestamp(timestamp);
            return this;
        }

        public Builder putAllLabels(Map<String, String> map) {
            copyOnWrite();
            ((LogEntry) this.instance).getMutableLabelsMap().putAll(map);
            return this;
        }

        public Builder putLabels(String str, String str2) {
            str.getClass();
            str2.getClass();
            copyOnWrite();
            ((LogEntry) this.instance).getMutableLabelsMap().put(str, str2);
            return this;
        }

        public Builder removeLabels(String str) {
            str.getClass();
            copyOnWrite();
            ((LogEntry) this.instance).getMutableLabelsMap().remove(str);
            return this;
        }

        public Builder setHttpRequest(HttpRequest httpRequest) {
            copyOnWrite();
            ((LogEntry) this.instance).setHttpRequest(httpRequest);
            return this;
        }

        public Builder setInsertId(String str) {
            copyOnWrite();
            ((LogEntry) this.instance).setInsertId(str);
            return this;
        }

        public Builder setInsertIdBytes(ByteString byteString) {
            copyOnWrite();
            ((LogEntry) this.instance).setInsertIdBytes(byteString);
            return this;
        }

        public Builder setJsonPayload(Struct struct) {
            copyOnWrite();
            ((LogEntry) this.instance).setJsonPayload(struct);
            return this;
        }

        public Builder setLogName(String str) {
            copyOnWrite();
            ((LogEntry) this.instance).setLogName(str);
            return this;
        }

        public Builder setLogNameBytes(ByteString byteString) {
            copyOnWrite();
            ((LogEntry) this.instance).setLogNameBytes(byteString);
            return this;
        }

        public Builder setOperation(LogEntryOperation logEntryOperation) {
            copyOnWrite();
            ((LogEntry) this.instance).setOperation(logEntryOperation);
            return this;
        }

        public Builder setProtoPayload(Any any) {
            copyOnWrite();
            ((LogEntry) this.instance).setProtoPayload(any);
            return this;
        }

        public Builder setResource(MonitoredResource monitoredResource) {
            copyOnWrite();
            ((LogEntry) this.instance).setResource(monitoredResource);
            return this;
        }

        public Builder setSeverity(LogSeverity logSeverity) {
            copyOnWrite();
            ((LogEntry) this.instance).setSeverity(logSeverity);
            return this;
        }

        public Builder setSeverityValue(int i7) {
            copyOnWrite();
            ((LogEntry) this.instance).setSeverityValue(i7);
            return this;
        }

        public Builder setTextPayload(String str) {
            copyOnWrite();
            ((LogEntry) this.instance).setTextPayload(str);
            return this;
        }

        public Builder setTextPayloadBytes(ByteString byteString) {
            copyOnWrite();
            ((LogEntry) this.instance).setTextPayloadBytes(byteString);
            return this;
        }

        public Builder setTimestamp(Timestamp timestamp) {
            copyOnWrite();
            ((LogEntry) this.instance).setTimestamp(timestamp);
            return this;
        }

        private Builder() {
            super(LogEntry.DEFAULT_INSTANCE);
        }

        public Builder setHttpRequest(HttpRequest.Builder builder) {
            copyOnWrite();
            ((LogEntry) this.instance).setHttpRequest(builder);
            return this;
        }

        public Builder setJsonPayload(Struct.Builder builder) {
            copyOnWrite();
            ((LogEntry) this.instance).setJsonPayload(builder);
            return this;
        }

        public Builder setOperation(LogEntryOperation.Builder builder) {
            copyOnWrite();
            ((LogEntry) this.instance).setOperation(builder);
            return this;
        }

        public Builder setProtoPayload(Any.Builder builder) {
            copyOnWrite();
            ((LogEntry) this.instance).setProtoPayload(builder);
            return this;
        }

        public Builder setResource(MonitoredResource.Builder builder) {
            copyOnWrite();
            ((LogEntry) this.instance).setResource(builder);
            return this;
        }

        public Builder setTimestamp(Timestamp.Builder builder) {
            copyOnWrite();
            ((LogEntry) this.instance).setTimestamp(builder);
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

    public enum PayloadCase implements Internal.EnumLite {
        PROTO_PAYLOAD(2),
        TEXT_PAYLOAD(3),
        JSON_PAYLOAD(6),
        PAYLOAD_NOT_SET(0);

        private final int value;

        PayloadCase(int i7) {
            this.value = i7;
        }

        public static PayloadCase forNumber(int i7) {
            if (i7 == 0) {
                return PAYLOAD_NOT_SET;
            }
            if (i7 == 6) {
                return JSON_PAYLOAD;
            }
            if (i7 == 2) {
                return PROTO_PAYLOAD;
            }
            if (i7 != 3) {
                return null;
            }
            return TEXT_PAYLOAD;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public int getNumber() {
            return this.value;
        }

        @Deprecated
        public static PayloadCase valueOf(int i7) {
            return forNumber(i7);
        }
    }

    static {
        LogEntry logEntry = new LogEntry();
        DEFAULT_INSTANCE = logEntry;
        logEntry.makeImmutable();
    }

    private LogEntry() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHttpRequest() {
        this.httpRequest_ = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearInsertId() {
        this.insertId_ = getDefaultInstance().getInsertId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearJsonPayload() {
        if (this.payloadCase_ == 6) {
            this.payloadCase_ = 0;
            this.payload_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLogName() {
        this.logName_ = getDefaultInstance().getLogName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOperation() {
        this.operation_ = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPayload() {
        this.payloadCase_ = 0;
        this.payload_ = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearProtoPayload() {
        if (this.payloadCase_ == 2) {
            this.payloadCase_ = 0;
            this.payload_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResource() {
        this.resource_ = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSeverity() {
        this.severity_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTextPayload() {
        if (this.payloadCase_ == 3) {
            this.payloadCase_ = 0;
            this.payload_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTimestamp() {
        this.timestamp_ = null;
    }

    public static LogEntry getDefaultInstance() {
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
    public void mergeHttpRequest(HttpRequest httpRequest) {
        HttpRequest httpRequest2 = this.httpRequest_;
        if (httpRequest2 == null || httpRequest2 == HttpRequest.getDefaultInstance()) {
            this.httpRequest_ = httpRequest;
        } else {
            this.httpRequest_ = HttpRequest.newBuilder(this.httpRequest_).mergeFrom(httpRequest).buildPartial();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeJsonPayload(Struct struct) {
        if (this.payloadCase_ != 6 || this.payload_ == Struct.getDefaultInstance()) {
            this.payload_ = struct;
        } else {
            this.payload_ = Struct.newBuilder((Struct) this.payload_).mergeFrom(struct).buildPartial();
        }
        this.payloadCase_ = 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeOperation(LogEntryOperation logEntryOperation) {
        LogEntryOperation logEntryOperation2 = this.operation_;
        if (logEntryOperation2 == null || logEntryOperation2 == LogEntryOperation.getDefaultInstance()) {
            this.operation_ = logEntryOperation;
        } else {
            this.operation_ = LogEntryOperation.newBuilder(this.operation_).mergeFrom(logEntryOperation).buildPartial();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeProtoPayload(Any any) {
        if (this.payloadCase_ != 2 || this.payload_ == Any.getDefaultInstance()) {
            this.payload_ = any;
        } else {
            this.payload_ = Any.newBuilder((Any) this.payload_).mergeFrom(any).buildPartial();
        }
        this.payloadCase_ = 2;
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

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeTimestamp(Timestamp timestamp) {
        Timestamp timestamp2 = this.timestamp_;
        if (timestamp2 == null || timestamp2 == Timestamp.getDefaultInstance()) {
            this.timestamp_ = timestamp;
        } else {
            this.timestamp_ = Timestamp.newBuilder(this.timestamp_).mergeFrom(timestamp).buildPartial();
        }
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static LogEntry parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (LogEntry) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LogEntry parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (LogEntry) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Parser<LogEntry> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHttpRequest(HttpRequest httpRequest) {
        httpRequest.getClass();
        this.httpRequest_ = httpRequest;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setInsertId(String str) {
        str.getClass();
        this.insertId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setInsertIdBytes(ByteString byteString) {
        byteString.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.insertId_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setJsonPayload(Struct struct) {
        struct.getClass();
        this.payload_ = struct;
        this.payloadCase_ = 6;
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
    public void setOperation(LogEntryOperation logEntryOperation) {
        logEntryOperation.getClass();
        this.operation_ = logEntryOperation;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProtoPayload(Any any) {
        any.getClass();
        this.payload_ = any;
        this.payloadCase_ = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResource(MonitoredResource monitoredResource) {
        monitoredResource.getClass();
        this.resource_ = monitoredResource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSeverity(LogSeverity logSeverity) {
        logSeverity.getClass();
        this.severity_ = logSeverity.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSeverityValue(int i7) {
        this.severity_ = i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTextPayload(String str) {
        str.getClass();
        this.payloadCase_ = 3;
        this.payload_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTextPayloadBytes(ByteString byteString) {
        byteString.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.payloadCase_ = 3;
        this.payload_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTimestamp(Timestamp timestamp) {
        timestamp.getClass();
        this.timestamp_ = timestamp;
    }

    @Override // com.google.logging.v2.LogEntryOrBuilder
    public boolean containsLabels(String str) {
        str.getClass();
        return internalGetLabels().containsKey(str);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        boolean z6 = false;
        AnonymousClass1 anonymousClass1 = null;
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new LogEntry();
            case 2:
                return DEFAULT_INSTANCE;
            case 3:
                this.labels_.makeImmutable();
                return null;
            case 4:
                return new Builder(anonymousClass1);
            case 5:
                GeneratedMessageLite.Visitor visitor = (GeneratedMessageLite.Visitor) obj;
                LogEntry logEntry = (LogEntry) obj2;
                this.logName_ = visitor.visitString(!this.logName_.isEmpty(), this.logName_, !logEntry.logName_.isEmpty(), logEntry.logName_);
                this.resource_ = (MonitoredResource) visitor.visitMessage(this.resource_, logEntry.resource_);
                this.timestamp_ = (Timestamp) visitor.visitMessage(this.timestamp_, logEntry.timestamp_);
                int i7 = this.severity_;
                boolean z7 = i7 != 0;
                int i8 = logEntry.severity_;
                this.severity_ = visitor.visitInt(z7, i7, i8 != 0, i8);
                this.insertId_ = visitor.visitString(!this.insertId_.isEmpty(), this.insertId_, !logEntry.insertId_.isEmpty(), logEntry.insertId_);
                this.httpRequest_ = (HttpRequest) visitor.visitMessage(this.httpRequest_, logEntry.httpRequest_);
                this.labels_ = visitor.visitMap(this.labels_, logEntry.internalGetLabels());
                this.operation_ = (LogEntryOperation) visitor.visitMessage(this.operation_, logEntry.operation_);
                int iOrdinal = logEntry.getPayloadCase().ordinal();
                if (iOrdinal == 0) {
                    this.payload_ = visitor.visitOneofMessage(this.payloadCase_ == 2, this.payload_, logEntry.payload_);
                } else if (iOrdinal == 1) {
                    this.payload_ = visitor.visitOneofString(this.payloadCase_ == 3, this.payload_, logEntry.payload_);
                } else if (iOrdinal == 2) {
                    this.payload_ = visitor.visitOneofMessage(this.payloadCase_ == 6, this.payload_, logEntry.payload_);
                } else if (iOrdinal == 3) {
                    visitor.visitOneofNotSet(this.payloadCase_ != 0);
                }
                if (visitor == GeneratedMessageLite.MergeFromVisitor.INSTANCE) {
                    int i9 = logEntry.payloadCase_;
                    if (i9 != 0) {
                        this.payloadCase_ = i9;
                    }
                    this.bitField0_ |= logEntry.bitField0_;
                }
                return this;
            case 6:
                CodedInputStream codedInputStream = (CodedInputStream) obj;
                ExtensionRegistryLite extensionRegistryLite = (ExtensionRegistryLite) obj2;
                while (!z6) {
                    try {
                        int tag = codedInputStream.readTag();
                        switch (tag) {
                            case 0:
                                break;
                            case 18:
                                Any.Builder builder = this.payloadCase_ == 2 ? ((Any) this.payload_).toBuilder() : null;
                                MessageLite message = codedInputStream.readMessage(Any.parser(), extensionRegistryLite);
                                this.payload_ = message;
                                if (builder != null) {
                                    builder.mergeFrom((Any) message);
                                    this.payload_ = builder.buildPartial();
                                }
                                this.payloadCase_ = 2;
                                continue;
                            case 26:
                                String stringRequireUtf8 = codedInputStream.readStringRequireUtf8();
                                this.payloadCase_ = 3;
                                this.payload_ = stringRequireUtf8;
                                continue;
                            case 34:
                                this.insertId_ = codedInputStream.readStringRequireUtf8();
                                continue;
                            case 50:
                                Struct.Builder builder2 = this.payloadCase_ == 6 ? ((Struct) this.payload_).toBuilder() : null;
                                MessageLite message2 = codedInputStream.readMessage(Struct.parser(), extensionRegistryLite);
                                this.payload_ = message2;
                                if (builder2 != null) {
                                    builder2.mergeFrom((Struct) message2);
                                    this.payload_ = builder2.buildPartial();
                                }
                                this.payloadCase_ = 6;
                                continue;
                            case 58:
                                HttpRequest httpRequest = this.httpRequest_;
                                HttpRequest.Builder builder3 = httpRequest != null ? httpRequest.toBuilder() : null;
                                HttpRequest httpRequest2 = (HttpRequest) codedInputStream.readMessage(HttpRequest.parser(), extensionRegistryLite);
                                this.httpRequest_ = httpRequest2;
                                if (builder3 != null) {
                                    builder3.mergeFrom(httpRequest2);
                                    this.httpRequest_ = builder3.buildPartial();
                                } else {
                                    continue;
                                }
                                break;
                            case 66:
                                MonitoredResource monitoredResource = this.resource_;
                                MonitoredResource.Builder builder4 = monitoredResource != null ? monitoredResource.toBuilder() : null;
                                MonitoredResource monitoredResource2 = (MonitoredResource) codedInputStream.readMessage(MonitoredResource.parser(), extensionRegistryLite);
                                this.resource_ = monitoredResource2;
                                if (builder4 != null) {
                                    builder4.mergeFrom(monitoredResource2);
                                    this.resource_ = builder4.buildPartial();
                                } else {
                                    continue;
                                }
                                break;
                            case 74:
                                Timestamp timestamp = this.timestamp_;
                                Timestamp.Builder builder5 = timestamp != null ? timestamp.toBuilder() : null;
                                Timestamp timestamp2 = (Timestamp) codedInputStream.readMessage(Timestamp.parser(), extensionRegistryLite);
                                this.timestamp_ = timestamp2;
                                if (builder5 != null) {
                                    builder5.mergeFrom(timestamp2);
                                    this.timestamp_ = builder5.buildPartial();
                                } else {
                                    continue;
                                }
                                break;
                            case 80:
                                this.severity_ = codedInputStream.readEnum();
                                continue;
                            case 90:
                                if (!this.labels_.isMutable()) {
                                    this.labels_ = this.labels_.mutableCopy();
                                }
                                LabelsDefaultEntryHolder.defaultEntry.parseInto(this.labels_, codedInputStream, extensionRegistryLite);
                                continue;
                            case 98:
                                this.logName_ = codedInputStream.readStringRequireUtf8();
                                continue;
                            case 122:
                                LogEntryOperation logEntryOperation = this.operation_;
                                LogEntryOperation.Builder builder6 = logEntryOperation != null ? logEntryOperation.toBuilder() : null;
                                LogEntryOperation logEntryOperation2 = (LogEntryOperation) codedInputStream.readMessage(LogEntryOperation.parser(), extensionRegistryLite);
                                this.operation_ = logEntryOperation2;
                                if (builder6 != null) {
                                    builder6.mergeFrom(logEntryOperation2);
                                    this.operation_ = builder6.buildPartial();
                                } else {
                                    continue;
                                }
                                break;
                            default:
                                if (!codedInputStream.skipField(tag)) {
                                    break;
                                }
                                break;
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
                    synchronized (LogEntry.class) {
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

    @Override // com.google.logging.v2.LogEntryOrBuilder
    public HttpRequest getHttpRequest() {
        HttpRequest httpRequest = this.httpRequest_;
        return httpRequest == null ? HttpRequest.getDefaultInstance() : httpRequest;
    }

    @Override // com.google.logging.v2.LogEntryOrBuilder
    public String getInsertId() {
        return this.insertId_;
    }

    @Override // com.google.logging.v2.LogEntryOrBuilder
    public ByteString getInsertIdBytes() {
        return ByteString.copyFromUtf8(this.insertId_);
    }

    @Override // com.google.logging.v2.LogEntryOrBuilder
    public Struct getJsonPayload() {
        return this.payloadCase_ == 6 ? (Struct) this.payload_ : Struct.getDefaultInstance();
    }

    @Override // com.google.logging.v2.LogEntryOrBuilder
    @Deprecated
    public Map<String, String> getLabels() {
        return getLabelsMap();
    }

    @Override // com.google.logging.v2.LogEntryOrBuilder
    public int getLabelsCount() {
        return internalGetLabels().size();
    }

    @Override // com.google.logging.v2.LogEntryOrBuilder
    public Map<String, String> getLabelsMap() {
        return Collections.unmodifiableMap(internalGetLabels());
    }

    @Override // com.google.logging.v2.LogEntryOrBuilder
    public String getLabelsOrDefault(String str, String str2) {
        str.getClass();
        MapFieldLite<String, String> mapFieldLiteInternalGetLabels = internalGetLabels();
        return mapFieldLiteInternalGetLabels.containsKey(str) ? mapFieldLiteInternalGetLabels.get(str) : str2;
    }

    @Override // com.google.logging.v2.LogEntryOrBuilder
    public String getLabelsOrThrow(String str) {
        str.getClass();
        MapFieldLite<String, String> mapFieldLiteInternalGetLabels = internalGetLabels();
        if (mapFieldLiteInternalGetLabels.containsKey(str)) {
            return mapFieldLiteInternalGetLabels.get(str);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.logging.v2.LogEntryOrBuilder
    public String getLogName() {
        return this.logName_;
    }

    @Override // com.google.logging.v2.LogEntryOrBuilder
    public ByteString getLogNameBytes() {
        return ByteString.copyFromUtf8(this.logName_);
    }

    @Override // com.google.logging.v2.LogEntryOrBuilder
    public LogEntryOperation getOperation() {
        LogEntryOperation logEntryOperation = this.operation_;
        return logEntryOperation == null ? LogEntryOperation.getDefaultInstance() : logEntryOperation;
    }

    @Override // com.google.logging.v2.LogEntryOrBuilder
    public PayloadCase getPayloadCase() {
        return PayloadCase.forNumber(this.payloadCase_);
    }

    @Override // com.google.logging.v2.LogEntryOrBuilder
    public Any getProtoPayload() {
        return this.payloadCase_ == 2 ? (Any) this.payload_ : Any.getDefaultInstance();
    }

    @Override // com.google.logging.v2.LogEntryOrBuilder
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
        int iComputeMessageSize = this.payloadCase_ == 2 ? CodedOutputStream.computeMessageSize(2, (Any) this.payload_) : 0;
        if (this.payloadCase_ == 3) {
            iComputeMessageSize += CodedOutputStream.computeStringSize(3, getTextPayload());
        }
        if (!this.insertId_.isEmpty()) {
            iComputeMessageSize += CodedOutputStream.computeStringSize(4, getInsertId());
        }
        if (this.payloadCase_ == 6) {
            iComputeMessageSize += CodedOutputStream.computeMessageSize(6, (Struct) this.payload_);
        }
        if (this.httpRequest_ != null) {
            iComputeMessageSize += CodedOutputStream.computeMessageSize(7, getHttpRequest());
        }
        if (this.resource_ != null) {
            iComputeMessageSize += CodedOutputStream.computeMessageSize(8, getResource());
        }
        if (this.timestamp_ != null) {
            iComputeMessageSize += CodedOutputStream.computeMessageSize(9, getTimestamp());
        }
        if (this.severity_ != LogSeverity.DEFAULT.getNumber()) {
            iComputeMessageSize += CodedOutputStream.computeEnumSize(10, this.severity_);
        }
        for (Map.Entry<String, String> entry : internalGetLabels().entrySet()) {
            iComputeMessageSize += LabelsDefaultEntryHolder.defaultEntry.computeMessageSize(11, entry.getKey(), entry.getValue());
        }
        if (!this.logName_.isEmpty()) {
            iComputeMessageSize += CodedOutputStream.computeStringSize(12, getLogName());
        }
        if (this.operation_ != null) {
            iComputeMessageSize += CodedOutputStream.computeMessageSize(15, getOperation());
        }
        this.memoizedSerializedSize = iComputeMessageSize;
        return iComputeMessageSize;
    }

    @Override // com.google.logging.v2.LogEntryOrBuilder
    public LogSeverity getSeverity() {
        LogSeverity logSeverityForNumber = LogSeverity.forNumber(this.severity_);
        return logSeverityForNumber == null ? LogSeverity.UNRECOGNIZED : logSeverityForNumber;
    }

    @Override // com.google.logging.v2.LogEntryOrBuilder
    public int getSeverityValue() {
        return this.severity_;
    }

    @Override // com.google.logging.v2.LogEntryOrBuilder
    public String getTextPayload() {
        return this.payloadCase_ == 3 ? (String) this.payload_ : "";
    }

    @Override // com.google.logging.v2.LogEntryOrBuilder
    public ByteString getTextPayloadBytes() {
        return ByteString.copyFromUtf8(this.payloadCase_ == 3 ? (String) this.payload_ : "");
    }

    @Override // com.google.logging.v2.LogEntryOrBuilder
    public Timestamp getTimestamp() {
        Timestamp timestamp = this.timestamp_;
        return timestamp == null ? Timestamp.getDefaultInstance() : timestamp;
    }

    @Override // com.google.logging.v2.LogEntryOrBuilder
    public boolean hasHttpRequest() {
        return this.httpRequest_ != null;
    }

    @Override // com.google.logging.v2.LogEntryOrBuilder
    public boolean hasOperation() {
        return this.operation_ != null;
    }

    @Override // com.google.logging.v2.LogEntryOrBuilder
    public boolean hasResource() {
        return this.resource_ != null;
    }

    @Override // com.google.logging.v2.LogEntryOrBuilder
    public boolean hasTimestamp() {
        return this.timestamp_ != null;
    }

    @Override // com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (this.payloadCase_ == 2) {
            codedOutputStream.writeMessage(2, (Any) this.payload_);
        }
        if (this.payloadCase_ == 3) {
            codedOutputStream.writeString(3, getTextPayload());
        }
        if (!this.insertId_.isEmpty()) {
            codedOutputStream.writeString(4, getInsertId());
        }
        if (this.payloadCase_ == 6) {
            codedOutputStream.writeMessage(6, (Struct) this.payload_);
        }
        if (this.httpRequest_ != null) {
            codedOutputStream.writeMessage(7, getHttpRequest());
        }
        if (this.resource_ != null) {
            codedOutputStream.writeMessage(8, getResource());
        }
        if (this.timestamp_ != null) {
            codedOutputStream.writeMessage(9, getTimestamp());
        }
        if (this.severity_ != LogSeverity.DEFAULT.getNumber()) {
            codedOutputStream.writeEnum(10, this.severity_);
        }
        for (Map.Entry<String, String> entry : internalGetLabels().entrySet()) {
            LabelsDefaultEntryHolder.defaultEntry.serializeTo(codedOutputStream, 11, entry.getKey(), entry.getValue());
        }
        if (!this.logName_.isEmpty()) {
            codedOutputStream.writeString(12, getLogName());
        }
        if (this.operation_ != null) {
            codedOutputStream.writeMessage(15, getOperation());
        }
    }

    public static Builder newBuilder(LogEntry logEntry) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(logEntry);
    }

    public static LogEntry parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LogEntry) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static LogEntry parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LogEntry) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static LogEntry parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (LogEntry) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHttpRequest(HttpRequest.Builder builder) {
        this.httpRequest_ = builder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOperation(LogEntryOperation.Builder builder) {
        this.operation_ = builder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResource(MonitoredResource.Builder builder) {
        this.resource_ = builder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTimestamp(Timestamp.Builder builder) {
        this.timestamp_ = builder.build();
    }

    public static LogEntry parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LogEntry) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setJsonPayload(Struct.Builder builder) {
        this.payload_ = builder.build();
        this.payloadCase_ = 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProtoPayload(Any.Builder builder) {
        this.payload_ = builder.build();
        this.payloadCase_ = 2;
    }

    public static LogEntry parseFrom(InputStream inputStream) throws IOException {
        return (LogEntry) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LogEntry parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LogEntry) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static LogEntry parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (LogEntry) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static LogEntry parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LogEntry) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
