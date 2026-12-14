package com.google.android.libraries.navigation.internal.ys;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class z extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f40892a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile dg f40893f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f40895c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f40897e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f40894b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f40896d = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte f40898g = 2;

    static {
        z zVar = new z();
        f40892a = zVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(z.class, zVar);
    }

    private z() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f40898g);
        }
        if (i8 == 2) {
            return new dk(f40892a, "\u0001\u0005\u0002\u0000\u0001\u0005\u0005\u0000\u0000\u0003\u0001м\u0000\u0002м\u0001\u0003м\u0000\u0004;\u0000\u0005;\u0001", new Object[]{com.umeng.analytics.pro.bc.aL, "b", "e", "d", com.google.android.libraries.navigation.internal.yw.f.class, com.google.android.libraries.navigation.internal.yw.b.class, com.google.android.libraries.navigation.internal.yw.d.class});
        }
        if (i8 == 3) {
            return new z();
        }
        if (i8 == 4) {
            return new y();
        }
        if (i8 == 5) {
            return f40892a;
        }
        if (i8 != 6) {
            this.f40898g = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f40893f;
        if (bcVar == null) {
            synchronized (z.class) {
                try {
                    bcVar = f40893f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f40892a);
                        f40893f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
