package com.google.android.libraries.navigation.internal.acg;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class p extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f12859a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f12860c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f12861b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f12862d;

    static {
        p pVar = new p();
        f12859a = pVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(p.class, pVar);
    }

    private p() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f12859a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဇ\u0000", new Object[]{"d", "b"});
        }
        if (i8 == 3) {
            return new p();
        }
        if (i8 == 4) {
            return new o();
        }
        if (i8 == 5) {
            return f12859a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f12860c;
        if (bcVar == null) {
            synchronized (p.class) {
                try {
                    bcVar = f12860c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12859a);
                        f12860c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
