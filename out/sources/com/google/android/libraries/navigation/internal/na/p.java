package com.google.android.libraries.navigation.internal.na;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class p extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f29209a;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static volatile dg f29210o;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f29211b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f29214e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f29215f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f29216g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f29217h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f29218i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f29219j;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f29223n;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f29212c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f29213d = 2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f29220k = 10;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f29221l = 20160;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f29222m = 60;

    static {
        p pVar = new p();
        f29209a = pVar;
        bi.E(p.class, pVar);
    }

    private p() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f29209a, "\u0001\f\u0000\u0001\u0001\f\f\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005᠌\u0004\u0006ဇ\u0005\u0007ဇ\u0006\b᠌\u0007\tင\b\nင\t\u000bင\n\fဇ\u000b", new Object[]{"b", bc.aL, "d", "e", "f", "g", l.f29194a, bc.aM, bc.aI, "j", n.f29201a, "k", "l", "m", "n"});
        }
        if (i8 == 3) {
            return new p();
        }
        if (i8 == 4) {
            return new k();
        }
        if (i8 == 5) {
            return f29209a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f29210o;
        if (bcVar == null) {
            synchronized (p.class) {
                try {
                    bcVar = f29210o;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f29209a);
                        f29210o = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
