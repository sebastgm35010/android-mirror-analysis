package com.google.android.libraries.navigation.internal.ys;

import com.google.android.libraries.navigation.internal.abb.lm;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class bc extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bc f40705a;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static volatile dg f40706y;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f40707b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f40710e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f40712g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f40713h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f40714i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f40716k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f40717l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f40718m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f40719n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f40720o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f40721p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f40722q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f40723r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f40724s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public bg f40726u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f40728w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adq.b f40729x;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f40708c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f40709d = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f40711f = "";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f40715j = "";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f40725t = "";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f40727v = dj.f15216a;

    static {
        bc bcVar = new bc();
        f40705a = bcVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bc.class, bcVar);
    }

    private bc() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f40705a, "\u0001\u0016\u0000\u0001\u0001 \u0016\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003᠌\u0002\u0004ဈ\u0003\u0005င\u0004\u0006င\u0005\u0007င\u0006\tဈ\b\n᠌\t\fဇ\u000b\r᠌\r\u000fင\u000f\u0010င\u0010\u0011င\u0011\u0012᠌\u0012\u0014᠌\u0013\u0015᠌\u0014\u0017ဈ\u0016\u0018ဉ\u0017\u001d\u001b\u001fဂ\u001d ဉ\u001e", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", ay.f40688a, "f", "g", com.umeng.analytics.pro.bc.aM, com.umeng.analytics.pro.bc.aI, "j", "k", aw.f40680a, "l", "m", com.google.android.libraries.navigation.internal.aav.a.f8360a, "n", "o", "p", "q", ba.f40700a, "r", lm.f9337a, com.umeng.analytics.pro.bc.aH, com.google.android.libraries.navigation.internal.abb.s.f9832a, com.umeng.analytics.pro.bc.aO, com.umeng.analytics.pro.bc.aN, com.umeng.analytics.pro.bc.aK, as.class, "w", "x"});
        }
        if (i8 == 3) {
            return new bc();
        }
        if (i8 == 4) {
            return new av();
        }
        if (i8 == 5) {
            return f40705a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f40706y;
        if (bcVar == null) {
            synchronized (bc.class) {
                try {
                    bcVar = f40706y;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f40705a);
                        f40706y = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
