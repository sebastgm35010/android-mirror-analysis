package com.google.android.libraries.navigation.internal.aba;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f8445a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f8446e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8449d;

    static {
        j jVar = new j();
        f8445a = jVar;
        bi.E(j.class, jVar);
    }

    private j() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f8445a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"b", bc.aL, "d"});
        }
        if (i8 == 3) {
            return new j();
        }
        if (i8 == 4) {
            return new i();
        }
        if (i8 == 5) {
            return f8445a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f8446e;
        if (bcVar == null) {
            synchronized (j.class) {
                try {
                    bcVar = f8446e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f8445a);
                        f8446e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
