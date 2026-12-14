package com.google.android.libraries.navigation.internal.aeg;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class aq extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final aq f17734a;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static volatile dg f17735t;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f17737c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17738d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17740f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f17741g;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public z f17746l;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f17750p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f17751q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f17753s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private byte f17754u = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17739e = 2000;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f17742h = 512;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f17743i = 512;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f17744j = "";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f17745k = 4;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f17747m = "";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f17748n = "";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f17749o = "";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f17752r = 1;

    static {
        aq aqVar = new aq();
        f17734a = aqVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(aq.class, aqVar);
    }

    private aq() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17754u);
        }
        if (i8 == 2) {
            return new dk(f17734a, "\u0004\u0011\u0000\u0001\u0002=\u0011\u0000\u0000\u0006\u0002ဇ\u0000\u0003င\u0001\u0004ᔄ\u0003\u0005ᔄ\u0004\u0006င\u0005\u0007င\u0006\bᔈ\u0007\tင\b\nᔉ\t\u000bဈ\n\fဈ\u000b\rဈ\f\u000eᔄ\r\u000fᔄ\u000e\u0010᠌\u000f\u0011င\u0002=᠌\u0010", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "f", "g", com.umeng.analytics.pro.bc.aM, com.umeng.analytics.pro.bc.aI, "j", "k", "l", "m", "n", "o", "p", "q", "r", ar.f17755a, "e", com.umeng.analytics.pro.bc.aH, bb.f17789a});
        }
        if (i8 == 3) {
            return new aq();
        }
        if (i8 == 4) {
            return new ap();
        }
        if (i8 == 5) {
            return f17734a;
        }
        if (i8 != 6) {
            this.f17754u = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f17735t;
        if (bcVar == null) {
            synchronized (aq.class) {
                try {
                    bcVar = f17735t;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17734a);
                        f17735t = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
