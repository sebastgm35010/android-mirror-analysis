package com.google.android.libraries.navigation.internal.yc;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class cc extends by {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    transient long[] f39786g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private transient int f39787h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private transient int f39788i;

    public cc() {
        super(3);
    }

    private final void A(int i7, long j7) {
        C()[i7] = j7;
    }

    private final void B(int i7, int i8) {
        if (i7 == -2) {
            this.f39787h = i8;
            i7 = -2;
        } else {
            A(i7, (z(i7) & (-4294967296L)) | (((long) (i8 + 1)) & 4294967295L));
        }
        if (i8 == -2) {
            this.f39788i = i7;
        } else {
            A(i8, (4294967295L & z(i8)) | (((long) (i7 + 1)) << 32));
        }
    }

    private final long[] C() {
        long[] jArr = this.f39786g;
        Objects.requireNonNull(jArr);
        return jArr;
    }

    private final int y(int i7) {
        return ((int) (z(i7) >>> 32)) - 1;
    }

    private final long z(int i7) {
        return C()[i7];
    }

    @Override // com.google.android.libraries.navigation.internal.yc.by
    public final int a(int i7, int i8) {
        return i7 >= size() ? i8 : i7;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.by
    public final int b() {
        int iB = super.b();
        this.f39786g = new long[iB];
        return iB;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.by
    public final int c() {
        return this.f39787h;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.by, java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (u()) {
            return;
        }
        this.f39787h = -2;
        this.f39788i = -2;
        long[] jArr = this.f39786g;
        if (jArr != null) {
            Arrays.fill(jArr, 0, size(), 0L);
        }
        super.clear();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.by
    public final int d(int i7) {
        return ((int) z(i7)) - 1;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.by
    public final Map l() {
        Map mapL = super.l();
        this.f39786g = null;
        return mapL;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.by
    public final Map m(int i7) {
        return new LinkedHashMap(i7, 1.0f, false);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.by
    public final void p(int i7) {
        super.p(i7);
        this.f39787h = -2;
        this.f39788i = -2;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.by
    public final void q(int i7, Object obj, Object obj2, int i8, int i9) {
        super.q(i7, obj, obj2, i8, i9);
        B(this.f39788i, i7);
        B(i7, -2);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.by
    public final void r(int i7, int i8) {
        int size = size() - 1;
        super.r(i7, i8);
        B(y(i7), d(i7));
        if (i7 < size) {
            B(y(size), i7);
            B(i7, d(size));
        }
        A(size, 0L);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.by
    public final void s(int i7) {
        super.s(i7);
        this.f39786g = Arrays.copyOf(C(), i7);
    }
}
