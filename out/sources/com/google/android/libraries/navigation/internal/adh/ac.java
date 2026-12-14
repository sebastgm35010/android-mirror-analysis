package com.google.android.libraries.navigation.internal.adh;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ac {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f15036e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile int f15037f = 100;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f15038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f15039b = f15037f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f15040c = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ad f15041d;

    public static int H(int i7) {
        return (i7 >>> 1) ^ (-(i7 & 1));
    }

    public static long I(long j7) {
        return (j7 >>> 1) ^ (-(1 & j7));
    }

    public static ac J(InputStream inputStream) {
        return inputStream == null ? K(ca.f15143b) : new aa(inputStream);
    }

    public static ac K(byte[] bArr) {
        return L(bArr, 0, bArr.length);
    }

    public static ac L(byte[] bArr, int i7, int i8) {
        return M(bArr, 0, i8, false);
    }

    static ac M(byte[] bArr, int i7, int i8, boolean z6) {
        y yVar = new y(bArr, i7, i8);
        try {
            yVar.e(i8);
            return yVar;
        } catch (cc e7) {
            throw new IllegalArgumentException(e7);
        }
    }

    public abstract void A(int i7);

    public abstract boolean C() throws IOException;

    public abstract boolean D() throws IOException;

    public abstract boolean E(int i7) throws IOException;

    public abstract byte[] F() throws IOException;

    public final void N() throws IOException {
        boolean zE;
        do {
            int iM = m();
            if (iM == 0) {
                return;
            }
            int i7 = this.f15038a;
            if (i7 >= this.f15039b) {
                throw new cc("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            }
            this.f15038a = i7 + 1;
            zE = E(iM);
            this.f15038a--;
        } while (zE);
    }

    public abstract double b() throws IOException;

    public abstract float c() throws IOException;

    public abstract int d();

    public abstract int e(int i7) throws cc;

    public abstract int f() throws IOException;

    public abstract int g() throws IOException;

    public abstract int h() throws IOException;

    public abstract int j() throws IOException;

    public abstract int k() throws IOException;

    public abstract int l() throws IOException;

    public abstract int m() throws IOException;

    public abstract int n() throws IOException;

    public abstract long o() throws IOException;

    public abstract long p() throws IOException;

    public abstract long r() throws IOException;

    public abstract long t() throws IOException;

    public abstract long u() throws IOException;

    public abstract long v() throws IOException;

    public abstract x w() throws IOException;

    public abstract String x() throws IOException;

    public abstract String y() throws IOException;

    public abstract void z(int i7) throws cc;
}
