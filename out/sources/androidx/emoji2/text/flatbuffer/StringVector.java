package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class StringVector extends BaseVector {
    private Utf8 utf8 = Utf8.getDefault();

    public StringVector __assign(int i7, int i8, ByteBuffer byteBuffer) {
        __reset(i7, i8, byteBuffer);
        return this;
    }

    public String get(int i7) {
        return Table.__string(__element(i7), this.bb, this.utf8);
    }
}
