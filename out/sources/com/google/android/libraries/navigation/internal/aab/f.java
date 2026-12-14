package com.google.android.libraries.navigation.internal.aab;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f6027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f6028b;

    static {
        f fVar = new f();
        f6027a = fVar;
        bi.E(f.class, fVar);
    }

    private f() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f6027a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new f();
        }
        if (i8 == 4) {
            return new e();
        }
        if (i8 == 5) {
            return f6027a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f6028b;
        if (bcVar == null) {
            synchronized (f.class) {
                try {
                    bcVar = f6028b;
                    if (bcVar == null) {
                        bcVar = new bc(f6027a);
                        f6028b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
