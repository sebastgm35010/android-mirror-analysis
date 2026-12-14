package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class BooleanVector extends BaseVector {
    public BooleanVector __assign(int i7, ByteBuffer byteBuffer) {
        __reset(i7, 1, byteBuffer);
        return this;
    }

    public boolean get(int i7) {
        return this.bb.get(__element(i7)) != 0;
    }
}
