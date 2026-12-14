package com.huawei.hms.scankit.aiscan.common;

/* JADX INFO: loaded from: classes5.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f43773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f43774b;

    protected m(int i7, int i8) {
        this.f43773a = i7;
        this.f43774b = i8;
    }

    public final int a() {
        return this.f43774b;
    }

    public abstract m a(int i7, int i8, int i9, int i10);

    public abstract byte[] a(int i7, byte[] bArr);

    public abstract m b(int i7, int i8, int i9, int i10);

    public abstract byte[] b();

    public final int c() {
        return this.f43773a;
    }

    public final String toString() {
        char c7;
        int i7 = this.f43773a;
        byte[] bArrA = new byte[i7];
        StringBuilder sb = new StringBuilder(this.f43774b * (i7 + 1));
        for (int i8 = 0; i8 < this.f43774b; i8++) {
            bArrA = a(i8, bArrA);
            for (int i9 = 0; i9 < this.f43773a; i9++) {
                int i10 = bArrA[i9] & 255;
                if (i10 < 64) {
                    c7 = '#';
                } else if (i10 < 128) {
                    c7 = '+';
                } else {
                    c7 = i10 < 192 ? '.' : ' ';
                }
                sb.append(c7);
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
