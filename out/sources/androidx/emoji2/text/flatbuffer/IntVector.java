package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class IntVector extends BaseVector {
    public IntVector __assign(int i7, ByteBuffer byteBuffer) {
        __reset(i7, 4, byteBuffer);
        return this;
    }

    public int get(int i7) {
        return this.bb.getInt(__element(i7));
    }

    public long getAsUnsigned(int i7) {
        return ((long) get(i7)) & 4294967295L;
    }
}
