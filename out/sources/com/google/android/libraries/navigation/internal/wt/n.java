package com.google.android.libraries.navigation.internal.wt;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bj;
import com.google.android.libraries.navigation.internal.adh.bq;
import com.google.android.libraries.navigation.internal.adh.br;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.adh.x;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class n extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final br f38930a = new l();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n f38931b;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static volatile dg f38932l;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f38933c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f38935e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f38937g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public bz f38938h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public bz f38939i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public bq f38940j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public r f38941k;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public x f38934d = x.f15339b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f38936f = "";

    static {
        n nVar = new n();
        f38931b = nVar;
        bi.E(n.class, nVar);
    }

    private n() {
        dj djVar = dj.f15216a;
        this.f38938h = djVar;
        this.f38939i = djVar;
        this.f38940j = bj.f15127a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f38931b, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0003\u0000\u0001ည\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005\u001a\u0006\u001a\u0007ࠬ\bဉ\u0004", new Object[]{bc.aL, "d", "e", "f", "g", bc.aM, bc.aI, "j", com.google.android.libraries.navigation.internal.zg.a.f42413a, "k"});
        }
        if (i8 == 3) {
            return new n();
        }
        if (i8 == 4) {
            return new m();
        }
        if (i8 == 5) {
            return f38931b;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f38932l;
        if (bcVar == null) {
            synchronized (n.class) {
                try {
                    bcVar = f38932l;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f38931b);
                        f38932l = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
