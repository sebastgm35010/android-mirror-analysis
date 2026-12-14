package com.google.android.libraries.navigation.internal.yw;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bj;
import com.google.android.libraries.navigation.internal.adh.bq;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.yu.da;
import com.google.android.libraries.navigation.internal.yu.de;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class o extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f42106a;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static volatile dg f42107o;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f42108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f42109c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f42110d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f42111e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.yu.q f42112f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f42113g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public da f42115i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f42116j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public de f42117k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f42118l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f42119m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f42121p;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public bq f42114h = bj.f15127a;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f42122q = "";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f42120n = "";

    static {
        o oVar = new o();
        f42106a = oVar;
        bi.E(o.class, oVar);
    }

    private o() {
    }

    public static /* synthetic */ void b(o oVar) {
        oVar.f42109c |= 131072;
        oVar.f42121p = true;
    }

    public static /* synthetic */ void c(o oVar) {
        oVar.f42109c |= 8388608;
        oVar.f42122q = "6.0.2";
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f42106a, "\u0001\f\u0000\u0003\u0003H\f\u0000\u0001\u0000\u0003᠌\u0005,ဇ1/ဉ41᠌63\u00164ဈ77ဉ:9ဂ;:ဉ<@ဇBBငDHဈK", new Object[]{"b", bc.aL, "d", "e", j.f42076a, "p", "f", "g", l.f42086a, bc.aM, "q", bc.aI, "j", "k", "l", "m", "n"});
        }
        if (i8 == 3) {
            return new o();
        }
        if (i8 == 4) {
            return new i();
        }
        if (i8 == 5) {
            return f42106a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f42107o;
        if (bcVar == null) {
            synchronized (o.class) {
                try {
                    bcVar = f42107o;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f42106a);
                        f42107o = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
