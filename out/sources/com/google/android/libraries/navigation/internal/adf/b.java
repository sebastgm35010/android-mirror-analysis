package com.google.android.libraries.navigation.internal.adf;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f14990a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile dg f14991f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14993c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f14995e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte f14996g = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f14994d = "";

    static {
        b bVar = new b();
        f14990a = bVar;
        bi.E(b.class, bVar);
    }

    private b() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f14996g);
        }
        if (i8 == 2) {
            return new dk(f14990a, "\u0001\u0003\u0000\u0001\u0001\u0006\u0003\u0000\u0000\u0000\u0001င\u0000\u0003ဈ\u0002\u0006င\u0003", new Object[]{"b", bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f14990a;
        }
        if (i8 != 6) {
            this.f14996g = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f14991f;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f14991f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14990a);
                        f14991f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
