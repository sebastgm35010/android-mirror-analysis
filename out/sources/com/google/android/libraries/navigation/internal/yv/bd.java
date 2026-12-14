package com.google.android.libraries.navigation.internal.yv;

import com.google.android.libraries.navigation.internal.abb.lm;

/* JADX INFO: loaded from: classes4.dex */
public final class bd extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bd f41503a;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41504q;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f41507d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f41508e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f41509f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f41510g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f41511h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f41512i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f41513j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f41514k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f41515l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f41516m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f41517n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.yu.m f41518o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f41519p;

    static {
        bd bdVar = new bd();
        f41503a = bdVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bd.class, bdVar);
    }

    private bd() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            com.google.android.libraries.navigation.internal.adh.bo boVar = com.google.android.libraries.navigation.internal.aef.bb.f16455a;
            com.google.android.libraries.navigation.internal.adh.bo boVar2 = lm.f9337a;
            com.google.android.libraries.navigation.internal.adh.bo boVar3 = bb.f41496a;
            com.google.android.libraries.navigation.internal.adh.bo boVar4 = ax.f41481a;
            return new com.google.android.libraries.navigation.internal.adh.dk(f41503a, "\u0001\u000e\u0000\u0001\u0001\u000e\u000e\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003င\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006᠌\u0005\u0007᠌\u0006\b᠌\u0007\t᠌\b\n᠌\t\u000bဇ\n\fဇ\u000b\rဉ\f\u000eဇ\r", new Object[]{"b", com.umeng.analytics.pro.bc.aL, boVar, "d", boVar2, "e", "f", "g", com.umeng.analytics.pro.bc.aM, boVar3, com.umeng.analytics.pro.bc.aI, boVar4, "j", boVar4, "k", boVar4, "l", az.f41488a, "m", "n", "o", "p"});
        }
        if (i8 == 3) {
            return new bd();
        }
        if (i8 == 4) {
            return new aw();
        }
        if (i8 == 5) {
            return f41503a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41504q;
        if (bcVar == null) {
            synchronized (bd.class) {
                try {
                    bcVar = f41504q;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41503a);
                        f41504q = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
