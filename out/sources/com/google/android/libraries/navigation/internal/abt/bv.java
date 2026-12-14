package com.google.android.libraries.navigation.internal.abt;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class bv extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bv f11027a;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static volatile dg f11028k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public bt f11030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public bt f11031d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public bt f11032e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public bt f11033f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f11034g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public bt f11035h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public bt f11036i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f11037j;

    static {
        bv bvVar = new bv();
        f11027a = bvVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bv.class, bvVar);
    }

    private bv() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f11027a, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005ခ\u0004\u0006ဉ\u0005\u0007ဉ\u0006\bင\u0007", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f", "g", com.umeng.analytics.pro.bc.aM, com.umeng.analytics.pro.bc.aI, "j"});
        }
        if (i8 == 3) {
            return new bv();
        }
        if (i8 == 4) {
            return new bu();
        }
        if (i8 == 5) {
            return f11027a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11028k;
        if (bcVar == null) {
            synchronized (bv.class) {
                try {
                    bcVar = f11028k;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11027a);
                        f11028k = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
