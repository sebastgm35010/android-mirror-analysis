package com.google.android.libraries.navigation.internal.ys;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f40825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f40826b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f40827c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.adp.b f40828d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f40829e = 2;

    static {
        f fVar = new f();
        f40825a = fVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(f.class, fVar);
    }

    private f() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f40829e);
        }
        if (i8 == 2) {
            return new dk(f40825a, "\u0001\u0001\u0000\u0001\u0003\u0003\u0001\u0000\u0000\u0001\u0003ᐉ\u0002", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new f();
        }
        if (i8 == 4) {
            return new e();
        }
        if (i8 == 5) {
            return f40825a;
        }
        if (i8 != 6) {
            this.f40829e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f40826b;
        if (bcVar == null) {
            synchronized (f.class) {
                try {
                    bcVar = f40826b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f40825a);
                        f40826b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
