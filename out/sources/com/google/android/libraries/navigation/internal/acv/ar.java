package com.google.android.libraries.navigation.internal.acv;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cs;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class ar extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ar f14785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f14786b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private cs f14787c = cs.f15184a;

    static {
        ar arVar = new ar();
        f14785a = arVar;
        bi.E(ar.class, arVar);
    }

    private ar() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f14785a, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001࠲", new Object[]{bc.aL, aq.f14784a, an.f14777a});
        }
        if (i8 == 3) {
            return new ar();
        }
        if (i8 == 4) {
            return new ap();
        }
        if (i8 == 5) {
            return f14785a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f14786b;
        if (bcVar == null) {
            synchronized (ar.class) {
                try {
                    bcVar = f14786b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14785a);
                        f14786b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
