package com.google.android.libraries.navigation.internal.yc;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
final class li extends lh {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    transient long[] f40135i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private transient int f40136j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private transient int f40137k;

    li() {
        this(null);
    }

    private final int s(int i7) {
        return (int) (this.f40135i[i7] >>> 32);
    }

    private final int t(int i7) {
        return (int) this.f40135i[i7];
    }

    private final void u(int i7, int i8) {
        if (i7 == -2) {
            this.f40136j = i8;
            i7 = -2;
        } else {
            long[] jArr = this.f40135i;
            jArr[i7] = (jArr[i7] & (-4294967296L)) | (((long) i8) & 4294967295L);
        }
        if (i8 == -2) {
            this.f40137k = i7;
        } else {
            long[] jArr2 = this.f40135i;
            jArr2[i8] = (4294967295L & jArr2[i8]) | (((long) i7) << 32);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.yc.lh
    public final int a() {
        int i7 = this.f40136j;
        if (i7 == -2) {
            return -1;
        }
        return i7;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.lh
    public final int f(int i7) {
        int iT = t(i7);
        if (iT == -2) {
            return -1;
        }
        return iT;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.lh
    public final int g(int i7, int i8) {
        return i7 == this.f40129c ? i8 : i7;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.lh
    public final void l() {
        super.l();
        this.f40136j = -2;
        this.f40137k = -2;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.lh
    public final void m(int i7, Object obj, int i8, int i9) {
        super.m(i7, obj, i8, i9);
        u(this.f40137k, i7);
        u(i7, -2);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.lh
    public final void n(int i7) {
        int i8 = this.f40129c - 1;
        u(s(i7), t(i7));
        if (i7 < i8) {
            u(s(i8), i7);
            u(i7, t(i8));
        }
        super.n(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.lh
    public final void o(int i7) {
        super.o(i7);
        long[] jArr = this.f40135i;
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, i7);
        this.f40135i = jArrCopyOf;
        Arrays.fill(jArrCopyOf, length, i7, -1L);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.lh
    public final void r() {
        super.r();
        this.f40136j = -2;
        this.f40137k = -2;
        long[] jArr = new long[3];
        this.f40135i = jArr;
        Arrays.fill(jArr, -1L);
    }

    public li(byte[] bArr) {
        super(null);
    }
}
