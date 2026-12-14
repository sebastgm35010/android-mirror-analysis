package com.google.android.libraries.navigation.internal.xx;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f39416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f39417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f39418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private e f39419d;

    static {
        b bVar = new b();
        f39416a = bVar;
        bi.E(b.class, bVar);
    }

    private b() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f39416a, "\u0001\u0001\u0000\u0001\u0007\u0007\u0001\u0000\u0000\u0000\u0007ဉ\u0006", new Object[]{bc.aL, "d"});
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f39416a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f39417b;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f39417b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f39416a);
                        f39417b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
