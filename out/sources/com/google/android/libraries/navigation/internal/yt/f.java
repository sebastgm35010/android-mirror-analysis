package com.google.android.libraries.navigation.internal.yt;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f40907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f40908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f40909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.adp.b f40910d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f40911e = 2;

    static {
        f fVar = new f();
        f40907a = fVar;
        bi.E(f.class, fVar);
    }

    private f() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f40911e);
        }
        if (i8 == 2) {
            return new dk(f40907a, "\u0001\u0001\u0000\u0001\u0003\u0003\u0001\u0000\u0000\u0001\u0003ᐉ\u0002", new Object[]{bc.aL, "d"});
        }
        if (i8 == 3) {
            return new f();
        }
        if (i8 == 4) {
            return new e();
        }
        if (i8 == 5) {
            return f40907a;
        }
        if (i8 != 6) {
            this.f40911e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f40908b;
        if (bcVar == null) {
            synchronized (f.class) {
                try {
                    bcVar = f40908b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f40907a);
                        f40908b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
