package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
interface Schema<T> {
    boolean equals(T t6, T t7);

    int getSerializedSize(T t6);

    int hashCode(T t6);

    boolean isInitialized(T t6);

    void makeImmutable(T t6);

    void mergeFrom(T t6, Reader reader, ExtensionRegistryLite extensionRegistryLite) throws IOException;

    void mergeFrom(T t6, T t7);

    void mergeFrom(T t6, byte[] bArr, int i7, int i8, ArrayDecoders.Registers registers) throws IOException;

    T newInstance();

    void writeTo(T t6, Writer writer) throws IOException;
}
