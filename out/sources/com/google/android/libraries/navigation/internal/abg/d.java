package com.google.android.libraries.navigation.internal.abg;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.zq.an;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f10468a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile dg f10469g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10470b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f10472d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public an f10474f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10471c = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f10473e = "";

    static {
        d dVar = new d();
        f10468a = dVar;
        bi.E(d.class, dVar);
    }

    private d() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f10468a, "\u0004\u0003\u0001\u0001\u0001\u0004\u0003\u0000\u0000\u0000\u0001ဉ\u0001\u0003<\u0000\u0004ဈ\u0000", new Object[]{"d", bc.aL, "b", "f", c.class, "e"});
        }
        if (i8 == 3) {
            return new d();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f10468a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10469g;
        if (bcVar == null) {
            synchronized (d.class) {
                try {
                    bcVar = f10469g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10468a);
                        f10469g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
