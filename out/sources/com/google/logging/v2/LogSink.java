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

/* JADX INFO: loaded from: classes5.dex */
public final class LogSink extends GeneratedMessageLite<LogSink, Builder> implements LogSinkOrBuilder {
    private static final LogSink DEFAULT_INSTANCE;
    public static final int DESTINATION_FIELD_NUMBER = 3;
    public static final int FILTER_FIELD_NUMBER = 5;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int OUTPUT_VERSION_FORMAT_FIELD_NUMBER = 6;
    private static volatile Parser<LogSink> PARSER;
    private int outputVersionFormat_;
    private String name_ = "";
    private String destination_ = "";
    private String filter_ = "";

    /* JADX INFO: renamed from: com.google.logging.v2.LogSink$1, reason: invalid class name */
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

    public static final class Builder extends GeneratedMessageLite.Builder<LogSink, Builder> implements LogSinkOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        public Builder clearDestination() {
            copyOnWrite();
            ((LogSink) this.instance).clearDestination();
            return this;
        }

        public Builder clearFilter() {
            copyOnWrite();
            ((LogSink) this.instance).clearFilter();
            return this;
        }

        public Builder clearName() {
            copyOnWrite();
            ((LogSink) this.instance).clearName();
            return this;
        }

        public Builder clearOutputVersionFormat() {
            copyOnWrite();
            ((LogSink) this.instance).clearOutputVersionFormat();
            return this;
        }

        @Override // com.google.logging.v2.LogSinkOrBuilder
        public String getDestination() {
            return ((LogSink) this.instance).getDestination();
        }

        @Override // com.google.logging.v2.LogSinkOrBuilder
        public ByteString getDestinationBytes() {
            return ((LogSink) this.instance).getDestinationBytes();
        }

        @Override // com.google.logging.v2.LogSinkOrBuilder
        public String getFilter() {
            return ((LogSink) this.instance).getFilter();
        }

        @Override // com.google.logging.v2.LogSinkOrBuilder
        public ByteString getFilterBytes() {
            return ((LogSink) this.instance).getFilterBytes();
        }

        @Override // com.google.logging.v2.LogSinkOrBuilder
        public String getName() {
            return ((LogSink) this.instance).getName();
        }

        @Override // com.google.logging.v2.LogSinkOrBuilder
        public ByteString getNameBytes() {
            return ((LogSink) this.instance).getNameBytes();
        }

        @Override // com.google.logging.v2.LogSinkOrBuilder
        public VersionFormat getOutputVersionFormat() {
            return ((LogSink) this.instance).getOutputVersionFormat();
        }

        @Override // com.google.logging.v2.LogSinkOrBuilder
        public int getOutputVersionFormatValue() {
            return ((LogSink) this.instance).getOutputVersionFormatValue();
        }

        public Builder setDestination(String str) {
            copyOnWrite();
            ((LogSink) this.instance).setDestination(str);
            return this;
        }

        public Builder setDestinationBytes(ByteString byteString) {
            copyOnWrite();
            ((LogSink) this.instance).setDestinationBytes(byteString);
            return this;
        }

        public Builder setFilter(String str) {
            copyOnWrite();
            ((LogSink) this.instance).setFilter(str);
            return this;
        }

        public Builder setFilterBytes(ByteString byteString) {
            copyOnWrite();
            ((LogSink) this.instance).setFilterBytes(byteString);
            return this;
        }

        public Builder setName(String str) {
            copyOnWrite();
            ((LogSink) this.instance).setName(str);
            return this;
        }

        public Builder setNameBytes(ByteString byteString) {
            copyOnWrite();
            ((LogSink) this.instance).setNameBytes(byteString);
            return this;
        }

        public Builder setOutputVersionFormat(VersionFormat versionFormat) {
            copyOnWrite();
            ((LogSink) this.instance).setOutputVersionFormat(versionFormat);
            return this;
        }

        public Builder setOutputVersionFormatValue(int i7) {
            copyOnWrite();
            ((LogSink) this.instance).setOutputVersionFormatValue(i7);
            return this;
        }

