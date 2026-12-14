package com.google.android.libraries.geo.navcore.guidance.impl;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class ar extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ar f5263a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f5264d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5266c;

    static {
        ar arVar = new ar();
        f5263a = arVar;
        bi.E(ar.class, arVar);
    }

    private ar() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f5263a, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"b", bc.aL, ap.f5258a});
        }
        if (i8 == 3) {
            return new ar();
        }
        if (i8 == 4) {
            return new ao();
        }
        if (i8 == 5) {
            return f5263a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f5264d;
        if (bcVar == null) {
            synchronized (ar.class) {
                try {
                    bcVar = f5264d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f5263a);
                        f5264d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
