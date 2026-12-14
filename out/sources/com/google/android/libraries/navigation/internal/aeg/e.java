package com.google.android.libraries.navigation.internal.aeg;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f18027a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile dg f18028g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f18029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f18031d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f18032e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f18033f = "";

    static {
        e eVar = new e();
        f18027a = eVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(e.class, eVar);
    }

    private e() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f18027a, "\u0004\u0004\u0000\u0001\u0001\u0006\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0004င\u0003\u0005ဈ\u0004\u0006ဈ\u0005", new Object[]{"b", com.umeng.analytics.pro.bc.aL, c.f17877a, "d", "e", "f"});
        }
        if (i8 == 3) {
            return new e();
        }
        if (i8 == 4) {
            return new b();
        }
        if (i8 == 5) {
            return f18027a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f18028g;
        if (bcVar == null) {
            synchronized (e.class) {
                try {
                    bcVar = f18028g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f18027a);
                        f18028g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
