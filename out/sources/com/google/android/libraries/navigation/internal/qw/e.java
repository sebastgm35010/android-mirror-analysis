package com.google.android.libraries.navigation.internal.qw;

import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f33913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f33914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f33915c = true;

    public e() {
        ar.b(true, "Invalid length");
        byte[] bArr = new byte[0];
        this.f33913a = bArr;
        b(bArr.length);
    }

    public final synchronized int a() {
        return this.f33914b;
    }

    public final synchronized void b(int i7) {
        ar.b(true, "Invalid length");
        ar.l(this.f33915c, "GrowableByteArray has not been released");
        this.f33915c = false;
        this.f33914b = i7;
        if (i7 > this.f33913a.length) {
            this.f33913a = new byte[i7];
        }
    }

    public final synchronized void c() {
        this.f33915c = true;
    }

    public final synchronized void d(int i7) {
        ar.b(i7 >= 0, "Invalid length");
        byte[] bArr = this.f33913a;
        if (bArr.length >= i7) {
            this.f33914b = i7;
            return;
        }
        byte[] bArr2 = new byte[i7];
        System.arraycopy(bArr, 0, bArr2, 0, Math.min(this.f33914b, i7));
        this.f33914b = i7;
        this.f33913a = bArr2;
    }

    public final synchronized byte[] e() {
        ar.l(!this.f33915c, "GrowableByteArray has been released");
        return this.f33913a;
    }
}
