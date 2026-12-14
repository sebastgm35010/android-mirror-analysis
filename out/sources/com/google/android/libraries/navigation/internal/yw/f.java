package com.google.android.libraries.navigation.internal.yw;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f42065a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile dg f42066f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f42067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f42068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f42069d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f42070e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte f42071g = 2;

    static {
        f fVar = new f();
        f42065a = fVar;
        bi.E(f.class, fVar);
    }

    private f() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f42071g);
        }
        if (i8 == 2) {
            return new dk(f42065a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0003\u0001ᔂ\u0000\u0002ᔆ\u0001\u0003ᔆ\u0002", new Object[]{"b", bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new f();
        }
        if (i8 == 4) {
            return new e();
        }
        if (i8 == 5) {
            return f42065a;
        }
        if (i8 != 6) {
            this.f42071g = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f42066f;
        if (bcVar == null) {
            synchronized (f.class) {
                try {
                    bcVar = f42066f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f42065a);
                        f42066f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
