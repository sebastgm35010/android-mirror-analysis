package com.google.android.libraries.navigation.internal.abv;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f11133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f11134b;

    static {
        d dVar = new d();
        f11133a = dVar;
        bi.E(d.class, dVar);
    }

    private d() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f11133a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new d();
        }
        if (i8 == 4) {
            return new c();
        }
        if (i8 == 5) {
            return f11133a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11134b;
        if (bcVar == null) {
            synchronized (d.class) {
                try {
                    bcVar = f11134b;
                    if (bcVar == null) {
                        bcVar = new bc(f11133a);
                        f11134b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
