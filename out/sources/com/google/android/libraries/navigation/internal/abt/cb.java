package com.google.android.libraries.navigation.internal.abt;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class cb extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cb f11052a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile dg f11053f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f11055c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f11056d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f11057e;

    static {
        cb cbVar = new cb();
        f11052a = cbVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cb.class, cbVar);
    }

    private cb() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f11052a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new cb();
        }
        if (i8 == 4) {
            return new ca();
        }
        if (i8 == 5) {
            return f11052a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11053f;
        if (bcVar == null) {
            synchronized (cb.class) {
                try {
                    bcVar = f11053f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11052a);
                        f11053f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
