package com.google.android.libraries.navigation.internal.abi;

import com.google.android.libraries.navigation.internal.aco.ig;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class as extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final as f10568a;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static volatile dg f10569t;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10571c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f10572d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10573e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.aco.ab f10574f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public bz f10575g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f10576h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f10577i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ig f10578j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public bz f10579k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f10580l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.aed.b f10581m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.abh.b f10582n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.abh.b f10583o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f10584p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f10585q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f10586r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f10587s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private byte f10588u = 2;

    static {
        as asVar = new as();
        f10568a = asVar;
        bi.E(as.class, asVar);
    }

    private as() {
        dj djVar = dj.f15216a;
        this.f10575g = djVar;
        this.f10579k = djVar;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f10588u);
        }
        if (i8 == 2) {
            return new dk(f10568a, "\u0004\u0011\u0000\u0001\u0001\u0011\u0011\u0000\u0002\u0001\u0001᠌\u0000\u0002ဇ\u0001\u0003င\u0002\u0004ဉ\u0003\u0005\u001b\u0006ဇ\u0004\u0007ဂ\u0005\bᐉ\u0006\t\u001b\nဇ\u0007\u000bဉ\b\f᠌\u000b\r᠌\f\u000eင\r\u000fဇ\u000e\u0010ဉ\t\u0011ဉ\n", new Object[]{"b", bc.aL, com.google.android.libraries.navigation.internal.acv.ak.f14764a, "d", "e", "f", "g", ak.class, bc.aM, bc.aI, "j", "k", au.class, "l", "m", "p", aq.f10562a, "q", ao.f10557a, "r", bc.aH, "n", "o"});
        }
        if (i8 == 3) {
            return new as();
        }
        if (i8 == 4) {
            return new an();
        }
        if (i8 == 5) {
            return f10568a;
        }
        if (i8 != 6) {
            this.f10588u = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f10569t;
        if (bcVar == null) {
            synchronized (as.class) {
                try {
                    bcVar = f10569t;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10568a);
                        f10569t = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
