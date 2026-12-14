package o1;

import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f59089c = "a";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f59090d = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f59091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f59092b;

    private void c() {
        this.f59091a = new byte[255];
        this.f59092b = 0;
    }

    public static void g(boolean z6) {
        f59090d = z6;
    }

    protected void a() {
        b(false);
    }

    protected void b(boolean z6) {
        int i7;
        int i8 = 1;
        this.f59091a[2] = (byte) (this.f59092b + 1);
        byte b7 = 36;
        while (true) {
            i7 = this.f59092b;
            if (i8 >= i7) {
                break;
            }
            b7 = (byte) (b7 ^ this.f59091a[i8]);
            i8++;
        }
        byte[] bArr = this.f59091a;
        bArr[i7] = b7;
        this.f59092b = i7 + 2;
        bArr[i7 + 1] = 10;
        if (z6) {
            return;
        }
        f();
    }

    void d(byte b7) {
        c();
        byte[] bArr = this.f59091a;
        int i7 = this.f59092b;
        bArr[i7] = 36;
        bArr[i7 + 1] = b7;
        this.f59092b = i7 + 3;
        bArr[i7 + 2] = 0;
    }

    void e(long j7) {
        int i7 = this.f59092b;
        if (i7 + 8 > 250) {
            throw new IllegalArgumentException(String.format("%s::packLong(%d): 包大小超出限制", f59089c, Long.valueOf(j7)));
        }
        if (f59090d) {
            byte[] bArr = this.f59091a;
            bArr[i7] = (byte) (j7 >> 56);
            bArr[i7 + 1] = (byte) ((j7 >> 48) & 255);
            bArr[i7 + 2] = (byte) ((j7 >> 40) & 255);
            bArr[i7 + 3] = (byte) ((j7 >> 32) & 255);
            bArr[i7 + 4] = (byte) ((j7 >> 24) & 255);
            bArr[i7 + 5] = (byte) ((j7 >> 16) & 255);
            bArr[i7 + 6] = (byte) ((j7 >> 8) & 255);
            this.f59092b = i7 + 8;
            bArr[i7 + 7] = (byte) (j7 & 255);
            return;
        }
        byte[] bArr2 = this.f59091a;
        bArr2[i7] = (byte) (j7 & 255);
        bArr2[i7 + 1] = (byte) ((j7 >> 8) & 255);
        bArr2[i7 + 2] = (byte) ((j7 >> 16) & 255);
        bArr2[i7 + 3] = (byte) ((j7 >> 24) & 255);
        bArr2[i7 + 4] = (byte) ((j7 >> 32) & 255);
        bArr2[i7 + 5] = (byte) ((j7 >> 40) & 255);
        bArr2[i7 + 6] = (byte) ((j7 >> 48) & 255);
        this.f59092b = i7 + 8;
        bArr2[i7 + 7] = (byte) (j7 >> 56);
    }

    public synchronized void f() {
        try {
            if (k1.b.c0().j0()) {
                L.v(f59089c, "sendPacket: " + toString());
            }
            int i7 = this.f59092b;
            byte[] bArr = new byte[i7];
            System.arraycopy(this.f59091a, 0, bArr, 0, i7);
            k1.b.c0().u0(bArr);
        } catch (Throwable th) {
            throw th;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("size=%02X, command=%02X, packet=", Integer.valueOf(this.f59092b), Byte.valueOf(this.f59091a[1])));
        for (int i7 = 0; i7 < this.f59092b; i7++) {
            if (i7 > 0) {
                sb.append(",");
            }
            sb.append(String.format("%02X", Byte.valueOf(this.f59091a[i7])));
        }
        return sb.toString();
    }
}
