package com.google.android.libraries.navigation.internal.abt;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f11069a;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile dg f11070i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f11072c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f11073d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f11074e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f11075f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f11076g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public bk f11077h;

    static {
        h hVar = new h();
        f11069a = hVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(h.class, hVar);
    }

    private h() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f11069a, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဂ\u0000\u0002ခ\u0001\u0003ခ\u0002\u0004ခ\u0003\u0005ဇ\u0004\u0006ဉ\u0005", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f", "g", com.umeng.analytics.pro.bc.aM});
        }
        if (i8 == 3) {
            return new h();
        }
        if (i8 == 4) {
            return new g();
        }
        if (i8 == 5) {
            return f11069a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11070i;
        if (bcVar == null) {
            synchronized (h.class) {
                try {
                    bcVar = f11070i;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11069a);
                        f11070i = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
