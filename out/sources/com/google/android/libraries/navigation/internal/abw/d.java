package com.google.android.libraries.navigation.internal.abw;

import com.google.android.libraries.navigation.internal.adh.bh;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.adh.es;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f11160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final bh f11161b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile dg f11162f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11163c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11164d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f11165e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte f11166g = 2;

    static {
        d dVar = new d();
        f11160a = dVar;
        bi.E(d.class, dVar);
        f11161b = bi.t(com.google.android.libraries.navigation.internal.acd.b.f11410a, dVar, dVar, null, 421707520, es.f15293k, d.class);
    }

    private d() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f11166g);
        }
        if (i8 == 2) {
            return new dk(f11160a, "\u0001\u0002\u0000\u0001\t\n\u0002\u0000\u0000\u0000\t᠌\u0000\nဇ\b", new Object[]{bc.aL, "d", b.f11154a, "e"});
        }
        if (i8 == 3) {
            return new d();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f11160a;
        }
        if (i8 != 6) {
            this.f11166g = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f11162f;
        if (bcVar == null) {
            synchronized (d.class) {
                try {
                    bcVar = f11162f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11160a);
                        f11162f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
