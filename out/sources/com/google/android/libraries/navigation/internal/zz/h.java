package com.google.android.libraries.navigation.internal.zz;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bj;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f42821a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f42822c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f42823b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f42824d;

    static {
        h hVar = new h();
        f42821a = hVar;
        bi.E(h.class, hVar);
    }

    private h() {
        bj bjVar = bj.f15127a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f42821a, "\u0000\u0001\u0000\u0001\u0005\u0005\u0001\u0000\u0000\u0000\u0005ဉ\u0000", new Object[]{"d", "b"});
        }
        if (i8 == 3) {
            return new h();
        }
        if (i8 == 4) {
            return new g();
        }
        if (i8 == 5) {
            return f42821a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f42822c;
        if (bcVar == null) {
            synchronized (h.class) {
                try {
                    bcVar = f42822c;
                    if (bcVar == null) {
                        bcVar = new bc(f42821a);
                        f42822c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
