package com.google.android.libraries.navigation.internal.aeg;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class bx extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bx f17858a;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static volatile dg f17859q;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17860b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public z f17862d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17863e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17864f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public bi f17866h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public bo f17867i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public bw f17868j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public bs f17869k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f17870l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f17871m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f17872n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f17873o;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private byte f17875r = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f17861c = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f17865g = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bq f17874p = com.google.android.libraries.navigation.internal.adh.bj.f15127a;

    static {
        bx bxVar = new bx();
        f17858a = bxVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bx.class, bxVar);
    }

    private bx() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17875r);
        }
        if (i8 == 2) {
            return new dk(f17858a, "\u0004\u000e\u0000\u0001\u0001@\u000e\u0000\u0001\u0003\u0001ဈ\u0000\u0002ᐉ\u0001\u0011ထ\u0005!ᐑ\u00071ဇ\t2ဇ\n3ဇ\u000b4င\u00045ᐑ\b:င\f;ࠞ=ထ\u0006?င\u0002@᠌\u0003", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", com.umeng.analytics.pro.bc.aM, "j", "l", "m", "n", "g", "k", "o", "p", bj.f17818a, com.umeng.analytics.pro.bc.aI, "e", "f", bl.f17823a});
        }
        if (i8 == 3) {
            return new bx();
        }
        if (i8 == 4) {
            return new be();
        }
        if (i8 == 5) {
            return f17858a;
        }
        if (i8 != 6) {
            this.f17875r = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f17859q;
        if (bcVar == null) {
            synchronized (bx.class) {
                try {
                    bcVar = f17859q;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17858a);
                        f17859q = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
