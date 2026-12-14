package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class LongVector extends BaseVector {
    public LongVector __assign(int i7, ByteBuffer byteBuffer) {
        __reset(i7, 8, byteBuffer);
        return this;
    }

    public long get(int i7) {
        return this.bb.getLong(__element(i7));
    }
}
