package com.google.android.libraries.navigation.internal.wu;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class af extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final af f38971a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile dg f38972h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f38973b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f38974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f38975d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f38976e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f38977f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f38978g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f38979i;

    static {
        af afVar = new af();
        f38971a = afVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(af.class, afVar);
    }

    private af() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f38971a, "\u0004\u0006\u0000\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0004᠌\u0002\u0005ဇ\u0003\u0006ဇ\u0005\u0007ဇ\u0004", new Object[]{com.umeng.analytics.pro.bc.aI, "b", com.umeng.analytics.pro.bc.aL, "d", com.google.android.libraries.navigation.internal.zg.a.f42413a, "e", "g", "f"});
        }
        if (i8 == 3) {
            return new af();
        }
        if (i8 == 4) {
            return new ae();
        }
        if (i8 == 5) {
            return f38971a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f38972h;
        if (bcVar == null) {
            synchronized (af.class) {
                try {
                    bcVar = f38972h;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f38971a);
                        f38972h = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
