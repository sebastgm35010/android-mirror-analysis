package com.google.android.libraries.geo.navcore.guidance.impl;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class aj extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final aj f5246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f5247b;

    static {
        aj ajVar = new aj();
        f5246a = ajVar;
        bi.E(aj.class, ajVar);
    }

    private aj() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f5246a, "\u0004\u0000", null);
        }
        if (i8 == 3) {
            return new aj();
        }
        if (i8 == 4) {
            return new ai();
        }
        if (i8 == 5) {
            return f5246a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f5247b;
        if (bcVar == null) {
            synchronized (aj.class) {
                try {
                    bcVar = f5247b;
                    if (bcVar == null) {
                        bcVar = new bc(f5246a);
                        f5247b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
