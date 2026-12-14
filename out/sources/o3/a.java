package o3;

/* JADX INFO: loaded from: classes7.dex */
class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static boolean f59093c = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte f59094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f59095b;

    a(byte b7, byte[] bArr) {
        this.f59094a = b7;
        this.f59095b = bArr;
    }

    public static int a(int i7) {
        return i7 < 0 ? i7 & 255 : i7;
    }

    static a b(byte b7, byte[] bArr) {
        if (f59093c) {
            bArr = t3.c.b(bArr);
        }
        byte length = (byte) (bArr.length + 4);
        int iA = a(length);
        byte[] bArr2 = new byte[iA + 1];
        bArr2[0] = 36;
        bArr2[1] = b7;
        bArr2[2] = length;
        if (bArr.length > 0) {
            System.arraycopy(bArr, 0, bArr2, 3, bArr.length);
        }
        bArr2[iA - 1] = e((byte) 36, b7, iA, bArr);
        bArr2[iA] = 10;
        return new a(b7, bArr2);
    }

    static byte e(byte b7, byte b8, int i7, byte[] bArr) {
        int iA = (a(b7) ^ a(b8)) ^ a(i7);
        if (bArr.length > 0) {
            for (byte b9 : bArr) {
                iA ^= a(a(b9));
            }
        }
        return (byte) iA;
    }

    byte c() {
        return this.f59094a;
    }

    byte[] d() {
        return this.f59095b;
    }
}
