package com.google.android.libraries.navigation.internal.yt;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f40919a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f40920d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f40921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f40922c;

    static {
        l lVar = new l();
        f40919a = lVar;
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
            return new dk(f40919a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"b", bc.aL, j.f40914a});
        }
        if (i8 == 3) {
            return new l();
        }
        if (i8 == 4) {
            return new i();
        }
        if (i8 == 5) {
            return f40919a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f40920d;
        if (bcVar == null) {
            synchronized (l.class) {
                try {
                    bcVar = f40920d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f40919a);
                        f40920d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
