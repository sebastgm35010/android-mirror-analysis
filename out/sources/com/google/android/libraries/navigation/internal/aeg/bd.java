package com.google.android.libraries.navigation.internal.aeg;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class bd extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bd f17794a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile dg f17795h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public aq f17797c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ay f17798d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public an f17799e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public aw f17801g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private byte f17802i = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f17800f = dj.f15216a;

    static {
        bd bdVar = new bd();
        f17794a = bdVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bd.class, bdVar);
    }

    private bd() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17802i);
        }
        if (i8 == 2) {
            return new dk(f17794a, "\u0004\u0005\u0000\u0001\u0001?\u0005\u0000\u0001\u0003\u0001ᔑ\u0000!ᔑ\u00011ᔑ\u0002:ထ\u0003?\u001b", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "g", "f", au.class});
        }
        if (i8 == 3) {
            return new bd();
        }
        if (i8 == 4) {
            return new ao();
        }
        if (i8 == 5) {
            return f17794a;
        }
        if (i8 != 6) {
            this.f17802i = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f17795h;
        if (bcVar == null) {
            synchronized (bd.class) {
                try {
                    bcVar = f17795h;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17794a);
                        f17795h = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
