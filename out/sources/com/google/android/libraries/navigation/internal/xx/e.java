package com.google.android.libraries.navigation.internal.xx;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cs;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f39421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f39422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private cs f39423c = cs.f15184a;

    static {
        e eVar = new e();
        f39421a = eVar;
        bi.E(e.class, eVar);
    }

    private e() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f39421a, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{bc.aL, d.f39420a});
        }
        if (i8 == 3) {
            return new e();
        }
        if (i8 == 4) {
            return new c();
        }
        if (i8 == 5) {
            return f39421a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f39422b;
        if (bcVar == null) {
            synchronized (e.class) {
                try {
                    bcVar = f39422b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f39421a);
                        f39422b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
