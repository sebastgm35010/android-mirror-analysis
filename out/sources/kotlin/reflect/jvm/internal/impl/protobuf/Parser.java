package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public interface Parser<MessageType> {
    Object a(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite);

    Object b(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite);

    Object c(ByteString byteString, ExtensionRegistryLite extensionRegistryLite);

    Object d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite);
}
