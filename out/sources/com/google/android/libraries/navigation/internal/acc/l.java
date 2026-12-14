package com.google.android.libraries.navigation.internal.acc;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f11403a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f11404c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11405b;

    static {
        l lVar = new l();
        f11403a = lVar;
        bi.E(l.class, lVar);
    }

    private l() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f11403a, "\u0000\u0000", null);
        }
        if (i8 == 3) {
            return new l();
        }
        if (i8 == 4) {
            return new k();
        }
        if (i8 == 5) {
            return f11403a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11404c;
        if (bcVar == null) {
            synchronized (l.class) {
                try {
                    bcVar = f11404c;
                    if (bcVar == null) {
                        bcVar = new bc(f11403a);
                        f11404c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
