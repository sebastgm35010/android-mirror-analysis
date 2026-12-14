package com.umeng.analytics.pro;

/* JADX INFO: loaded from: classes7.dex */
public final class dc extends dd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f46286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f46287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f46288c;

    public dc() {
    }

    @Override // com.umeng.analytics.pro.dd
    public boolean a() {
        return true;
    }

    @Override // com.umeng.analytics.pro.dd
    public void b() throws de {
    }

    @Override // com.umeng.analytics.pro.dd
    public void c() {
    }

    public void e() {
        this.f46286a = null;
    }

    @Override // com.umeng.analytics.pro.dd
    public byte[] f() {
        return this.f46286a;
    }

    @Override // com.umeng.analytics.pro.dd
    public int g() {
        return this.f46287b;
    }

    @Override // com.umeng.analytics.pro.dd
    public int h() {
        return this.f46288c - this.f46287b;
    }

    public dc(byte[] bArr) {
        a(bArr);
    }

    public void a(byte[] bArr) {
        c(bArr, 0, bArr.length);
    }

    @Override // com.umeng.analytics.pro.dd
    public void b(byte[] bArr, int i7, int i8) throws de {
        throw new UnsupportedOperationException("No writing allowed!");
    }

    public void c(byte[] bArr, int i7, int i8) {
        this.f46286a = bArr;
        this.f46287b = i7;
        this.f46288c = i7 + i8;
    }

    @Override // com.umeng.analytics.pro.dd
    public int a(byte[] bArr, int i7, int i8) throws de {
        int iH = h();
        if (i8 > iH) {
            i8 = iH;
        }
        if (i8 > 0) {
            System.arraycopy(this.f46286a, this.f46287b, bArr, i7, i8);
            a(i8);
        }
        return i8;
    }

    public dc(byte[] bArr, int i7, int i8) {
        c(bArr, i7, i8);
    }

    @Override // com.umeng.analytics.pro.dd
    public void a(int i7) {
        this.f46287b += i7;
    }
}