        private Builder() {
            super(LogSink.DEFAULT_INSTANCE);
        }
    }

    public enum VersionFormat implements Internal.EnumLite {
        VERSION_FORMAT_UNSPECIFIED(0),
        V2(1),
        V1(2),
        UNRECOGNIZED(-1);

        public static final int V1_VALUE = 2;
        public static final int V2_VALUE = 1;
        public static final int VERSION_FORMAT_UNSPECIFIED_VALUE = 0;
        private static final Internal.EnumLiteMap<VersionFormat> internalValueMap = new Internal.EnumLiteMap<VersionFormat>() { // from class: com.google.logging.v2.LogSink.VersionFormat.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public VersionFormat findValueByNumber(int i7) {
                return VersionFormat.forNumber(i7);
            }
        };
        private final int value;

        VersionFormat(int i7) {
            this.value = i7;
        }

        public static VersionFormat forNumber(int i7) {
            if (i7 == 0) {
                return VERSION_FORMAT_UNSPECIFIED;
            }
            if (i7 == 1) {
                return V2;
            }
            if (i7 != 2) {
                return null;
            }
            return V1;
        }

        public static Internal.EnumLiteMap<VersionFormat> internalGetValueMap() {
            return internalValueMap;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static VersionFormat valueOf(int i7) {
            return forNumber(i7);
        }
    }

    static {
        LogSink logSink = new LogSink();
        DEFAULT_INSTANCE = logSink;
        logSink.makeImmutable();
    }

    private LogSink() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDestination() {
        this.destination_ = getDefaultInstance().getDestination();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFilter() {
        this.filter_ = getDefaultInstance().getFilter();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOutputVersionFormat() {
        this.outputVersionFormat_ = 0;
    }

    public static LogSink getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static LogSink parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (LogSink) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LogSink parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (LogSink) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Parser<LogSink> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDestination(String str) {
        str.getClass();
        this.destination_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDestinationBytes(ByteString byteString) {
        byteString.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.destination_ = byteString.toStringUtf8();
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
    public void setName(String str) {
        str.getClass();
        this.name_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNameBytes(ByteString byteString) {
        byteString.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.name_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOutputVersionFormat(VersionFormat versionFormat) {
        versionFormat.getClass();
        this.outputVersionFormat_ = versionFormat.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOutputVersionFormatValue(int i7) {
        this.outputVersionFormat_ = i7;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        AnonymousClass1 anonymousClass1 = null;
        boolean z6 = false;
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new LogSink();
            case 2:
                return DEFAULT_INSTANCE;
            case 3:
                return null;
            case 4:
                return new Builder(anonymousClass1);
            case 5:
                GeneratedMessageLite.Visitor visitor = (GeneratedMessageLite.Visitor) obj;
                LogSink logSink = (LogSink) obj2;
                this.name_ = visitor.visitString(!this.name_.isEmpty(), this.name_, !logSink.name_.isEmpty(), logSink.name_);
                this.destination_ = visitor.visitString(!this.destination_.isEmpty(), this.destination_, !logSink.destination_.isEmpty(), logSink.destination_);
                this.filter_ = visitor.visitString(!this.filter_.isEmpty(), this.filter_, !logSink.filter_.isEmpty(), logSink.filter_);
                int i7 = this.outputVersionFormat_;
                boolean z7 = i7 != 0;
                int i8 = logSink.outputVersionFormat_;
                this.outputVersionFormat_ = visitor.visitInt(z7, i7, i8 != 0, i8);
                GeneratedMessageLite.MergeFromVisitor mergeFromVisitor = GeneratedMessageLite.MergeFromVisitor.INSTANCE;
                return this;
            case 6:
                CodedInputStream codedInputStream = (CodedInputStream) obj;
                while (!z6) {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag != 0) {
                            if (tag == 10) {
                                this.name_ = codedInputStream.readStringRequireUtf8();
                            } else if (tag == 26) {
                                this.destination_ = codedInputStream.readStringRequireUtf8();
                            } else if (tag == 42) {
                                this.filter_ = codedInputStream.readStringRequireUtf8();
                            } else if (tag == 48) {
                                this.outputVersionFormat_ = codedInputStream.readEnum();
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
                    synchronized (LogSink.class) {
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

    @Override // com.google.logging.v2.LogSinkOrBuilder
    public String getDestination() {
        return this.destination_;
    }

    @Override // com.google.logging.v2.LogSinkOrBuilder
    public ByteString getDestinationBytes() {
        return ByteString.copyFromUtf8(this.destination_);
    }

    @Override // com.google.logging.v2.LogSinkOrBuilder
    public String getFilter() {
        return this.filter_;
    }

    @Override // com.google.logging.v2.LogSinkOrBuilder
    public ByteString getFilterBytes() {
        return ByteString.copyFromUtf8(this.filter_);
    }

    @Override // com.google.logging.v2.LogSinkOrBuilder
    public String getName() {
        return this.name_;
    }

    @Override // com.google.logging.v2.LogSinkOrBuilder
    public ByteString getNameBytes() {
        return ByteString.copyFromUtf8(this.name_);
    }

    @Override // com.google.logging.v2.LogSinkOrBuilder
    public VersionFormat getOutputVersionFormat() {
        VersionFormat versionFormatForNumber = VersionFormat.forNumber(this.outputVersionFormat_);
        return versionFormatForNumber == null ? VersionFormat.UNRECOGNIZED : versionFormatForNumber;
    }

    @Override // com.google.logging.v2.LogSinkOrBuilder
    public int getOutputVersionFormatValue() {
        return this.outputVersionFormat_;
    }

    @Override // com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i7 = this.memoizedSerializedSize;
        if (i7 != -1) {
            return i7;
        }
        int iComputeStringSize = !this.name_.isEmpty() ? CodedOutputStream.computeStringSize(1, getName()) : 0;
        if (!this.destination_.isEmpty()) {
            iComputeStringSize += CodedOutputStream.computeStringSize(3, getDestination());
        }
        if (!this.filter_.isEmpty()) {
            iComputeStringSize += CodedOutputStream.computeStringSize(5, getFilter());
        }
        if (this.outputVersionFormat_ != VersionFormat.VERSION_FORMAT_UNSPECIFIED.getNumber()) {
            iComputeStringSize += CodedOutputStream.computeEnumSize(6, this.outputVersionFormat_);
        }
        this.memoizedSerializedSize = iComputeStringSize;
        return iComputeStringSize;
    }

    @Override // com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (!this.name_.isEmpty()) {
            codedOutputStream.writeString(1, getName());
        }
        if (!this.destination_.isEmpty()) {
            codedOutputStream.writeString(3, getDestination());
        }
        if (!this.filter_.isEmpty()) {
            codedOutputStream.writeString(5, getFilter());
        }
        if (this.outputVersionFormat_ != VersionFormat.VERSION_FORMAT_UNSPECIFIED.getNumber()) {
            codedOutputStream.writeEnum(6, this.outputVersionFormat_);
        }
    }

    public static Builder newBuilder(LogSink logSink) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(logSink);
    }

    public static LogSink parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LogSink) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static LogSink parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LogSink) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static LogSink parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (LogSink) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static LogSink parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LogSink) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static LogSink parseFrom(InputStream inputStream) throws IOException {
        return (LogSink) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LogSink parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LogSink) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static LogSink parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (LogSink) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static LogSink parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LogSink) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
