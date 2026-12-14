package com.google.android.libraries.navigation.internal.adg;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class r extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f15013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f15014b;

    static {
        r rVar = new r();
        f15013a = rVar;
        bi.E(r.class, rVar);
    }

    private r() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f15013a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new r();
        }
        if (i8 == 4) {
            return new q();
        }
        if (i8 == 5) {
            return f15013a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f15014b;
        if (bcVar == null) {
            synchronized (r.class) {
                try {
                    bcVar = f15014b;
                    if (bcVar == null) {
                        bcVar = new bc(f15013a);
                        f15014b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
