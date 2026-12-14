package com.google.android.libraries.navigation.internal.wu;

import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f39024a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f39025e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f39026b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public bz f39027c = dj.f15216a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f39028d = "";

    static {
        b bVar = new b();
        f39024a = bVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(b.class, bVar);
    }

    private b() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f39024a, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001a\u0002ဈ\u0000", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f39024a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f39025e;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f39025e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f39024a);
                        f39025e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
