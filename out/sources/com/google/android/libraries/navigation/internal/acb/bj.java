package com.google.android.libraries.navigation.internal.acb;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class bj extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bj f11307a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f11308d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11309b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f11310c;

    static {
        bj bjVar = new bj();
        f11307a = bjVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bj.class, bjVar);
    }

    private bj() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f11307a, "\u0000\u0000", null);
        }
        if (i8 == 3) {
            return new bj();
        }
        if (i8 == 4) {
            return new bc();
        }
        if (i8 == 5) {
            return f11307a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11308d;
        if (bcVar == null) {
            synchronized (bj.class) {
                try {
                    bcVar = f11308d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11307a);
                        f11308d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
