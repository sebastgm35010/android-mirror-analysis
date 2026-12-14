package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class UnionVector extends BaseVector {
    public UnionVector __assign(int i7, int i8, ByteBuffer byteBuffer) {
        __reset(i7, i8, byteBuffer);
        return this;
    }

    public Table get(Table table, int i7) {
        return Table.__union(table, __element(i7), this.bb);
    }
}
