package com.google.android.libraries.navigation.internal.ado;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bj;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f15459a;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static volatile dg f15460l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f15461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f15463d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f15464e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d f15465f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f15466g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f15467h = 100;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public b f15468i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f15469j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f f15470k;

    static {
        h hVar = new h();
        f15459a = hVar;
        bi.E(h.class, hVar);
    }

    private h() {
        bj bjVar = bj.f15127a;
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f15459a, "\u0001\t\u0000\u0001\u0001\u0013\t\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003ဂ\u0002\u0005ဉ\u0004\u0007ခ\u0007\bင\b\u0011ဉ\f\u0012ခ\r\u0013ဉ\u0013", new Object[]{"b", bc.aL, k.f15498a, "d", i.f15471a, "e", "f", "g", bc.aM, bc.aI, "j", "k"});
        }
        if (i8 == 3) {
            return new h();
        }
        if (i8 == 4) {
            return new g();
        }
        if (i8 == 5) {
            return f15459a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f15460l;
        if (bcVar == null) {
            synchronized (h.class) {
                try {
                    bcVar = f15460l;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f15459a);
                        f15460l = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
