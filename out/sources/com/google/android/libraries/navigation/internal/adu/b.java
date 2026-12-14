package com.google.android.libraries.navigation.internal.adu;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f15636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f15637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f15639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private bf f15640e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private j f15641f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private v f15642g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private bp f15643h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private r f15644i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private l f15645j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private bj f15646k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private bn f15647l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private aj f15648m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private t f15649n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private d f15650o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ad f15651p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ah f15652q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private z f15653r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private af f15654s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private x f15655t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ab f15656u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private p f15657v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private byte f15658w = 2;

    static {
        b bVar = new b();
        f15636a = bVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(b.class, bVar);
    }

    private b() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f15658w);
        }
        if (i8 == 2) {
            return new dk(f15636a, "\u0001\u0012\u0000\u0002\u0001/\u0012\u0000\u0000\u000f\u0001ᐉ\u0000\u0002ᐉ\u0001\u0003ᐉ\u0002\u0006ᐉ\u0005\u000fᐉ\u000e\u0010ᐉ\u000f\u0012ᐉ\u0011\u0015ᐉ\u0014\u0017ဉ\u0016\u0018ᐉ\u0017\u001eᐉ\u001c\u001fဉ\u001d!ဉ\u001f'ᐉ%+ᐉ),ᐉ*-ᐉ+/ᐉ-", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e", "f", "g", com.umeng.analytics.pro.bc.aM, com.umeng.analytics.pro.bc.aI, "j", "k", "l", "m", "n", "o", "p", "q", "r", com.umeng.analytics.pro.bc.aH, com.umeng.analytics.pro.bc.aO, com.umeng.analytics.pro.bc.aN, com.umeng.analytics.pro.bc.aK});
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f15636a;
        }
        if (i8 != 6) {
            this.f15658w = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f15637b;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f15637b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f15636a);
                        f15637b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
