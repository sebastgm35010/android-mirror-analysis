package com.google.android.libraries.navigation.internal.aeg;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class n extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f18059a;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile dg f18060i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f18061b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18062c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f18063d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f18064e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f18066g;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bq f18065f = com.google.android.libraries.navigation.internal.adh.bj.f15127a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f18067h = true;

    static {
        n nVar = new n();
        f18059a = nVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(n.class, nVar);
    }

    private n() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f18059a, "\u0001\u0006\u0000\u0001\u0001\u0012\u0006\u0000\u0001\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0010ࠞ\u0011ဇ\u0003\u0012ဇ\u0004", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f", l.f18052a, "g", com.umeng.analytics.pro.bc.aM});
        }
        if (i8 == 3) {
            return new n();
        }
        if (i8 == 4) {
            return new k();
        }
        if (i8 == 5) {
            return f18059a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f18060i;
        if (bcVar == null) {
            synchronized (n.class) {
                try {
                    bcVar = f18060i;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f18059a);
                        f18060i = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
