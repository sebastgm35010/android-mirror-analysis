package com.google.android.libraries.navigation.internal.aeg;

import com.google.android.libraries.navigation.internal.abb.nx;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f18034a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f18035e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f18036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f18037c = dj.f15216a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f18038d = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private nx f18039f;

    static {
        f fVar = new f();
        f18034a = fVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(f.class, fVar);
    }

    private f() {
        com.google.android.libraries.navigation.internal.adh.x xVar = com.google.android.libraries.navigation.internal.adh.x.f15339b;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f18034a, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000\u0003ဈ\u0001", new Object[]{"b", com.umeng.analytics.pro.bc.aL, e.class, "f", "d"});
        }
        if (i8 == 3) {
            return new f();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f18034a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f18035e;
        if (bcVar == null) {
            synchronized (f.class) {
                try {
                    bcVar = f18035e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f18034a);
                        f18035e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }

    public final void e() {
        com.google.android.libraries.navigation.internal.adh.bz bzVar = this.f18037c;
        if (bzVar.c()) {
            return;
        }
        this.f18037c = com.google.android.libraries.navigation.internal.adh.bi.y(bzVar);
    }
}
