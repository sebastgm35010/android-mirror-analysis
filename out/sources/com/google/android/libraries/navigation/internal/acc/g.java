package com.google.android.libraries.navigation.internal.acc;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f11391a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f11392d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11393b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f11394c;

    static {
        g gVar = new g();
        f11391a = gVar;
        bi.E(g.class, gVar);
    }

    private g() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f11391a, "\u0000\u0000", null);
        }
        if (i8 == 3) {
            return new g();
        }
        if (i8 == 4) {
            return new f();
        }
        if (i8 == 5) {
            return f11391a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11392d;
        if (bcVar == null) {
            synchronized (g.class) {
                try {
                    bcVar = f11392d;
                    if (bcVar == null) {
                        bcVar = new bc(f11391a);
                        f11392d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
