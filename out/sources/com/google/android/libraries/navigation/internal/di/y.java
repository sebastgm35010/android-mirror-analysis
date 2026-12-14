package com.google.android.libraries.navigation.internal.di;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class y extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f22740a;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile dg f22741j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f22743c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f22744d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f22745e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f22746f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f22747g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f22748h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f22749i;

    static {
        y yVar = new y();
        f22740a = yVar;
        bi.E(y.class, yVar);
    }

    private y() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f22740a, "\u0001\u0007\u0000\u0001\u0001\t\u0007\u0000\u0000\u0000\u0001ဂ\u0000\u0002က\u0001\u0003က\u0002\u0004ခ\u0003\u0006ခ\u0005\bခ\u0007\tခ\b", new Object[]{"b", bc.aL, "d", "e", "f", "g", bc.aM, bc.aI});
        }
        if (i8 == 3) {
            return new y();
        }
        if (i8 == 4) {
            return new x();
        }
        if (i8 == 5) {
            return f22740a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f22741j;
        if (bcVar == null) {
            synchronized (y.class) {
                try {
                    bcVar = f22741j;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f22740a);
                        f22741j = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
