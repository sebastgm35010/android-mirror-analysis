package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class ShortVector extends BaseVector {
    public ShortVector __assign(int i7, ByteBuffer byteBuffer) {
        __reset(i7, 2, byteBuffer);
        return this;
    }

    public short get(int i7) {
        return this.bb.getShort(__element(i7));
    }

    public int getAsUnsigned(int i7) {
        return get(i7) & 65535;
    }
}
