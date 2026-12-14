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
public final class DeleteSinkRequest extends GeneratedMessageLite<DeleteSinkRequest, Builder> implements DeleteSinkRequestOrBuilder {
    private static final DeleteSinkRequest DEFAULT_INSTANCE;
    private static volatile Parser<DeleteSinkRequest> PARSER = null;
    public static final int SINK_NAME_FIELD_NUMBER = 1;
    private String sinkName_ = "";

    /* JADX INFO: renamed from: com.google.logging.v2.DeleteSinkRequest$1, reason: invalid class name */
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

    public static final class Builder extends GeneratedMessageLite.Builder<DeleteSinkRequest, Builder> implements DeleteSinkRequestOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        public Builder clearSinkName() {
            copyOnWrite();
            ((DeleteSinkRequest) this.instance).clearSinkName();
            return this;
        }

        @Override // com.google.logging.v2.DeleteSinkRequestOrBuilder
        public String getSinkName() {
            return ((DeleteSinkRequest) this.instance).getSinkName();
        }

        @Override // com.google.logging.v2.DeleteSinkRequestOrBuilder
        public ByteString getSinkNameBytes() {
            return ((DeleteSinkRequest) this.instance).getSinkNameBytes();
        }

        public Builder setSinkName(String str) {
            copyOnWrite();
            ((DeleteSinkRequest) this.instance).setSinkName(str);
            return this;
        }

        public Builder setSinkNameBytes(ByteString byteString) {
            copyOnWrite();
            ((DeleteSinkRequest) this.instance).setSinkNameBytes(byteString);
            return this;
        }

        private Builder() {
            super(DeleteSinkRequest.DEFAULT_INSTANCE);
        }
    }

    static {
        DeleteSinkRequest deleteSinkRequest = new DeleteSinkRequest();
        DEFAULT_INSTANCE = deleteSinkRequest;
        deleteSinkRequest.makeImmutable();
    }

    private DeleteSinkRequest() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSinkName() {
        this.sinkName_ = getDefaultInstance().getSinkName();
    }

    public static DeleteSinkRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static DeleteSinkRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DeleteSinkRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DeleteSinkRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DeleteSinkRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Parser<DeleteSinkRequest> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSinkName(String str) {
        str.getClass();
        this.sinkName_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSinkNameBytes(ByteString byteString) {
        byteString.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.sinkName_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        AnonymousClass1 anonymousClass1 = null;
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new DeleteSinkRequest();
            case 2:
                return DEFAULT_INSTANCE;
            case 3:
                return null;
            case 4:
                return new Builder(anonymousClass1);
            case 5:
                DeleteSinkRequest deleteSinkRequest = (DeleteSinkRequest) obj2;
                this.sinkName_ = ((GeneratedMessageLite.Visitor) obj).visitString(!this.sinkName_.isEmpty(), this.sinkName_, true ^ deleteSinkRequest.sinkName_.isEmpty(), deleteSinkRequest.sinkName_);
                GeneratedMessageLite.MergeFromVisitor mergeFromVisitor = GeneratedMessageLite.MergeFromVisitor.INSTANCE;
                return this;
            case 6:
                CodedInputStream codedInputStream = (CodedInputStream) obj;
                boolean z6 = false;
                while (!z6) {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag != 0) {
                            if (tag == 10) {
                                this.sinkName_ = codedInputStream.readStringRequireUtf8();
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
                    synchronized (DeleteSinkRequest.class) {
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

    @Override // com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i7 = this.memoizedSerializedSize;
        if (i7 != -1) {
            return i7;
        }
        int iComputeStringSize = !this.sinkName_.isEmpty() ? CodedOutputStream.computeStringSize(1, getSinkName()) : 0;
        this.memoizedSerializedSize = iComputeStringSize;
        return iComputeStringSize;
    }

    @Override // com.google.logging.v2.DeleteSinkRequestOrBuilder
    public String getSinkName() {
        return this.sinkName_;
    }

    @Override // com.google.logging.v2.DeleteSinkRequestOrBuilder
    public ByteString getSinkNameBytes() {
        return ByteString.copyFromUtf8(this.sinkName_);
    }

    @Override // com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (this.sinkName_.isEmpty()) {
            return;
        }
        codedOutputStream.writeString(1, getSinkName());
    }

    public static Builder newBuilder(DeleteSinkRequest deleteSinkRequest) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(deleteSinkRequest);
    }

    public static DeleteSinkRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DeleteSinkRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DeleteSinkRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DeleteSinkRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static DeleteSinkRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DeleteSinkRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DeleteSinkRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DeleteSinkRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static DeleteSinkRequest parseFrom(InputStream inputStream) throws IOException {
        return (DeleteSinkRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DeleteSinkRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DeleteSinkRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DeleteSinkRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DeleteSinkRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static DeleteSinkRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DeleteSinkRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
