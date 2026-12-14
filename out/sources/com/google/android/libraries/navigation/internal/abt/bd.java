package com.google.android.libraries.navigation.internal.abt;

import com.google.android.libraries.navigation.internal.adh.cs;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class bd extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bd f10960a;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static volatile dg f10961l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10962b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f10963c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f10964d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f10965e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f10966f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f10967g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f10968h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public cs f10969i = cs.f15184a;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f10970j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f10971k;

    static {
        bd bdVar = new bd();
        f10960a = bdVar;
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
            return new dk(f10960a, "\u0004\t\u0000\u0001\u0001\t\t\u0001\u0000\u0000\u0001ခ\u0000\u0002ခ\u0001\u0003ခ\u0002\u0004ခ\u0003\u0005ခ\u0004\u0006ခ\u0005\u00072\bဇ\u0006\tဍ\u0007", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f", "g", com.umeng.analytics.pro.bc.aM, com.umeng.analytics.pro.bc.aI, bc.f10959a, "j", "k"});
        }
        if (i8 == 3) {
            return new bd();
        }
        if (i8 == 4) {
            return new bb();
        }
        if (i8 == 5) {
            return f10960a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10961l;
        if (bcVar == null) {
            synchronized (bd.class) {
                try {
                    bcVar = f10961l;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10960a);
                        f10961l = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
