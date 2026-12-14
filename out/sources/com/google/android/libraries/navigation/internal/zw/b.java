package com.google.android.libraries.navigation.internal.zw;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f42720a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f42721e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f42722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f42723c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f42724d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f42725f = 2;

    static {
        b bVar = new b();
        f42720a = bVar;
        bi.E(b.class, bVar);
    }

    private b() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f42725f);
        }
        if (i8 == 2) {
            return new dk(f42720a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᔅ\u0000\u0002ᔅ\u0001", new Object[]{"b", bc.aL, "d"});
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f42720a;
        }
        if (i8 != 6) {
            this.f42725f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f42721e;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f42721e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f42720a);
                        f42721e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
