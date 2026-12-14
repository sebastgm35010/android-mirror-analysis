package com.google.android.libraries.navigation.internal.aeg;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class bv extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bv f17843a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile dg f17844f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17846c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17847d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte f17849g = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17848e = 1;

    static {
        bv bvVar = new bv();
        f17843a = bvVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bv.class, bvVar);
    }

    private bv() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17849g);
        }
        if (i8 == 2) {
            return new dk(f17843a, "\u0004\u0003\u0000\u0001'<\u0003\u0000\u0000\u0002'ᔄ\u0000(ᔄ\u0001<᠌\u0002", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", bf.f17803a});
        }
        if (i8 == 3) {
            return new bv();
        }
        if (i8 == 4) {
            return new bu();
        }
        if (i8 == 5) {
            return f17843a;
        }
        if (i8 != 6) {
            this.f17849g = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f17844f;
        if (bcVar == null) {
            synchronized (bv.class) {
                try {
                    bcVar = f17844f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17843a);
                        f17844f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
