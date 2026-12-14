package com.google.android.libraries.navigation.internal.yc;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
class lh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    transient Object[] f40127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    transient int[] f40128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    transient int f40129c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    transient int f40130d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient int[] f40131e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    transient long[] f40132f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public transient float f40133g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient int f40134h;

    lh() {
        r();
    }

    public static int b(long j7) {
        return (int) (j7 >>> 32);
    }

    public static long j(long j7, int i7) {
        return (j7 & (-4294967296L)) | (((long) i7) & 4294967295L);
    }

    public static int[] q(int i7) {
        int[] iArr = new int[i7];
        Arrays.fill(iArr, -1);
        return iArr;
    }

    public int a() {
        return this.f40129c == 0 ? -1 : 0;
    }

    final int c(int i7) {
        com.google.android.libraries.navigation.internal.ya.ar.p(i7, this.f40129c);
        return this.f40128b[i7];
    }

    public final int d() {
        return this.f40131e.length - 1;
    }

    final int e(Object obj) {
        int iB = ed.b(obj);
        int i7 = this.f40131e[d() & iB];
        while (i7 != -1) {
            long j7 = this.f40132f[i7];
            if (b(j7) == iB && com.google.android.libraries.navigation.internal.ya.am.a(obj, this.f40127a[i7])) {
                return i7;
            }
            i7 = (int) j7;
        }
        return -1;
    }

    public int f(int i7) {
        int i8 = i7 + 1;
        if (i8 < this.f40129c) {
            return i8;
        }
        return -1;
    }

    public int g(int i7, int i8) {
        return i7 - 1;
    }

    public final int h(Object obj, int i7) {
        int iD = d() & i7;
        int i8 = this.f40131e[iD];
        if (i8 == -1) {
            return 0;
        }
        int i9 = -1;
        while (true) {
            if (b(this.f40132f[i8]) == i7 && com.google.android.libraries.navigation.internal.ya.am.a(obj, this.f40127a[i8])) {
                int i10 = this.f40128b[i8];
                if (i9 == -1) {
                    this.f40131e[iD] = (int) this.f40132f[i8];
                } else {
                    long[] jArr = this.f40132f;
                    jArr[i9] = j(jArr[i9], (int) jArr[i8]);
                }
                n(i8);
                this.f40129c--;
                this.f40130d++;
                return i10;
            }
            int i11 = (int) this.f40132f[i8];
            if (i11 == -1) {
                return 0;
            }
            i9 = i8;
            i8 = i11;
        }
    }

    final int i(int i7) {
        return h(this.f40127a[i7], b(this.f40132f[i7]));
    }

    final Object k(int i7) {
        com.google.android.libraries.navigation.internal.ya.ar.p(i7, this.f40129c);
        return this.f40127a[i7];
    }

    public void l() {
        this.f40130d++;
        Arrays.fill(this.f40127a, 0, this.f40129c, (Object) null);
        Arrays.fill(this.f40128b, 0, this.f40129c, 0);
        Arrays.fill(this.f40131e, -1);
        Arrays.fill(this.f40132f, -1L);
        this.f40129c = 0;
    }

    public void m(int i7, Object obj, int i8, int i9) {
        this.f40132f[i7] = (((long) i9) << 32) | 4294967295L;
        this.f40127a[i7] = obj;
        this.f40128b[i7] = i8;
    }

    public void n(int i7) {
        int i8 = this.f40129c - 1;
        if (i7 >= i8) {
            this.f40127a[i7] = null;
            this.f40128b[i7] = 0;
            this.f40132f[i7] = -1;
            return;
        }
        Object[] objArr = this.f40127a;
        objArr[i7] = objArr[i8];
        int[] iArr = this.f40128b;
        iArr[i7] = iArr[i8];
        objArr[i8] = null;
        iArr[i8] = 0;
        long[] jArr = this.f40132f;
        long j7 = jArr[i8];
        jArr[i7] = j7;
        jArr[i8] = -1;
        int iB = b(j7) & d();
        int[] iArr2 = this.f40131e;
        int i9 = iArr2[iB];
        if (i9 == i8) {
            iArr2[iB] = i7;
            return;
        }
        while (true) {
            long[] jArr2 = this.f40132f;
            long j8 = jArr2[i9];
            int i10 = (int) j8;
            if (i10 == i8) {
                jArr2[i9] = j(j8, i7);
                return;
            }
            i9 = i10;
        }
    }

    public void o(int i7) {
        this.f40127a = Arrays.copyOf(this.f40127a, i7);
        this.f40128b = Arrays.copyOf(this.f40128b, i7);
        long[] jArr = this.f40132f;
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, i7);
        if (i7 > length) {
            Arrays.fill(jArrCopyOf, length, i7, -1L);
        }
        this.f40132f = jArrCopyOf;
    }

    final void p(int i7, int i8) {
        com.google.android.libraries.navigation.internal.ya.ar.p(i7, this.f40129c);
        this.f40128b[i7] = i8;
    }

    public void r() {
        com.google.android.libraries.navigation.internal.ya.ar.b(true, "Initial capacity must be non-negative");
        com.google.android.libraries.navigation.internal.ya.ar.b(true, "Illegal load factor");
        int iC = ed.c(3);
        this.f40131e = q(iC);
        this.f40133g = 1.0f;
        this.f40127a = new Object[3];
        this.f40128b = new int[3];
        long[] jArr = new long[3];
        Arrays.fill(jArr, -1L);
        this.f40132f = jArr;
        this.f40134h = Math.max(1, iC);
    }

    public lh(byte[] bArr) {
        r();
    }
}
