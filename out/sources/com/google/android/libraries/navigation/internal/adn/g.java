package com.google.android.libraries.navigation.internal.adn;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f15414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f15415b;

    static {
        g gVar = new g();
        f15414a = gVar;
        bi.E(g.class, gVar);
    }

    private g() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f15414a, "\u0000\u0000", null);
        }
        if (i8 == 3) {
            return new g();
        }
        if (i8 == 4) {
            return new f();
        }
        if (i8 == 5) {
            return f15414a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f15415b;
        if (bcVar == null) {
            synchronized (g.class) {
                try {
                    bcVar = f15415b;
                    if (bcVar == null) {
                        bcVar = new bc(f15414a);
                        f15415b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
