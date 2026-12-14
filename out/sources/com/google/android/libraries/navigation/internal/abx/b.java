package com.google.android.libraries.navigation.internal.abx;

import com.google.android.libraries.navigation.internal.adh.bh;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.adh.es;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f11167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final bh f11168b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile dg f11169f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11170c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f11171d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f11172e;

    static {
        b bVar = new b();
        f11167a = bVar;
        bi.E(b.class, bVar);
        f11168b = bi.t(com.google.android.libraries.navigation.internal.acd.b.f11410a, bVar, bVar, null, 462018071, es.f15293k, b.class);
    }

    private b() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f11167a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001", new Object[]{bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f11167a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11169f;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f11169f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11167a);
                        f11169f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
