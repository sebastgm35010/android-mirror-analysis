package com.google.android.libraries.navigation.internal.abt;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class r extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f11094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f11095b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11096c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.adh.x f11097d = com.google.android.libraries.navigation.internal.adh.x.f15339b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f11098e = "";

    static {
        r rVar = new r();
        f11094a = rVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(r.class, rVar);
    }

    private r() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f11094a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new r();
        }
        if (i8 == 4) {
            return new q();
        }
        if (i8 == 5) {
            return f11094a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11095b;
        if (bcVar == null) {
            synchronized (r.class) {
                try {
                    bcVar = f11095b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11094a);
                        f11095b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
