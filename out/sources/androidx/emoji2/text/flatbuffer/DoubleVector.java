package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class DoubleVector extends BaseVector {
    public DoubleVector __assign(int i7, ByteBuffer byteBuffer) {
        __reset(i7, 8, byteBuffer);
        return this;
    }

    public double get(int i7) {
        return this.bb.getDouble(__element(i7));
    }
}
