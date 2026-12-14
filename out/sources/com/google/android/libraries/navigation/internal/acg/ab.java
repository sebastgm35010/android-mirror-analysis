package com.google.android.libraries.navigation.internal.acg;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class ab extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ab f12532a;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static volatile dg f12533s;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12534b;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f12543k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f12545m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public bh f12546n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f12547o;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f12550r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f12551t;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f12535c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f12536d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f12537e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f12538f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f12539g = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f12540h = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f12541i = "";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f12542j = "";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bq f12544l = com.google.android.libraries.navigation.internal.adh.bj.f15127a;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f12548p = dj.f15216a;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f12549q = "";

    static {
        ab abVar = new ab();
        f12532a = abVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ab.class, abVar);
    }

    private ab() {
    }

    public static /* synthetic */ void d(ab abVar) {
        abVar.f12534b |= 524288;
        abVar.f12551t = true;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f12532a, "\u0001\u0011\u0000\u0001\u0001\u0018\u0011\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0004ဈ\u0002\u0005ဈ\u0003\u0006ဈ\u0004\bဈ\t\tခ\n\n\u0016\u000bဇ\u000b\fဈ\u0006\rဈ\u0007\u000eဉ\f\u000f᠌\r\u0012\u001a\u0013ဈ\u0010\u0016ဇ\u0013\u0018င\u0014", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f", "g", "j", "k", "l", "m", com.umeng.analytics.pro.bc.aM, com.umeng.analytics.pro.bc.aI, "n", "o", b.f12680a, "p", "q", com.umeng.analytics.pro.bc.aO, "r"});
        }
        if (i8 == 3) {
            return new ab();
        }
        if (i8 == 4) {
            return new aa();
        }
        if (i8 == 5) {
            return f12532a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f12533s;
        if (bcVar == null) {
            synchronized (ab.class) {
                try {
                    bcVar = f12533s;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12532a);
                        f12533s = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }

    public final void c() {
        com.google.android.libraries.navigation.internal.adh.bq bqVar = this.f12544l;
        if (bqVar.c()) {
            return;
        }
        this.f12544l = com.google.android.libraries.navigation.internal.adh.bi.w(bqVar);
    }
}
