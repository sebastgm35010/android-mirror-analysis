package com.google.android.libraries.navigation.internal.acb;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class av extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final av f11276a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f11277c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f11278b = "";

    static {
        av avVar = new av();
        f11276a = avVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(av.class, avVar);
    }

    private av() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f11276a, "\u0000\u0000", null);
        }
        if (i8 == 3) {
            return new av();
        }
        if (i8 == 4) {
            return new au();
        }
        if (i8 == 5) {
            return f11276a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11277c;
        if (bcVar == null) {
            synchronized (av.class) {
                try {
                    bcVar = f11277c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11276a);
                        f11277c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
