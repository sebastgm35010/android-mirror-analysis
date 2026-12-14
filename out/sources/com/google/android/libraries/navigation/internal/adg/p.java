package com.google.android.libraries.navigation.internal.adg;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class p extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f15011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f15012b;

    static {
        p pVar = new p();
        f15011a = pVar;
        bi.E(p.class, pVar);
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
            return new dk(f15011a, "\u0004\u0000", null);
        }
        if (i8 == 3) {
            return new p();
        }
        if (i8 == 4) {
            return new o();
        }
        if (i8 == 5) {
            return f15011a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f15012b;
        if (bcVar == null) {
            synchronized (p.class) {
                try {
                    bcVar = f15012b;
                    if (bcVar == null) {
                        bcVar = new bc(f15011a);
                        f15012b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
