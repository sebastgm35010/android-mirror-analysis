package com.google.android.libraries.navigation.internal.act;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cs;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f14736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f14737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private cs f14738c = cs.f15184a;

    static {
        e eVar = new e();
        f14736a = eVar;
        bi.E(e.class, eVar);
    }

    private e() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f14736a, "\u0001\u0001\u0000\u0000\u0003\u0003\u0001\u0001\u0000\u0000\u00032", new Object[]{bc.aL, d.f14735a});
        }
        if (i8 == 3) {
            return new e();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f14736a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f14737b;
        if (bcVar == null) {
            synchronized (e.class) {
                try {
                    bcVar = f14737b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14736a);
                        f14737b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
