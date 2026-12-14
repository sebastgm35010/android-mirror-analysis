package com.google.android.libraries.navigation.internal.go;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f25088a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile dg f25089g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f25091c = 100;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f25092d = 3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f25093e = 30000;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f25094f;

    static {
        k kVar = new k();
        f25088a = kVar;
        bi.E(k.class, kVar);
    }

    private k() {
    }

    public static /* synthetic */ void b(k kVar) {
        kVar.f25090b |= 1;
        kVar.f25091c = 100;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f25088a, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003ဂ\u0002\u0004င\u0003", new Object[]{"b", bc.aL, "d", "e", "f"});
        }
        if (i8 == 3) {
            return new k();
        }
        if (i8 == 4) {
            return new j();
        }
        if (i8 == 5) {
            return f25088a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f25089g;
        if (bcVar == null) {
            synchronized (k.class) {
                try {
                    bcVar = f25089g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f25088a);
                        f25089g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
