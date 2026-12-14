package com.google.android.libraries.navigation.internal.wu;

import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class ac extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ac f38965a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f38966c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public bz f38967b = dj.f15216a;

    static {
        ac acVar = new ac();
        f38965a = acVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ac.class, acVar);
    }

    private ac() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f38965a, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"b"});
        }
        if (i8 == 3) {
            return new ac();
        }
        if (i8 == 4) {
            return new ab();
        }
        if (i8 == 5) {
            return f38965a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f38966c;
        if (bcVar == null) {
            synchronized (ac.class) {
                try {
                    bcVar = f38966c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f38965a);
                        f38966c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
