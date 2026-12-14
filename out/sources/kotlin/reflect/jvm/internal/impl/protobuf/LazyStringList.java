package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public interface LazyStringList extends ProtocolStringList {
    void f(ByteString byteString);

    ByteString getByteString(int i7);

    List getUnderlyingElements();

    LazyStringList getUnmodifiableView();
}
