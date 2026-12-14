package com.umeng.analytics.pro;

/* JADX INFO: loaded from: classes7.dex */
public abstract class dd {
    public abstract int a(byte[] bArr, int i7, int i8) throws de;

    public void a(int i7) {
    }

    public abstract boolean a();

    public abstract void b() throws de;

    public void b(byte[] bArr) throws de {
        b(bArr, 0, bArr.length);
    }

    public abstract void b(byte[] bArr, int i7, int i8) throws de;

    public abstract void c();

    public void d() throws de {
    }

    public byte[] f() {
        return null;
    }

    public int g() {
        return 0;
    }

    public int h() {
        return -1;
    }

    public boolean i() {
        return a();
    }

    public int d(byte[] bArr, int i7, int i8) throws de {
        int i9 = 0;
        while (i9 < i8) {
            int iA = a(bArr, i7 + i9, i8 - i9);
            if (iA <= 0) {
                throw new de("Cannot read. Remote side has closed. Tried to read " + i8 + " bytes, but only got " + i9 + " bytes. (This is often indicative of an internal error on the server side. Please check your server logs.)");
            }
            i9 += iA;
        }
        return i9;
    }
}
