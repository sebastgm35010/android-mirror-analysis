package com.google.android.libraries.navigation.internal.abi;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class w extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w f10649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f10650b;

    static {
        w wVar = new w();
        f10649a = wVar;
        bi.E(w.class, wVar);
    }

    private w() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f10649a, "\u0004\u0000", null);
        }
        if (i8 == 3) {
            return new w();
        }
        if (i8 == 4) {
            return new v();
        }
        if (i8 == 5) {
            return f10649a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10650b;
        if (bcVar == null) {
            synchronized (w.class) {
                try {
                    bcVar = f10650b;
                    if (bcVar == null) {
                        bcVar = new bc(f10649a);
                        f10650b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
