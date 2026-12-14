package com.google.android.libraries.navigation.internal.acb;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class al extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final al f11245a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f11246c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11247b;

    static {
        al alVar = new al();
        f11245a = alVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(al.class, alVar);
    }

    private al() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f11245a, "\u0000\u0000", null);
        }
        if (i8 == 3) {
            return new al();
        }
        if (i8 == 4) {
            return new ak();
        }
        if (i8 == 5) {
            return f11245a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11246c;
        if (bcVar == null) {
            synchronized (al.class) {
                try {
                    bcVar = f11246c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11245a);
                        f11246c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
