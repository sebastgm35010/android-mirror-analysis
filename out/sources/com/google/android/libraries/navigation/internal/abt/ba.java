package com.google.android.libraries.navigation.internal.abt;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class ba extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ba f10957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f10958b;

    static {
        ba baVar = new ba();
        f10957a = baVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ba.class, baVar);
    }

    private ba() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f10957a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new ba();
        }
        if (i8 == 4) {
            return new az();
        }
        if (i8 == 5) {
            return f10957a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10958b;
        if (bcVar == null) {
            synchronized (ba.class) {
                try {
                    bcVar = f10958b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10957a);
                        f10958b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
