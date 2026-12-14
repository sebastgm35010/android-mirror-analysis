package com.google.android.libraries.navigation.internal.ys;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class ak extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ak f40666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f40667b;

    static {
        ak akVar = new ak();
        f40666a = akVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ak.class, akVar);
    }

    private ak() {
        com.google.android.libraries.navigation.internal.adh.bj bjVar = com.google.android.libraries.navigation.internal.adh.bj.f15127a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f40666a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new ak();
        }
        if (i8 == 4) {
            return new aj();
        }
        if (i8 == 5) {
            return f40666a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f40667b;
        if (bcVar == null) {
            synchronized (ak.class) {
                try {
                    bcVar = f40667b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f40666a);
                        f40667b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
