package com.google.android.libraries.navigation.internal.acr;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f14605a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile dg f14606h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14607b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f14611f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f14608c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f14609d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f14610e = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public bz f14612g = dj.f15216a;

    static {
        f fVar = new f();
        f14605a = fVar;
        bi.E(f.class, fVar);
    }

    private f() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f14605a, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004င\u0003\u0005\u001b", new Object[]{"b", bc.aL, "d", "e", "f", "g", e.class});
        }
        if (i8 == 3) {
            return new f();
        }
        if (i8 == 4) {
            return new c();
        }
        if (i8 == 5) {
            return f14605a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f14606h;
        if (bcVar == null) {
            synchronized (f.class) {
                try {
                    bcVar = f14606h;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14605a);
                        f14606h = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
