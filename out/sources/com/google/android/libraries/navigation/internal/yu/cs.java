package com.google.android.libraries.navigation.internal.yu;

import com.google.android.libraries.navigation.internal.abb.lm;

/* JADX INFO: loaded from: classes4.dex */
public final class cs extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cs f41197a;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41198k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f41201d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f41202e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f41203f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f41204g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f41205h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f41206i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f41207j;

    static {
        cs csVar = new cs();
        f41197a = csVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cs.class, csVar);
    }

    private cs() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41197a, "\u0001\b\u0000\u0001\u0001\r\b\u0000\u0000\u0000\u0001᠌\u0000\u0007င\u0007\bင\b\tင\t\nင\n\u000bင\u000b\fင\f\rင\r", new Object[]{"b", com.umeng.analytics.pro.bc.aL, lm.f9337a, "d", "e", "f", "g", com.umeng.analytics.pro.bc.aM, com.umeng.analytics.pro.bc.aI, "j"});
        }
        if (i8 == 3) {
            return new cs();
        }
        if (i8 == 4) {
            return new cr();
        }
        if (i8 == 5) {
            return f41197a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41198k;
        if (bcVar == null) {
            synchronized (cs.class) {
                try {
                    bcVar = f41198k;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41197a);
                        f41198k = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
