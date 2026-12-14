package com.google.android.libraries.navigation.internal.abi;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f10594a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile dg f10595f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f10598d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10599e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f10600g;

    static {
        b bVar = new b();
        f10594a = bVar;
        bi.E(b.class, bVar);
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
            return new dk(f10594a, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003ဂ\u0002\u0004င\u0003", new Object[]{"g", "b", bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f10594a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10595f;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f10595f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10594a);
                        f10595f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
