package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.io.InputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractParser<MessageType extends MessageLite> implements Parser<MessageType> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ExtensionRegistryLite f51488a = ExtensionRegistryLite.c();

    private MessageLite e(MessageLite messageLite) throws InvalidProtocolBufferException {
        if (messageLite == null || messageLite.isInitialized()) {
            return messageLite;
        }
        throw f(messageLite).f().n(messageLite);
    }

    private UninitializedMessageException f(MessageLite messageLite) {
        return messageLite instanceof AbstractMessageLite ? ((AbstractMessageLite) messageLite).f() : new UninitializedMessageException(messageLite);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public MessageLite a(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return e(j(inputStream, extensionRegistryLite));
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public MessageLite b(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return e(k(inputStream, extensionRegistryLite));
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public MessageLite c(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return e(l(byteString, extensionRegistryLite));
    }

    public MessageLite j(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        try {
            int i7 = inputStream.read();
            if (i7 == -1) {
                return null;
            }
            return k(new AbstractMessageLite.Builder.a(inputStream, CodedInputStream.B(i7, inputStream)), extensionRegistryLite);
        } catch (IOException e7) {
            throw new InvalidProtocolBufferException(e7.getMessage());
        }
    }

    public MessageLite k(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        CodedInputStream codedInputStreamG = CodedInputStream.g(inputStream);
        MessageLite messageLite = (MessageLite) d(codedInputStreamG, extensionRegistryLite);
        try {
            codedInputStreamG.a(0);
            return messageLite;
        } catch (InvalidProtocolBufferException e7) {
            throw e7.n(messageLite);
        }
    }

    public MessageLite l(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        CodedInputStream codedInputStreamC = byteString.C();
        MessageLite messageLite = (MessageLite) d(codedInputStreamC, extensionRegistryLite);
        try {
            codedInputStreamC.a(0);
            return messageLite;
        } catch (InvalidProtocolBufferException e7) {
            throw e7.n(messageLite);
        }
    }
}
