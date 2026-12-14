package com.google.android.libraries.navigation.internal.aay;

import com.google.android.libraries.navigation.internal.adh.bh;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.adh.es;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f8404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final bh f8405b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f8406d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f8408e = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public bz f8407c = dj.f15216a;

    static {
        b bVar = new b();
        f8404a = bVar;
        bi.E(b.class, bVar);
        f8405b = bi.t(com.google.android.libraries.navigation.internal.acd.b.f11410a, bVar, bVar, null, 512761271, es.f15293k, b.class);
    }

    private b() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f8408e);
        }
        if (i8 == 2) {
            return new dk(f8404a, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001Л", new Object[]{bc.aL, com.google.android.libraries.navigation.internal.zw.b.class});
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f8404a;
        }
        if (i8 != 6) {
            this.f8408e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f8406d;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f8406d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f8404a);
                        f8406d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
