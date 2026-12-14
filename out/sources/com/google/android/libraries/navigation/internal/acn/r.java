package com.google.android.libraries.navigation.internal.acn;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class r extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f13283a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile dg f13284f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acy.b f13286c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f13287d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13288e;

    static {
        r rVar = new r();
        f13283a = rVar;
        bi.E(r.class, rVar);
    }

    private r() {
        com.google.android.libraries.navigation.internal.adh.x xVar = com.google.android.libraries.navigation.internal.adh.x.f15339b;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f13283a, "\u0001\u0003\u0000\u0001\u0001\u000f\u0003\u0000\u0000\u0000\u0001ဈ\u0001\u0005᠌\t\u000fဉ\u0000", new Object[]{"b", "d", "e", p.f13273a, com.umeng.analytics.pro.bc.aL});
        }
        if (i8 == 3) {
            return new r();
        }
        if (i8 == 4) {
            return new o();
        }
        if (i8 == 5) {
            return f13283a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f13284f;
        if (bcVar == null) {
            synchronized (r.class) {
                try {
                    bcVar = f13284f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13283a);
                        f13284f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
