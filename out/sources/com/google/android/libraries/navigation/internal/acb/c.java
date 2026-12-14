package com.google.android.libraries.navigation.internal.acb;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f11311a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f11312e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f11314c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public av f11315d;

    static {
        c cVar = new c();
        f11311a = cVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(c.class, cVar);
    }

    private c() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f11311a, "\u0000\u0000", null);
        }
        if (i8 == 3) {
            return new c();
        }
        if (i8 == 4) {
            return new b();
        }
        if (i8 == 5) {
            return f11311a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11312e;
        if (bcVar == null) {
            synchronized (c.class) {
                try {
                    bcVar = f11312e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11311a);
                        f11312e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
