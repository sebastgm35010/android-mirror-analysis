package net.easyconn.carman.sdk_communication;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes8.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ByteBuffer f56996a;

    public j(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("data is null！");
        }
        if (bArr.length >= 16) {
            this.f56996a = ByteBuffer.wrap(bArr, 0, 16).order(ByteOrder.LITTLE_ENDIAN);
            return;
        }
        throw new IndexOutOfBoundsException("data size is not enough！" + bArr.length);
    }

    public int a() {
        return this.f56996a.getInt(0);
    }

    public int b() {
        return this.f56996a.getInt(12);
    }

    public int c() {
        return this.f56996a.getInt(8);
    }

    public void d(int i7) {
        this.f56996a.putInt(0, i7);
    }

    public void e(int i7) {
        this.f56996a.putInt(8, i7);
    }
}
