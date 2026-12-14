package com.google.android.libraries.navigation.internal.wu;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class bp extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bp f39058a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile dg f39059f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f39060b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f39062d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f39061c = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f39063e = "";

    static {
        bp bpVar = new bp();
        f39058a = bpVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bp.class, bpVar);
    }

    private bp() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f39058a, "\u0004\u0006\u0001\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u00025\u0000\u0003:\u0000\u00043\u0000\u0005;\u0000\u0006=\u0000", new Object[]{"d", com.umeng.analytics.pro.bc.aL, "b", "e"});
        }
        if (i8 == 3) {
            return new bp();
        }
        if (i8 == 4) {
            return new bn();
        }
        if (i8 == 5) {
            return f39058a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f39059f;
        if (bcVar == null) {
            synchronized (bp.class) {
                try {
                    bcVar = f39059f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f39058a);
                        f39059f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
