package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class FloatVector extends BaseVector {
    public FloatVector __assign(int i7, ByteBuffer byteBuffer) {
        __reset(i7, 4, byteBuffer);
        return this;
    }

    public float get(int i7) {
        return this.bb.getFloat(__element(i7));
    }
}
