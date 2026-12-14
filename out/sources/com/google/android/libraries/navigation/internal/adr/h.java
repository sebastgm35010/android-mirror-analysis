package com.google.android.libraries.navigation.internal.adr;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.adh.ed;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f15535a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile dg f15536h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f15537b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f15539d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ed f15540e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f15542g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15538c = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f15541f = "";

    static {
        h hVar = new h();
        f15535a = hVar;
        bi.E(h.class, hVar);
    }

    private h() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f15535a, "\u0004\u0005\u0001\u0001\u0001\u0006\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ለ\u0001\u0003ဂ\u0002\u0005<\u0000\u0006<\u0000", new Object[]{"d", bc.aL, "b", "e", "f", "g", d.class, f.class});
        }
        if (i8 == 3) {
            return new h();
        }
        if (i8 == 4) {
            return new g();
        }
        if (i8 == 5) {
            return f15535a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f15536h;
        if (bcVar == null) {
            synchronized (h.class) {
                try {
                    bcVar = f15536h;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f15535a);
                        f15536h = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
