package com.google.android.libraries.navigation.internal.yw;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class y extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f42143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f42144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f42145c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private w f42146d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f42147e = 2;

    static {
        y yVar = new y();
        f42143a = yVar;
        bi.E(y.class, yVar);
    }

    private y() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f42147e);
        }
        if (i8 == 2) {
            return new dk(f42143a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001ᔉ\u0000", new Object[]{bc.aL, "d"});
        }
        if (i8 == 3) {
            return new y();
        }
        if (i8 == 4) {
            return new x();
        }
        if (i8 == 5) {
            return f42143a;
        }
        if (i8 != 6) {
            this.f42147e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f42144b;
        if (bcVar == null) {
            synchronized (y.class) {
                try {
                    bcVar = f42144b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f42143a);
                        f42144b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
