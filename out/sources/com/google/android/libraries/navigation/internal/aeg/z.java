package com.google.android.libraries.navigation.internal.aeg;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class z extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f18100a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f18101e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f18102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f18104d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f18105f = 2;

    static {
        z zVar = new z();
        f18100a = zVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(z.class, zVar);
    }

    private z() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f18105f);
        }
        if (i8 == 2) {
            return new dk(f18100a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᔄ\u0000\u0002ᔄ\u0001", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new z();
        }
        if (i8 == 4) {
            return new y();
        }
        if (i8 == 5) {
            return f18100a;
        }
        if (i8 != 6) {
            this.f18105f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f18101e;
        if (bcVar == null) {
            synchronized (z.class) {
                try {
                    bcVar = f18101e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f18100a);
                        f18101e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
